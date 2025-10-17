package uz.lms.app.repository.user;

@org.springframework.stereotype.Repository()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bg\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0007H&J\u0018\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\b\b\u0001\u0010\f\u001a\u00020\rH'J\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0005H&J\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH&J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f2\u0006\u0010\t\u001a\u00020\u0007H&J\u0018\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\b\b\u0001\u0010\u0015\u001a\u00020\u0007H'\u00a8\u0006\u0016"}, d2 = {"Luz/lms/app/repository/user/UserRepository;", "Lorg/springframework/data/jpa/repository/JpaRepository;", "Luz/lms/app/entity/user/User;", "", "existsByEmail", "", "email", "", "existsByUsername", "username", "findActiveByRole", "", "role", "Luz/lms/app/entity/user/Role;", "findByEmail", "Ljava/util/Optional;", "findByIsActive", "isActive", "findByRole", "findByUsername", "searchActiveUsers", "searchTerm", "lms-backend"})
public abstract interface UserRepository extends org.springframework.data.jpa.repository.JpaRepository<uz.lms.app.entity.user.User, java.lang.Long> {
    
    @org.jetbrains.annotations.NotNull()
    public abstract java.util.Optional<uz.lms.app.entity.user.User> findByUsername(@org.jetbrains.annotations.NotNull()
    java.lang.String username);
    
    @org.jetbrains.annotations.NotNull()
    public abstract java.util.Optional<uz.lms.app.entity.user.User> findByEmail(@org.jetbrains.annotations.NotNull()
    java.lang.String email);
    
    public abstract boolean existsByUsername(@org.jetbrains.annotations.NotNull()
    java.lang.String username);
    
    public abstract boolean existsByEmail(@org.jetbrains.annotations.NotNull()
    java.lang.String email);
    
    @org.jetbrains.annotations.NotNull()
    public abstract java.util.List<uz.lms.app.entity.user.User> findByRole(@org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.user.Role role);
    
    @org.jetbrains.annotations.NotNull()
    public abstract java.util.List<uz.lms.app.entity.user.User> findByIsActive(boolean isActive);
    
    @org.springframework.data.jpa.repository.Query(value = "SELECT u FROM User u WHERE u.role = :role AND u.isActive = true")
    @org.jetbrains.annotations.NotNull()
    public abstract java.util.List<uz.lms.app.entity.user.User> findActiveByRole(@org.springframework.data.repository.query.Param(value = "role")
    @org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.user.Role role);
    
    @org.springframework.data.jpa.repository.Query(value = "SELECT u FROM User u WHERE (LOWER(u.firstName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR LOWER(u.lastName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR LOWER(u.email) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR LOWER(u.username) LIKE LOWER(CONCAT('%', :searchTerm, '%'))) AND u.isActive = true")
    @org.jetbrains.annotations.NotNull()
    public abstract java.util.List<uz.lms.app.entity.user.User> searchActiveUsers(@org.springframework.data.repository.query.Param(value = "searchTerm")
    @org.jetbrains.annotations.NotNull()
    java.lang.String searchTerm);
}