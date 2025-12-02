package com.example.roomnotes.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.roomnotes.data.Note
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class NoteViewModel(private val repo: NoteRepository) : ViewModel() {
    val notes: StateFlow<List<Note>> = repo.getAllNotes()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    fun insert(title: String, description: String) = viewModelScope.launch {
        repo.insert(Note(title = title, description = description))
    }

    fun update(id: Long, title: String, description: String) = viewModelScope.launch {
        repo.update(Note(id = id, title = title, description = description))
    }

    fun delete(note: Note) = viewModelScope.launch {
        repo.delete(note)
    }
}