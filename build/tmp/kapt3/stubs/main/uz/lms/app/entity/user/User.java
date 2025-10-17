package uz.lms.app.entity.user;

@jakarta.persistence.Entity()
@jakarta.persistence.Table(name = "users")
@jakarta.persistence.EntityListeners(value = {org.springframework.data.jpa.domain.support.AuditingEntityListener.class})
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001BU\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u00a2\u0006\u0002\u0010\rJ\u0013\u0010!\u001a\u00020\f2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0096\u0002J\b\u0010$\u001a\u00020\u0003H\u0016J\b\u0010%\u001a\u00020&H\u0016J\b\u0010'\u001a\u00020\u0003H\u0016R\u0016\u0010\u0004\u001a\u00020\u00038\u0016X\u0097\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0006\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000f\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u000b\u001a\u00020\f8\u0016@\u0016X\u0097\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0007\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0012R\u001e\u0010\u0005\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u000f\"\u0004\b\u0019\u0010\u0012R \u0010\b\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0097\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u000f\"\u0004\b\u001b\u0010\u0012R\u001e\u0010\t\u001a\u00020\n8\u0016@\u0016X\u0097\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0016\u0010\u0002\u001a\u00020\u00038\u0016X\u0097\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u000f\u00a8\u0006("}, d2 = {"Luz/lms/app/entity/user/User;", "Luz/lms/app/entity/BaseEntity;", "username", "", "email", "password", "firstName", "lastName", "phoneNumber", "role", "Luz/lms/app/entity/user/Role;", "isActive", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Luz/lms/app/entity/user/Role;Z)V", "getEmail", "()Ljava/lang/String;", "getFirstName", "setFirstName", "(Ljava/lang/String;)V", "()Z", "setActive", "(Z)V", "getLastName", "setLastName", "getPassword", "setPassword", "getPhoneNumber", "setPhoneNumber", "getRole", "()Luz/lms/app/entity/user/Role;", "setRole", "(Luz/lms/app/entity/user/Role;)V", "getUsername", "equals", "other", "", "getFullName", "hashCode", "", "toString", "lms-backend"})
public class User extends uz.lms.app.entity.BaseEntity {
    @jakarta.persistence.Column(unique = true, nullable = false)
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String username = null;
    @jakarta.persistence.Column(unique = true, nullable = false)
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String email = null;
    @jakarta.persistence.Column(nullable = false)
    @org.jetbrains.annotations.NotNull()
    private java.lang.String password;
    @jakarta.persistence.Column(nullable = false)
    @org.jetbrains.annotations.NotNull()
    private java.lang.String firstName;
    @jakarta.persistence.Column(nullable = false)
    @org.jetbrains.annotations.NotNull()
    private java.lang.String lastName;
    @jakarta.persistence.Column(nullable = false)
    @org.jetbrains.annotations.Nullable()
    private java.lang.String phoneNumber;
    @jakarta.persistence.Enumerated(value = jakarta.persistence.EnumType.STRING)
    @jakarta.persistence.Column(nullable = false)
    @org.jetbrains.annotations.NotNull()
    private uz.lms.app.entity.user.Role role;
    @jakarta.persistence.Column(nullable = false)
    private boolean isActive;
    
    public User(@jakarta.validation.constraints.NotBlank()
    @jakarta.validation.constraints.Size(min = 3, max = 50)
    @org.jetbrains.annotations.NotNull()
    java.lang.String username, @jakarta.validation.constraints.NotBlank()
    @jakarta.validation.constraints.Email()
    @org.jetbrains.annotations.NotNull()
    java.lang.String email, @jakarta.validation.constraints.NotBlank()
    @jakarta.validation.constraints.Size(min = 6)
    @org.jetbrains.annotations.NotNull()
    java.lang.String password, @jakarta.validation.constraints.NotBlank()
    @jakarta.validation.constraints.Size(max = 100)
    @org.jetbrains.annotations.NotNull()
    java.lang.String firstName, @jakarta.validation.constraints.NotBlank()
    @jakarta.validation.constraints.Size(max = 100)
    @org.jetbrains.annotations.NotNull()
    java.lang.String lastName, @org.jetbrains.annotations.Nullable()
    java.lang.String phoneNumber, @org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.user.Role role, boolean isActive) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public java.lang.String getUsername() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public java.lang.String getEmail() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public java.lang.String getPassword() {
        return null;
    }
    
    public void setPassword(@org.jetbrains.annotations.NotNull()
    java.lang.String p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public java.lang.String getFirstName() {
        return null;
    }
    
    public void setFirstName(@org.jetbrains.annotations.NotNull()
    java.lang.String p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public java.lang.String getLastName() {
        return null;
    }
    
    public void setLastName(@org.jetbrains.annotations.NotNull()
    java.lang.String p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public java.lang.String getPhoneNumber() {
        return null;
    }
    
    public void setPhoneNumber(@org.jetbrains.annotations.Nullable()
    java.lang.String p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public uz.lms.app.entity.user.Role getRole() {
        return null;
    }
    
    public void setRole(@org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.user.Role p0) {
    }
    
    public boolean isActive() {
        return false;
    }
    
    public void setActive(boolean p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public java.lang.String getFullName() {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
    
    @java.lang.Override()
    public boolean equals(@org.jetbrains.annotations.Nullable()
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override()
    public int hashCode() {
        return 0;
    }
}