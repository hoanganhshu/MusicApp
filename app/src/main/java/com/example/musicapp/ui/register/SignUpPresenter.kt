package com.example.musicapp.ui.signup

import android.util.Log
import com.example.musicapp.models.UserModel
import com.google.firebase.auth.FirebaseUser
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.postgrest
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Dispatchers.IO
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class SignUpPresenter(
    private val view: SignUpContract.View,
    private val model: SignUpModel = SignUpModel(),
    private val supabaseClient: SupabaseClient
) : SignUpContract.Presenter {

    private val scope = CoroutineScope(Dispatchers.Main + SupervisorJob())


    override fun signUpWithEmail(email: String, password: String) {
        view.showLoading()
        scope.launch {
            try {
                val result = model.signUpWithEmail(email, password)
                val user = result.user
                if (user != null) {
                    syncUserToSupabase(user) // <- Gửi về Supabase
                    withContext(Dispatchers.Main) {
                        val appUser = UserModel(
                            id = user.uid,
                            email = user.email ?: "",
                            username = user.displayName ?: "",
                            displayname = user.displayName ?: ""
                        )
                        UserModel.save(view.getContext(), appUser)
                        view?.showSignUpSuccess(UserModel(user.uid, user.email ?: ""))
                    }
                }

                view.showSignUpSuccess(null)
                view.navigateToHome()
            } catch (e: Exception) {
                view.showSignUpError(e.message ?: "Đăng ký thất bại")
            } finally {
                view.hideLoading()
            }
        }
    }

    override fun signUpWithGoogle(idToken: String) {
        view.showLoading()
        scope.launch {
            try {
                val result = model.signUpWithGoogle(idToken)
                val user = result.user
                if (user != null) {
                    syncUserToSupabase(user) // <- Gửi về Supabase
                    withContext(Dispatchers.Main) {
                        val appUser = UserModel(
                            id = user.uid,
                            email = user.email ?: "",
                            username = user.displayName ?: "",
                            displayname = user.displayName ?: ""
                        )
                        UserModel.save(view.getContext(), appUser)
                        view?.showSignUpSuccess(UserModel(user.uid, user.email ?: ""))
                    }
                }
                view.showSignUpSuccess(null) // hoặc truyền user info nếu cần
                view.navigateToHome()
            } catch (e: Exception) {
                view.showSignUpError(e.message ?: "Google Sign-Up thất bại")
            } finally {
                view.hideLoading()
            }
        }
    }
    private suspend fun syncUserToSupabase(user: FirebaseUser) {
        withContext(IO) {
            try {
                val uid = user.uid
                val email = user.email ?: ""
                val name = user.displayName ?: "No Name"

                val data = mapOf(
                    "uid" to uid,
                    "email" to email,
                    "username" to name
                )

                // Kiểm tra user đã tồn tại trong bảng chưa
                val existingUser = try {
                    supabaseClient.postgrest["users"]
                        .select {
                            filter { eq("uid", uid) }
                        }
                        .decodeList<UserModel>()
                } catch (e: Exception) {
                    Log.e("SUPABASE", "Lỗi khi kiểm tra user: ${e.message}")
                    emptyList<UserModel>()
                }

                if (existingUser.isEmpty()) {
                    // Nếu chưa có thì insert
                    try {
                        supabaseClient.postgrest["users"].insert(data)
                        Log.d("SUPABASE", "Insert user thành công")
                    } catch (e: Exception) {
                        Log.e("SUPABASE", "Lỗi insert: ${e.message}")
                    }
                } else {
                    Log.d("SUPABASE", "User đã tồn tại, bỏ qua insert")
                }

            } catch (e: Exception) {
                Log.e("SUPABASE", "Lỗi khi sync user: ${e.localizedMessage}")
            }
        }
    }




    override fun onDestroy() {
        scope.cancel()
    }
}