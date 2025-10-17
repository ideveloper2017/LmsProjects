package uz.lms.app.service.auth;

@org.springframework.stereotype.Service()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0001\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u000eH\u0016J\u0010\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0015H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2 = {"Luz/lms/app/service/auth/AuthService;", "", "authenticationManager", "Lorg/springframework/security/authentication/AuthenticationManager;", "userService", "Luz/lms/app/service/user/UserService;", "jwtTokenProvider", "Luz/lms/app/security/JwtTokenProvider;", "refreshExpiration", "", "(Lorg/springframework/security/authentication/AuthenticationManager;Luz/lms/app/service/user/UserService;Luz/lms/app/security/JwtTokenProvider;J)V", "getCurrentUser", "Luz/lms/app/dto/user/UserResponseDto;", "username", "", "login", "Luz/lms/app/dto/auth/AuthResponse;", "request", "Luz/lms/app/dto/auth/AuthRequest;", "refreshToken", "register", "Luz/lms/app/dto/auth/RegisterRequest;", "lms-backend"})
public class AuthService {
    @org.jetbrains.annotations.NotNull()
    private final org.springframework.security.authentication.AuthenticationManager authenticationManager = null;
    @org.jetbrains.annotations.NotNull()
    private final uz.lms.app.service.user.UserService userService = null;
    @org.jetbrains.annotations.NotNull()
    private final uz.lms.app.security.JwtTokenProvider jwtTokenProvider = null;
    private final long refreshExpiration = 0L;
    
    public AuthService(@org.jetbrains.annotations.NotNull()
    org.springframework.security.authentication.AuthenticationManager authenticationManager, @org.jetbrains.annotations.NotNull()
    uz.lms.app.service.user.UserService userService, @org.jetbrains.annotations.NotNull()
    uz.lms.app.security.JwtTokenProvider jwtTokenProvider, @org.springframework.beans.factory.annotation.Value(value = "${spring.security.jwt.refresh-expiration}")
    long refreshExpiration) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public uz.lms.app.dto.auth.AuthResponse login(@org.jetbrains.annotations.NotNull()
    uz.lms.app.dto.auth.AuthRequest request) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public uz.lms.app.dto.auth.AuthResponse register(@org.jetbrains.annotations.NotNull()
    uz.lms.app.dto.auth.RegisterRequest request) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public uz.lms.app.dto.auth.AuthResponse refreshToken(@org.jetbrains.annotations.NotNull()
    java.lang.String refreshToken) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public uz.lms.app.dto.user.UserResponseDto getCurrentUser(@org.jetbrains.annotations.NotNull()
    java.lang.String username) {
        return null;
    }
}