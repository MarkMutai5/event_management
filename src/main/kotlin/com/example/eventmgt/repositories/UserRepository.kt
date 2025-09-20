package com.example.eventmgt.repositories

import com.example.eventmgt.dtos.UserDTO
import java.util.UUID

interface UserRepository {
    fun save(user: UserDTO): UserDTO

    fun getById(id: UUID): UserDTO?
}