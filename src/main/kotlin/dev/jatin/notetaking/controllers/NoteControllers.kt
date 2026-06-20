package dev.jatin.notetaking.controllers

import dev.jatin.notetaking.model.Note
import dev.jatin.notetaking.service.NoteService
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PatchMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/notes")
class NoteControllers (
    private val service: NoteService
) {
    @ExceptionHandler(IllegalArgumentException::class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    fun handleIllegalArgument(e: IllegalArgumentException): Map<String, String?> {
        return mapOf("error" to e.message)
    }

    @ExceptionHandler(NoSuchElementException::class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    fun handleNotFound(e: NoSuchElementException): Map<String, String?> {
        return mapOf("error" to e.message)
    }

    @GetMapping
    fun findAll(): List<Note> {
        return service.getNotes();
    }

    @PostMapping
    fun addNote(@RequestBody note: Note): Note {
        return service.addNote(note);
    }

    @DeleteMapping("/{id}")
    fun deleteNote(@PathVariable id: String): Note {
        return service.deleteNote(id);
    }

    @PatchMapping
    fun updateNote(@RequestBody note: Note): Note {
        return service.updateNote(note);
    }
}