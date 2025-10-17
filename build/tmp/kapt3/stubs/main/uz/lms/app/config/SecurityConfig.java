package uz.lms.app.config;

@org.springframework.context.annotation.Configuration()
@org.springframework.security.config.annotation.web.configuration.EnableWebSecurity()
@org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity(prePostEnabled = true)
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0017J\b\u0010\r\u001a\u00020\u000eH\u0017J\b\u0010\u000f\u001a\u00020\u0010H\u0017J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0017J\b\u0010\u0015\u001a\u00020\u0016H\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u00020\b8\u0012@\u0012X\u0093.\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017"}, d2 = {"Luz/lms/app/config/SecurityConfig;", "", "jwtAuthenticationEntryPoint", "Luz/lms/app/security/JwtAuthenticationEntryPoint;", "jwtAuthenticationFilter", "Luz/lms/app/security/JwtAuthenticationFilter;", "(Luz/lms/app/security/JwtAuthenticationEntryPoint;Luz/lms/app/security/JwtAuthenticationFilter;)V", "userDetailsService", "Lorg/springframework/security/core/userdetails/UserDetailsService;", "authenticationManager", "Lorg/springframework/security/authentication/AuthenticationManager;", "config", "Lorg/springframework/security/config/annotation/authentication/configuration/AuthenticationConfiguration;", "authenticationProvider", "Lorg/springframework/security/authentication/AuthenticationProvider;", "corsConfigurationSource", "Lorg/springframework/web/cors/CorsConfigurationSource;", "filterChain", "Lorg/springframework/security/web/SecurityFilterChain;", "http", "Lorg/springframework/security/config/annotation/web/builders/HttpSecurity;", "passwordEncoder", "Lorg/springframework/security/crypto/password/PasswordEncoder;", "lms-backend"})
public class SecurityConfig {
    @org.jetbrains.annotations.NotNull()
    private final uz.lms.app.security.JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint = null;
    @org.jetbrains.annotations.NotNull()
    private final uz.lms.app.security.JwtAuthenticationFilter jwtAuthenticationFilter = null;
    @org.springframework.beans.factory.annotation.Autowired()
    @org.springframework.context.annotation.Lazy()
    private org.springframework.security.core.userdetails.UserDetailsService userDetailsService;
    
    public SecurityConfig(@org.jetbrains.annotations.NotNull()
    uz.lms.app.security.JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint, @org.jetbrains.annotations.NotNull()
    uz.lms.app.security.JwtAuthenticationFilter jwtAuthenticationFilter) {
        super();
    }
    
    @org.springframework.context.annotation.Bean()
    @org.jetbrains.annotations.NotNull()
    public org.springframework.security.crypto.password.PasswordEncoder passwordEncoder() {
        return null;
    }
    
    @org.springframework.context.annotation.Bean()
    @org.jetbrains.annotations.NotNull()
    public org.springframework.security.authentication.AuthenticationProvider authenticationProvider() {
        return null;
    }
    
    @org.springframework.context.annotation.Bean()
    @org.jetbrains.annotations.NotNull()
    public org.springframework.security.authentication.AuthenticationManager authenticationManager(@org.jetbrains.annotations.NotNull()
    org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration config) {
        return null;
    }
    
    @org.springframework.context.annotation.Bean()
    @org.jetbrains.annotations.NotNull()
    public org.springframework.security.web.SecurityFilterChain filterChain(@org.jetbrains.annotations.NotNull()
    org.springframework.security.config.annotation.web.builders.HttpSecurity http) {
        return null;
    }
    
    @org.springframework.context.annotation.Bean()
    @org.jetbrains.annotations.NotNull()
    public org.springframework.web.cors.CorsConfigurationSource corsConfigurationSource() {
        return null;
    }
}