package com.example.eventmgt.controllers

import com.example.eventmgt.dtos.ResponseDTO
import com.example.eventmgt.dtos.UserDTO
import com.example.eventmgt.services.NotificationService
import com.example.eventmgt.services.UserService
import org.slf4j.LoggerFactory
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.CrossOrigin
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import java.util.UUID

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = ["*"])

class UsersController(
    private val userService: UserService,
    private val notificationService: NotificationService
) {
    private val logger = LoggerFactory.getLogger(UsersController::class.java)

    @PostMapping("/add")
    fun createUser(@RequestBody userDTO: UserDTO): ResponseEntity<ResponseDTO<String>> {
        logger.info("Create user request: $userDTO")

        if (userDTO.name.isBlank() || userDTO.email.isBlank()) {
            return ResponseEntity.badRequest().body(
                ResponseDTO<String>(
                    success = false,
                    message = "Please enter a name or email address",
                )
            )
        }

        val response = userService.addUser(userDTO)

        notificationService.sendNotification(response.id, "email", "registration")

        return (ResponseEntity.ok(
            ResponseDTO(
                success = true,
                message = "User created successfully",
                data = response
            )
        )) as ResponseEntity<ResponseDTO<String>>
    }

    @GetMapping("/get/{id}")
    fun getUser(@PathVariable id: UUID): ResponseEntity<ResponseDTO<UserDTO>> {
        val user = userService.getUser(id)
        logger.info("Getting user by Id: $id")

        return ResponseEntity.ok(
            ResponseDTO(
                success = true,
                message = "User Found",
                data = user
            )
        )
    }

}