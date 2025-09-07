package com.example.musicapp.ui

import DataComment
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.realtime.PostgresAction
import io.github.jan.supabase.realtime.RealtimeChannel
import io.github.jan.supabase.realtime.channel
import io.github.jan.supabase.realtime.postgresChangeFlow
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach


class LiveStreamModel {
    val client = createSupabaseClient(
        supabaseUrl = "https://burerdeouvzwqynmsolb.supabase.co",
        supabaseKey = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6ImJ1cmVyZGVvdXZ6d3F5bm1zb2xiIiwicm9sZSI6ImFub24iLCJpYXQiOjE3NTU1MTY5MDgsImV4cCI6MjA3MTA5MjkwOH0.jlLACizTb9do1vxP-Lfbp8XpvPycKG2KsJIvDlF4OX8"
    ) {
        install(io.github.jan.supabase.realtime.Realtime)
    }
    val channel: RealtimeChannel = client.channel("comments")



        suspend fun listenComments(
            livestreamId: String,
            onNewComment: (DataComment) -> Unit,
            coroutineScope: CoroutineScope
        ) {


            val changes = channel.postgresChangeFlow<PostgresAction.Insert>(
                schema = "public",
            )

            changes.onEach { action ->
                val record = (action as? io.github.jan.supabase.realtime.HasRecord)?.record
                if (record != null) {
                    val comment = DataComment(
                        userName = record["user_name"] as String,
                        message = record["message"] as String
                    )
                    onNewComment(comment)
                }
            }.launchIn(coroutineScope)

            channel.subscribe()
        }


        suspend fun sendComment(livestreamId: String, userName: String, message: String) {

            channel.postgresChangeFlow<PostgresAction.Insert>(schema = "public").onEach {
                mapOf(
                    "livestream_id" to livestreamId,
                    "user_name" to userName,
                    "message" to message
                )
            }
        }


    }