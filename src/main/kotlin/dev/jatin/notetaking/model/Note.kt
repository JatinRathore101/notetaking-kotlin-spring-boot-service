package dev.jatin.notetaking.model

import java.util.UUID

data class Note(
    var id: String = UUID.randomUUID().toString(),
    var title: String,
    var content: String,
)
