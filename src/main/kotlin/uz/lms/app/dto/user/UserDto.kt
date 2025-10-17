package uz.lms.app.dto.user

import uz.lms.app.entity.user.Role
import java.time.LocalDateTime

data class UserDto(
    val id: Long?,
    val username: String,
    val email: String,
    val firstName: String,
    val lastName: String,
    val phoneNumber: String?,
    val role: Role,
    val isActive: Boolean,
    val createdDate: LocalDateTime?,
    val lastModifiedDate: LocalDateTime?,
    val fullName: String
)

data class UserCreateDto(
    val username: String,
    val email: String,
    val password: String,
    val firstName: String,
    val lastName: String,
    val phoneNumber: String?,
    val role: Role
)

data class UserUpdateDto(
    val firstName: String?,
    val lastName: String?,
    val phoneNumber: String?,
    val isActive: Boolean?
)

data class UserResponseDto(
    val id: Long?,
    val username: String,
    val email: String,
    val firstName: String,
    val lastName: String,
    val phoneNumber: String?,
    val role: Role,
    val isActive: Boolean,
    val createdDate: LocalDateTime?,
    val lastModifiedDate: LocalDateTime?
)
