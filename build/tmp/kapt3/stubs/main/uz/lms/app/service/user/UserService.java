package uz.lms.app.service.user;

@org.springframework.stereotype.Service()
@org.springframework.transaction.annotation.Transactional(readOnly = true)
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0017J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0017J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\nH\u0017J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\nH\u0012J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0010\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u0010\u001c\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u001bH\u0016J\u0010\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001bH\u0016J\u0016\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00160!2\u0006\u0010\"\u001a\u00020\fH\u0016J\u0010\u0010#\u001a\u00020$2\u0006\u0010\u001e\u001a\u00020\u001bH\u0016J\u0010\u0010%\u001a\u00020\u00162\u0006\u0010&\u001a\u00020\u0013H\u0012J\u0010\u0010'\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u000fH\u0012J\u0010\u0010(\u001a\u00020\b2\u0006\u0010&\u001a\u00020\u0013H\u0012J\u001e\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010*\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0018\u0010+\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010,\u001a\u00020-H\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006."}, d2 = {"Luz/lms/app/service/user/UserService;", "Lorg/springframework/security/core/userdetails/UserDetailsService;", "userRepository", "Luz/lms/app/repository/user/UserRepository;", "passwordEncoder", "Lorg/springframework/security/crypto/password/PasswordEncoder;", "(Luz/lms/app/repository/user/UserRepository;Lorg/springframework/security/crypto/password/PasswordEncoder;)V", "changeUserRole", "Luz/lms/app/dto/user/UserResponseDto;", "id", "", "newRole", "Luz/lms/app/entity/user/Role;", "createUser", "createDto", "Luz/lms/app/dto/user/UserCreateDto;", "deleteUser", "", "findUserById", "Luz/lms/app/entity/user/User;", "getAllUsers", "Lorg/springframework/data/domain/Page;", "Luz/lms/app/dto/user/UserDto;", "pageable", "Lorg/springframework/data/domain/Pageable;", "getUserByEmail", "email", "", "getUserById", "getUserByUsername", "username", "getUserResponseByUsername", "getUsersByRole", "", "role", "loadUserByUsername", "Lorg/springframework/security/core/userdetails/UserDetails;", "mapToDto", "user", "mapToEntity", "mapToResponseDto", "searchUsers", "searchTerm", "updateUser", "updateDto", "Luz/lms/app/dto/user/UserUpdateDto;", "lms-backend"})
public class UserService implements org.springframework.security.core.userdetails.UserDetailsService {
    @org.jetbrains.annotations.NotNull()
    private final uz.lms.app.repository.user.UserRepository userRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final org.springframework.security.crypto.password.PasswordEncoder passwordEncoder = null;
    
    public UserService(@org.jetbrains.annotations.NotNull()
    uz.lms.app.repository.user.UserRepository userRepository, @org.jetbrains.annotations.NotNull()
    org.springframework.security.crypto.password.PasswordEncoder passwordEncoder) {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public org.springframework.security.core.userdetails.UserDetails loadUserByUsername(@org.jetbrains.annotations.NotNull()
    java.lang.String username) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public uz.lms.app.dto.user.UserDto getUserById(long id) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public org.springframework.data.domain.Page<uz.lms.app.dto.user.UserDto> getAllUsers(@org.jetbrains.annotations.NotNull()
    org.springframework.data.domain.Pageable pageable) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public org.springframework.data.domain.Page<uz.lms.app.dto.user.UserDto> searchUsers(@org.jetbrains.annotations.NotNull()
    java.lang.String searchTerm, @org.jetbrains.annotations.NotNull()
    org.springframework.data.domain.Pageable pageable) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public java.util.List<uz.lms.app.dto.user.UserDto> getUsersByRole(@org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.user.Role role) {
        return null;
    }
    
    @org.springframework.transaction.annotation.Transactional()
    @org.jetbrains.annotations.NotNull()
    public uz.lms.app.dto.user.UserResponseDto createUser(@org.jetbrains.annotations.NotNull()
    uz.lms.app.dto.user.UserCreateDto createDto) {
        return null;
    }
    
    @org.springframework.transaction.annotation.Transactional()
    @org.jetbrains.annotations.NotNull()
    public uz.lms.app.dto.user.UserResponseDto updateUser(long id, @org.jetbrains.annotations.NotNull()
    uz.lms.app.dto.user.UserUpdateDto updateDto) {
        return null;
    }
    
    @org.springframework.transaction.annotation.Transactional()
    public void deleteUser(long id) {
    }
    
    @org.springframework.transaction.annotation.Transactional()
    @org.jetbrains.annotations.NotNull()
    public uz.lms.app.dto.user.UserResponseDto changeUserRole(long id, @org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.user.Role newRole) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public uz.lms.app.dto.user.UserDto getUserByUsername(@org.jetbrains.annotations.NotNull()
    java.lang.String username) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public uz.lms.app.dto.user.UserResponseDto getUserResponseByUsername(@org.jetbrains.annotations.NotNull()
    java.lang.String username) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public uz.lms.app.dto.user.UserDto getUserByEmail(@org.jetbrains.annotations.NotNull()
    java.lang.String email) {
        return null;
    }
    
    private uz.lms.app.entity.user.User findUserById(long id) {
        return null;
    }
    
    private uz.lms.app.dto.user.UserDto mapToDto(uz.lms.app.entity.user.User user) {
        return null;
    }
    
    private uz.lms.app.entity.user.User mapToEntity(uz.lms.app.dto.user.UserCreateDto createDto) {
        return null;
    }
    
    private uz.lms.app.dto.user.UserResponseDto mapToResponseDto(uz.lms.app.entity.user.User user) {
        return null;
    }
}