package com.example.localdatabase

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.room.Room


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        //   Initialise the Room Database
        val db = Room.databaseBuilder(
            applicationContext,
            NoteDatabase::class.java,
            "note_db"
        ).build()

        val repository = NoteRepository(db.noteDao())
        val viewModelFactory = NoteViewModelFactory(repository)

        setContent {
            val noteViewModel: NoteViewModel = viewModel(factory = viewModelFactory)
            NotesApp(noteViewModel)
        }
    }
}