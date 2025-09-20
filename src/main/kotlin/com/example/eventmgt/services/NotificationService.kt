package com.example.eventmgt.services

import com.example.eventmgt.dtos.ResponseDTO
import com.example.eventmgt.dtos.UserDTO
import org.slf4j.LoggerFactory
import org.springframework.http.ResponseEntity
import org.springframework.mail.SimpleMailMessage
import org.springframework.mail.javamail.JavaMailSender
import org.springframework.stereotype.Service
import java.util.UUID

@Service
class NotificationService(
    private val userService: UserService,
    private val emailSender: JavaMailSender,
) {
    private val logger = LoggerFactory.getLogger(NotificationService::class.java)

    fun sendNotification(id: UUID?, channel: String, notificationType: String) {
        if (id === null) {
            logger.error("User $id does not exist")
            return
        }

        val user = userService.getUser(id)

        if (user === null) {
            logger.error("User $id does not exist")
            return
        }

        if (user.email.isBlank() && channel === "email") {
            logger.error("User email not found")
            return
        }

        if (channel === "email") {
            sendEmailNotification(user.email, notificationType)
        }
    }

    private fun sendEmailNotification(email: String, notificationType: String) {
        val message = SimpleMailMessage()

        message.setSubject("Account Creation")
        message.setText("Your account has been successfully created")
        message.setTo(email)

        emailSender.send(message)
    }

}