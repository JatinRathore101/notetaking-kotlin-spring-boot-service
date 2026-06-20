package dev.jatin.notetaking.dataSources

import dev.jatin.notetaking.model.Note

interface NoteRepository {
    fun getNotes(): List<Note>

    fun addNote(note: Note): Note

    fun deleteNote(id: String): Note

    fun updateNote(note: Note): Note
}