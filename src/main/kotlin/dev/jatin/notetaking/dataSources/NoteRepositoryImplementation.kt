package dev.jatin.notetaking.dataSources

import dev.jatin.notetaking.model.Note
import org.springframework.stereotype.Repository

@Repository
class NoteRepositoryImplementation: NoteRepository  {
    val mockNotes = mutableListOf<Note>(
        Note( title="title 1", content="content 1"),
    )

    override fun getNotes(): List<Note> {
        return mockNotes;
    }

    override fun addNote(note: Note): Note {
        if(mockNotes.any { it.id == note.id }){
            throw IllegalArgumentException("note with id '${note.id}' already exists")
        }
        mockNotes.add(note);
        return note;
    }

    override fun deleteNote(id: String): Note {
        val note = mockNotes.find { it.id == id }
            ?: throw NoSuchElementException("note with id '$id' not found")
        mockNotes.remove(note)
        return note
    }

    override fun updateNote(note: Note): Note {
        val index = mockNotes.indexOfFirst { it.id == note.id }
        if (index == -1) {
            throw NoSuchElementException("note with id '${note.id}' not found")
        }
        mockNotes[index] = note
        return note
    }
}