package com.example.eventmgt.repositories

import com.example.eventmgt.dtos.UserDTO
import org.springframework.stereotype.Repository
import java.util.UUID
import org.springframework.jdbc.core.JdbcTemplate
import org.springframework.jdbc.core.RowMapper
import java.util.Locale
import java.util.Locale.getDefault

@Repository
class UserDbRepository(
    private val jdbcTemplate: JdbcTemplate
) : UserRepository {
    private val mapper = RowMapper<UserDTO> { rs, _ ->
        UserDTO(
            id = UUID.fromString(rs.getString("id")),
            name = rs.getString("name"),
            email = rs.getString("email"),
        )
    }

    override fun save(user: UserDTO): UserDTO {
        val id = user.id ?: UUID.randomUUID()
        jdbcTemplate.update(
            "INSERT INTO users (id, name, email, normalised_email) VALUES (?, ?, ?, ?)",
            id.toString(), user.name, user.email, user.email.lowercase(getDefault())
        )
        return user.copy(id = id)
    }

    override fun getById(id: UUID): UserDTO? {
        return jdbcTemplate.query(
            "SELECT * FROM users WHERE id = ?",
            mapper,
            id.toString(),
        ).firstOrNull()
    }

}