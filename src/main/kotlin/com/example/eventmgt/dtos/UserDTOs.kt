package com.example.eventmgt.dtos

import java.util.UUID

data class UserDTO(
    val id: UUID? = null,
    val name: String,
    val email: String
)