package uz.lms.app.security;

@org.springframework.stereotype.Component()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0017\u0018\u00002\u00020\u0001B#\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0007J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0003H\u0016J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0003H\u0016J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0003H\u0016J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0003H\u0016J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0003H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013"}, d2 = {"Luz/lms/app/security/JwtTokenProvider;", "", "jwtSecret", "", "jwtExpiration", "", "refreshExpiration", "(Ljava/lang/String;JJ)V", "key", "Ljava/security/Key;", "generateAccessToken", "username", "generateRefreshToken", "getTokenExpiration", "Ljava/util/Date;", "token", "getUsernameFromToken", "validateToken", "", "lms-backend"})
public class JwtTokenProvider {
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String jwtSecret = null;
    private final long jwtExpiration = 0L;
    private final long refreshExpiration = 0L;
    @org.jetbrains.annotations.NotNull()
    private final java.security.Key key = null;
    
    public JwtTokenProvider(@org.springframework.beans.factory.annotation.Value(value = "${spring.security.jwt.secret}")
    @org.jetbrains.annotations.NotNull()
    java.lang.String jwtSecret, @org.springframework.beans.factory.annotation.Value(value = "${spring.security.jwt.expiration}")
    long jwtExpiration, @org.springframework.beans.factory.annotation.Value(value = "${spring.security.jwt.refresh-expiration}")
    long refreshExpiration) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public java.lang.String generateAccessToken(@org.jetbrains.annotations.NotNull()
    java.lang.String username) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public java.lang.String generateRefreshToken(@org.jetbrains.annotations.NotNull()
    java.lang.String username) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public java.lang.String getUsernameFromToken(@org.jetbrains.annotations.NotNull()
    java.lang.String token) {
        return null;
    }
    
    public boolean validateToken(@org.jetbrains.annotations.NotNull()
    java.lang.String token, @org.jetbrains.annotations.NotNull()
    java.lang.String username) {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public java.util.Date getTokenExpiration(@org.jetbrains.annotations.NotNull()
    java.lang.String token) {
        return null;
    }
}