package uz.lms.app.controller.auth;

@org.springframework.web.bind.annotation.RestController()
@org.springframework.web.bind.annotation.RequestMapping(value = {"/api/auth"})
@io.swagger.v3.oas.annotations.tags.Tag(name = "Authentication", description = "Authentication management APIs")
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0017J\u0018\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\b\b\u0001\u0010\f\u001a\u00020\rH\u0017J\u0018\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\b\b\u0001\u0010\u000e\u001a\u00020\u000fH\u0017J\u0018\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\b\b\u0001\u0010\f\u001a\u00020\u0011H\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2 = {"Luz/lms/app/controller/auth/AuthController;", "", "authService", "Luz/lms/app/service/auth/AuthService;", "(Luz/lms/app/service/auth/AuthService;)V", "getCurrentUser", "Lorg/springframework/http/ResponseEntity;", "Luz/lms/app/dto/user/UserResponseDto;", "authentication", "Lorg/springframework/security/core/Authentication;", "login", "Luz/lms/app/dto/auth/AuthResponse;", "request", "Luz/lms/app/dto/auth/AuthRequest;", "refreshToken", "", "register", "Luz/lms/app/dto/auth/RegisterRequest;", "lms-backend"})
public class AuthController {
    @org.jetbrains.annotations.NotNull()
    private final uz.lms.app.service.auth.AuthService authService = null;
    
    public AuthController(@org.jetbrains.annotations.NotNull()
    uz.lms.app.service.auth.AuthService authService) {
        super();
    }
    
    @org.springframework.web.bind.annotation.PostMapping(value = {"/login"})
    @io.swagger.v3.oas.annotations.Operation(summary = "Login user", description = "Authenticate user and return JWT tokens")
    @org.jetbrains.annotations.NotNull()
    public org.springframework.http.ResponseEntity<uz.lms.app.dto.auth.AuthResponse> login(@jakarta.validation.Valid()
    @org.springframework.web.bind.annotation.RequestBody()
    @org.jetbrains.annotations.NotNull()
    uz.lms.app.dto.auth.AuthRequest request) {
        return null;
    }
    
    @org.springframework.web.bind.annotation.PostMapping(value = {"/register"})
    @io.swagger.v3.oas.annotations.Operation(summary = "Register user", description = "Register a new user account")
    @org.jetbrains.annotations.NotNull()
    public org.springframework.http.ResponseEntity<uz.lms.app.dto.auth.AuthResponse> register(@jakarta.validation.Valid()
    @org.springframework.web.bind.annotation.RequestBody()
    @org.jetbrains.annotations.NotNull()
    uz.lms.app.dto.auth.RegisterRequest request) {
        return null;
    }
    
    @org.springframework.web.bind.annotation.PostMapping(value = {"/refresh"})
    @io.swagger.v3.oas.annotations.Operation(summary = "Refresh token", description = "Generate new access token using refresh token")
    @org.jetbrains.annotations.NotNull()
    public org.springframework.http.ResponseEntity<uz.lms.app.dto.auth.AuthResponse> refreshToken(@org.springframework.web.bind.annotation.RequestParam()
    @org.jetbrains.annotations.NotNull()
    java.lang.String refreshToken) {
        return null;
    }
    
    @org.springframework.web.bind.annotation.GetMapping(value = {"/me"})
    @io.swagger.v3.oas.annotations.Operation(summary = "Get current user", description = "Get current authenticated user information")
    @org.jetbrains.annotations.NotNull()
    public org.springframework.http.ResponseEntity<uz.lms.app.dto.user.UserResponseDto> getCurrentUser(@org.jetbrains.annotations.NotNull()
    org.springframework.security.core.Authentication authentication) {
        return null;
    }
}