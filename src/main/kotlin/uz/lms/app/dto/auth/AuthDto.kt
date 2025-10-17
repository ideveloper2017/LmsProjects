package uz.lms.app.dto.auth

import uz.lms.app.dto.user.UserResponseDto

data class AuthRequest(
    val username: String,
    val password: String
)

data class RegisterRequest(
    val username: String,
    val email: String,
    val password: String,
    val firstName: String,
    val lastName: String,
    val phoneNumber: String?
)

data class AuthResponse(
    val accessToken: String,
    val refreshToken: String,
    val user: UserResponseDto
)
