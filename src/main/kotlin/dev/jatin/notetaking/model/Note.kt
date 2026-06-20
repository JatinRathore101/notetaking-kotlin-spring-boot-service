package dev.jatin.notetaking.model

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size
import org.hibernate.validator.constraints.UUID as IsUuid
import java.util.UUID

data class Note(
    @field:IsUuid(message = "id must be a valid UUID")
    var id: String = UUID.randomUUID().toString(),

    @field:NotBlank(message = "title is required and cannot be blank")
    @field:Size(max = 100, message = "title must be at most 100 characters")
    var title: String,

    @field:NotBlank(message = "content is required and cannot be blank")
    var content: String,
)
