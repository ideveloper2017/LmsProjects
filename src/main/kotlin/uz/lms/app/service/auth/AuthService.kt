package uz.lms.app.service.auth

import org.springframework.beans.factory.annotation.Value
import org.springframework.security.authentication.AuthenticationManager
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.core.Authentication
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.stereotype.Service
import uz.lms.app.dto.auth.AuthRequest
import uz.lms.app.dto.auth.AuthResponse
import uz.lms.app.dto.auth.RegisterRequest
import uz.lms.app.dto.user.UserCreateDto
import uz.lms.app.dto.user.UserResponseDto
import uz.lms.app.entity.user.Role
import uz.lms.app.security.JwtTokenProvider
import uz.lms.app.service.user.UserService

@Service
class AuthService(
    private val authenticationManager: AuthenticationManager,
    private val userService: UserService,
    private val jwtTokenProvider: JwtTokenProvider,
    @Value("\${spring.security.jwt.refresh-expiration}") private val refreshExpiration: Long
) {

    fun login(request: AuthRequest): AuthResponse {
        val authentication: Authentication = authenticationManager.authenticate(
            UsernamePasswordAuthenticationToken(request.username, request.password)
        )

        val user = authentication.principal as UserDetails
        val accessToken = jwtTokenProvider.generateAccessToken(user.username)
        val refreshToken = jwtTokenProvider.generateRefreshToken(user.username)

        return AuthResponse(
            accessToken = accessToken,
            refreshToken = refreshToken,
            user = userService.getUserResponseByUsername(user.username)
        )
    }

    fun register(request: RegisterRequest): AuthResponse {
        val createDto = UserCreateDto(
            username = request.username,
            email = request.email,
            password = request.password,
            firstName = request.firstName,
            lastName = request.lastName,
            phoneNumber = request.phoneNumber,
            role = Role.STUDENT // Default role for registration
        )

        val userResponse = userService.createUser(createDto)

        val accessToken = jwtTokenProvider.generateAccessToken(request.username)
        val refreshToken = jwtTokenProvider.generateRefreshToken(request.username)

        return AuthResponse(
            accessToken = accessToken,
            refreshToken = refreshToken,
            user = userResponse
        )
    }

    fun refreshToken(refreshToken: String): AuthResponse {
        val username = jwtTokenProvider.getUsernameFromToken(refreshToken)

        // Validate refresh token
        if (!jwtTokenProvider.validateToken(refreshToken, username)) {
            throw IllegalArgumentException("Invalid refresh token")
        }
        val accessToken = jwtTokenProvider.generateAccessToken(username)
        val newRefreshToken = jwtTokenProvider.generateRefreshToken(username)

        return AuthResponse(
            accessToken = accessToken,
            refreshToken = newRefreshToken,
            user = userService.getUserResponseByUsername(username)
        )
    }

    fun getCurrentUser(username: String): UserResponseDto {
        return userService.getUserResponseByUsername(username)
    }
}
