package com.example.eventmgt.config

import org.springframework.boot.context.properties.ConfigurationProperties
import org.springframework.boot.context.properties.EnableConfigurationProperties
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.mail.javamail.JavaMailSender
import org.springframework.mail.javamail.JavaMailSenderImpl
import java.util.Properties

@ConfigurationProperties(prefix = "mail-sender")
class MailSenderConfigProperties(
    val host: String,
    val port: Int,
    val username: String,
    val password: String,
    val protocol: String,
    val auth: Boolean,
    val starttlsEnable: Boolean,
    val debug: Boolean
)

@Configuration
@EnableConfigurationProperties(MailSenderConfigProperties::class)
class MailSenderConfig(
    private val mailProperties: MailSenderConfigProperties
) {
    @Bean
    fun customMailSender(): JavaMailSender {
        val mailSender = JavaMailSenderImpl()
        mailSender.host = mailProperties.host
        mailSender.port = mailProperties.port
        mailSender.username = mailProperties.username
        mailSender.password = mailProperties.password

        configureMailProperties(mailSender.javaMailProperties)
        return mailSender
    }

    private fun configureMailProperties(properties: Properties) {
        properties["mail.transport.protocol"] = mailProperties.protocol
        properties["mail.smtp.auth"] = mailProperties.auth
        properties["mail.smtp.starttls.enable"] = mailProperties.starttlsEnable
        properties["mail.debug"] = mailProperties.debug
    }

}

