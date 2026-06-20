package dev.jatin.notetaking.service

import dev.jatin.notetaking.dataSources.NoteRepository
import dev.jatin.notetaking.model.Note
import org.springframework.stereotype.Service

@Service
class NoteService (
    private val repository: NoteRepository
){
    fun getNotes():List<Note> {
        return repository.getNotes();
    }

    fun addNote(note: Note): Note {
        return repository.addNote(note);
    }

    fun deleteNote(id: String): Note {
        return repository.deleteNote(id)
    }

    fun updateNote(note: Note): Note {
        return repository.updateNote(note);
    }
}