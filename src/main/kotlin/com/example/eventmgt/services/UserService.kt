package com.example.eventmgt.services

import com.example.eventmgt.dtos.UserDTO
import com.example.eventmgt.repositories.UserRepository
import org.springframework.stereotype.Service
import java.util.UUID

@Service
class UserService(
    private val userRepository: UserRepository
) {
    fun addUser(user: UserDTO): UserDTO = userRepository.save(user)

    fun getUser(id: UUID): UserDTO? = userRepository.getById(id)

}