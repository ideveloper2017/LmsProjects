package uz.lms.app.exception;

@org.springframework.web.bind.annotation.RestControllerAdvice()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0017J\u001e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\tH\u0017J\u001e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\tH\u0017J\u001e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00042\u0006\u0010\u0006\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\tH\u0017J\"\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\n\u0010\u0006\u001a\u00060\u0012j\u0002`\u00132\u0006\u0010\b\u001a\u00020\tH\u0017J\"\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\n\u0010\u0006\u001a\u00060\u0015j\u0002`\u00162\u0006\u0010\b\u001a\u00020\tH\u0017J\u001e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00042\u0006\u0010\u0006\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\tH\u0017J\"\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\n\u0010\u0006\u001a\u00060\u001aj\u0002`\u001b2\u0006\u0010\b\u001a\u00020\tH\u0017\u00a8\u0006\u001c"}, d2 = {"Luz/lms/app/exception/GlobalExceptionHandler;", "", "()V", "handleAccessDeniedException", "Lorg/springframework/http/ResponseEntity;", "Luz/lms/app/exception/ErrorResponse;", "ex", "Lorg/springframework/security/access/AccessDeniedException;", "request", "Lorg/springframework/web/context/request/WebRequest;", "handleAuthenticationException", "Lorg/springframework/security/core/AuthenticationException;", "handleBadCredentialsException", "Lorg/springframework/security/authentication/BadCredentialsException;", "handleConstraintViolationException", "Luz/lms/app/exception/ValidationErrorResponse;", "Ljakarta/validation/ConstraintViolationException;", "handleGlobalException", "Ljava/lang/Exception;", "Lkotlin/Exception;", "handleIllegalArgumentException", "Ljava/lang/IllegalArgumentException;", "Lkotlin/IllegalArgumentException;", "handleMethodArgumentNotValid", "Lorg/springframework/web/bind/MethodArgumentNotValidException;", "handleNoSuchElementException", "Ljava/util/NoSuchElementException;", "Lkotlin/NoSuchElementException;", "lms-backend"})
public class GlobalExceptionHandler {
    
    public GlobalExceptionHandler() {
        super();
    }
    
    @org.springframework.web.bind.annotation.ExceptionHandler(value = {java.util.NoSuchElementException.class})
    @org.jetbrains.annotations.NotNull()
    public org.springframework.http.ResponseEntity<uz.lms.app.exception.ErrorResponse> handleNoSuchElementException(@org.jetbrains.annotations.NotNull()
    java.util.NoSuchElementException ex, @org.jetbrains.annotations.NotNull()
    org.springframework.web.context.request.WebRequest request) {
        return null;
    }
    
    @org.springframework.web.bind.annotation.ExceptionHandler(value = {java.lang.IllegalArgumentException.class})
    @org.jetbrains.annotations.NotNull()
    public org.springframework.http.ResponseEntity<uz.lms.app.exception.ErrorResponse> handleIllegalArgumentException(@org.jetbrains.annotations.NotNull()
    java.lang.IllegalArgumentException ex, @org.jetbrains.annotations.NotNull()
    org.springframework.web.context.request.WebRequest request) {
        return null;
    }
    
    @org.springframework.web.bind.annotation.ExceptionHandler(value = {org.springframework.web.bind.MethodArgumentNotValidException.class})
    @org.jetbrains.annotations.NotNull()
    public org.springframework.http.ResponseEntity<uz.lms.app.exception.ValidationErrorResponse> handleMethodArgumentNotValid(@org.jetbrains.annotations.NotNull()
    org.springframework.web.bind.MethodArgumentNotValidException ex, @org.jetbrains.annotations.NotNull()
    org.springframework.web.context.request.WebRequest request) {
        return null;
    }
    
    @org.springframework.web.bind.annotation.ExceptionHandler(value = {jakarta.validation.ConstraintViolationException.class})
    @org.jetbrains.annotations.NotNull()
    public org.springframework.http.ResponseEntity<uz.lms.app.exception.ValidationErrorResponse> handleConstraintViolationException(@org.jetbrains.annotations.NotNull()
    jakarta.validation.ConstraintViolationException ex, @org.jetbrains.annotations.NotNull()
    org.springframework.web.context.request.WebRequest request) {
        return null;
    }
    
    @org.springframework.web.bind.annotation.ExceptionHandler(value = {org.springframework.security.core.AuthenticationException.class})
    @org.jetbrains.annotations.NotNull()
    public org.springframework.http.ResponseEntity<uz.lms.app.exception.ErrorResponse> handleAuthenticationException(@org.jetbrains.annotations.NotNull()
    org.springframework.security.core.AuthenticationException ex, @org.jetbrains.annotations.NotNull()
    org.springframework.web.context.request.WebRequest request) {
        return null;
    }
    
    @org.springframework.web.bind.annotation.ExceptionHandler(value = {org.springframework.security.authentication.BadCredentialsException.class})
    @org.jetbrains.annotations.NotNull()
    public org.springframework.http.ResponseEntity<uz.lms.app.exception.ErrorResponse> handleBadCredentialsException(@org.jetbrains.annotations.NotNull()
    org.springframework.security.authentication.BadCredentialsException ex, @org.jetbrains.annotations.NotNull()
    org.springframework.web.context.request.WebRequest request) {
        return null;
    }
    
    @org.springframework.web.bind.annotation.ExceptionHandler(value = {org.springframework.security.access.AccessDeniedException.class})
    @org.jetbrains.annotations.NotNull()
    public org.springframework.http.ResponseEntity<uz.lms.app.exception.ErrorResponse> handleAccessDeniedException(@org.jetbrains.annotations.NotNull()
    org.springframework.security.access.AccessDeniedException ex, @org.jetbrains.annotations.NotNull()
    org.springframework.web.context.request.WebRequest request) {
        return null;
    }
    
    @org.springframework.web.bind.annotation.ExceptionHandler(value = {java.lang.Exception.class})
    @org.jetbrains.annotations.NotNull()
    public org.springframework.http.ResponseEntity<uz.lms.app.exception.ErrorResponse> handleGlobalException(@org.jetbrains.annotations.NotNull()
    java.lang.Exception ex, @org.jetbrains.annotations.NotNull()
    org.springframework.web.context.request.WebRequest request) {
        return null;
    }
}