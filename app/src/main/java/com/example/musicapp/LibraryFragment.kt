package com.example.musicapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.musicapp.models.DataPlaylist
import com.example.musicapp.models.UserModel
import com.example.musicapp.ui.PlayListSortType
import com.example.musicapp.ui.PlaylistAdapter
import com.example.musicapp.ui.PlaylistContract
import com.example.musicapp.ui.PlaylistDetailFragment
import com.example.musicapp.ui.PlaylistModel
import com.example.musicapp.ui.PlaylistPresenter
import com.google.android.material.bottomsheet.BottomSheetDialog
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.postgrest.postgrest
import kotlinx.coroutines.launch

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [LibraryFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class LibraryFragment : Fragment(), PlaylistContract{
    // TODO: Rename and change types of parameters
    private var param1: String? = null
    private var param2: String? = null
    private lateinit var btnsort : Button
    private var currentPlaylists: List<DataPlaylist> = emptyList()
    private var currentSortType: PlayListSortType = PlayListSortType.RECENT
    private lateinit var presenter : PlaylistPresenter
    private lateinit var adapter: PlaylistAdapter
    private val playlistList = mutableListOf<DataPlaylist>()



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view=inflater.inflate(R.layout.fragment_library, container, false)
        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerview_fragment_library)
        btnsort = view.findViewById<Button>(R.id.buttonsortplaylist)
        presenter = PlaylistPresenter(this, PlaylistModel())


        adapter = PlaylistAdapter(playlistList, requireContext()) { playlist ->
            parentFragmentManager.beginTransaction()
                .replace(R.id.framelayout, PlaylistDetailFragment.newInstance(playlist.id))
                .addToBackStack(null)
                .commit()
        }
        btnsort.setOnClickListener(View.OnClickListener {
            showSortOptions()
        })


        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.adapter = adapter


        loadPlaylists()




        return view
    }
    private fun loadPlaylists() {
        val currentUser = UserModel.get(requireContext()) ?: return

        val supabase = createSupabaseClient(
            supabaseUrl = "https://burerdeouvzwqynmsolb.supabase.co",
            supabaseKey = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6ImJ1cmVyZGVvdXZ6d3F5bm1zb2xiIiwicm9sZSI6ImFub24iLCJpYXQiOjE3NTU1MTY5MDgsImV4cCI6MjA3MTA5MjkwOH0.jlLACizTb9do1vxP-Lfbp8XpvPycKG2KsJIvDlF4OX8"
        ) { install(Postgrest) }

        lifecycleScope.launch {
            try {
                val result = supabase.postgrest.from("playlists")
                    .select {
                        filter { eq("user_id", currentUser.id) }
                    }
                    .decodeList<DataPlaylist>()


                showPlaylists(result)
            } catch (e: Exception) {
                e.printStackTrace()
                Toast.makeText(requireContext(), "Không tải được playlist", Toast.LENGTH_SHORT).show()
            }
        }
    }



    private fun showSortOptions() {
        val bottomSheetDialog = BottomSheetDialog(requireContext())
        val view = layoutInflater.inflate(R.layout.dialog_sort, null)


        bottomSheetDialog.setContentView(view)

        val radioGroup = view.findViewById<RadioGroup>(R.id.radioGroup)

        PlayListSortType.values().forEachIndexed { index, type ->
            val radioButton = RadioButton(requireContext()).apply {
                text = type.label
                id = index
            }
            radioGroup.addView(radioButton)
        }

        radioGroup.setOnCheckedChangeListener { _, checkedId ->
            val selectedSort = PlayListSortType.values()[checkedId]
            currentSortType = selectedSort
            applySort()
            bottomSheetDialog.dismiss()
        }

        bottomSheetDialog.show()
    }

    private fun applySort() {
        val sorted = presenter.sortPlaylists(currentPlaylists, currentSortType)
        adapter.updatePlaylist(sorted)
    }

    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment LibraryFragment.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            LibraryFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }



    override fun showPlaylists(playlists: List<DataPlaylist>) {
        currentPlaylists = playlists
        val sorted = presenter.sortPlaylists(playlists, currentSortType)
        adapter.updatePlaylist(sorted)
    }

    override fun showError(message: String) {
        Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()
    }


    override fun sortPlaylists(
        playlists: List<DataPlaylist>,
        sortType: PlayListSortType
    ): List<DataPlaylist> {
        TODO("Not yet implemented")
    }
    private fun showCreatePlaylistBottomSheet() {
        val bottomSheetDialog = BottomSheetDialog(requireContext())
        val view = layoutInflater.inflate(R.layout.bottom_sheet_playlist, null)
        bottomSheetDialog.setContentView(view)

        // Optional: xử lý click từng mục nếu cần
      //  val item1 = view.findViewById<LinearLayout>(R.id.item1) // nếu có id
        // item1.setOnClickListener { ... }

        bottomSheetDialog.show()
    }



}
