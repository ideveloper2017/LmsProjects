package uz.lms.app.controller.auth

import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import org.springframework.http.ResponseEntity
import org.springframework.security.core.Authentication
import org.springframework.web.bind.annotation.*
import uz.lms.app.dto.auth.AuthRequest
import uz.lms.app.dto.auth.AuthResponse
import uz.lms.app.dto.auth.RegisterRequest
import uz.lms.app.dto.user.UserResponseDto
import uz.lms.app.service.auth.AuthService

@RestController
@RequestMapping("/api/auth")
@Tag(name = "Authentication", description = "Authentication management APIs")
class AuthController(
    private val authService: AuthService
) {

    @PostMapping("/login")
    @Operation(summary = "Login user", description = "Authenticate user and return JWT tokens")
    fun login(@Valid @RequestBody request: AuthRequest): ResponseEntity<AuthResponse> {
        val response = authService.login(request)
        return ResponseEntity.ok(response)
    }

    @PostMapping("/register")
    @Operation(summary = "Register user", description = "Register a new user account")
    fun register(@Valid @RequestBody request: RegisterRequest): ResponseEntity<AuthResponse> {
        val response = authService.register(request)
        return ResponseEntity.ok(response)
    }

    @PostMapping("/refresh")
    @Operation(summary = "Refresh token", description = "Generate new access token using refresh token")
    fun refreshToken(@RequestParam refreshToken: String): ResponseEntity<AuthResponse> {
        val response = authService.refreshToken(refreshToken)
        return ResponseEntity.ok(response)
    }

    @GetMapping("/me")
    @Operation(summary = "Get current user", description = "Get current authenticated user information")
    fun getCurrentUser(authentication: Authentication): ResponseEntity<UserResponseDto> {
        val username = authentication.name
        val user = authService.getCurrentUser(username)
        return ResponseEntity.ok(user)
    }
}
