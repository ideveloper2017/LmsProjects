package uz.lms.app.controller.user;

@org.springframework.web.bind.annotation.RestController()
@org.springframework.web.bind.annotation.RequestMapping(value = {"/api/users"})
@io.swagger.v3.oas.annotations.tags.Tag(name = "User Management", description = "User management APIs")
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\"\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000bH\u0017J\u0018\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\r\u001a\u00020\u000eH\u0017J\u0018\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u00062\b\b\u0001\u0010\b\u001a\u00020\tH\u0017J(\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u00062\b\b\u0001\u0010\u0014\u001a\u00020\u00152\b\b\u0001\u0010\u0016\u001a\u00020\u0015H\u0017J\u0018\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00130\u00062\b\b\u0001\u0010\b\u001a\u00020\tH\u0017J\u001e\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00190\u00062\b\b\u0001\u0010\n\u001a\u00020\u000bH\u0017J2\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u00062\b\b\u0001\u0010\u001b\u001a\u00020\u001c2\b\b\u0001\u0010\u0014\u001a\u00020\u00152\b\b\u0001\u0010\u0016\u001a\u00020\u0015H\u0017J\"\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\u001e\u001a\u00020\u001fH\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006 "}, d2 = {"Luz/lms/app/controller/user/UserController;", "", "userService", "Luz/lms/app/service/user/UserService;", "(Luz/lms/app/service/user/UserService;)V", "changeUserRole", "Lorg/springframework/http/ResponseEntity;", "Luz/lms/app/dto/user/UserResponseDto;", "id", "", "role", "Luz/lms/app/entity/user/Role;", "createUser", "createDto", "Luz/lms/app/dto/user/UserCreateDto;", "deleteUser", "", "getAllUsers", "Lorg/springframework/data/domain/Page;", "Luz/lms/app/dto/user/UserDto;", "page", "", "size", "getUserById", "getUsersByRole", "", "searchUsers", "searchTerm", "", "updateUser", "updateDto", "Luz/lms/app/dto/user/UserUpdateDto;", "lms-backend"})
public class UserController {
    @org.jetbrains.annotations.NotNull()
    private final uz.lms.app.service.user.UserService userService = null;
    
    public UserController(@org.jetbrains.annotations.NotNull()
    uz.lms.app.service.user.UserService userService) {
        super();
    }
    
    @org.springframework.web.bind.annotation.GetMapping(value = {"/{id}"})
    @io.swagger.v3.oas.annotations.Operation(summary = "Get user by ID", description = "Get user information by ID")
    @org.springframework.security.access.prepost.PreAuthorize(value = "hasRole('ADMIN') or @userService.getUserById(#id).username == authentication.name")
    @org.jetbrains.annotations.NotNull()
    public org.springframework.http.ResponseEntity<uz.lms.app.dto.user.UserDto> getUserById(@io.swagger.v3.oas.annotations.Parameter(description = "User ID")
    @org.springframework.web.bind.annotation.PathVariable()
    long id) {
        return null;
    }
    
    @org.springframework.web.bind.annotation.GetMapping()
    @io.swagger.v3.oas.annotations.Operation(summary = "Get all users", description = "Get paginated list of all users")
    @org.springframework.security.access.prepost.PreAuthorize(value = "hasRole('ADMIN')")
    @org.jetbrains.annotations.NotNull()
    public org.springframework.http.ResponseEntity<org.springframework.data.domain.Page<uz.lms.app.dto.user.UserDto>> getAllUsers(@org.springframework.web.bind.annotation.RequestParam(defaultValue = "0")
    int page, @org.springframework.web.bind.annotation.RequestParam(defaultValue = "10")
    int size) {
        return null;
    }
    
    @org.springframework.web.bind.annotation.GetMapping(value = {"/search"})
    @io.swagger.v3.oas.annotations.Operation(summary = "Search users", description = "Search users by name, email or username")
    @org.springframework.security.access.prepost.PreAuthorize(value = "hasRole('ADMIN')")
    @org.jetbrains.annotations.NotNull()
    public org.springframework.http.ResponseEntity<org.springframework.data.domain.Page<uz.lms.app.dto.user.UserDto>> searchUsers(@org.springframework.web.bind.annotation.RequestParam()
    @org.jetbrains.annotations.NotNull()
    java.lang.String searchTerm, @org.springframework.web.bind.annotation.RequestParam(defaultValue = "0")
    int page, @org.springframework.web.bind.annotation.RequestParam(defaultValue = "10")
    int size) {
        return null;
    }
    
    @org.springframework.web.bind.annotation.GetMapping(value = {"/role/{role}"})
    @io.swagger.v3.oas.annotations.Operation(summary = "Get users by role", description = "Get all users with specific role")
    @org.springframework.security.access.prepost.PreAuthorize(value = "hasRole('ADMIN')")
    @org.jetbrains.annotations.NotNull()
    public org.springframework.http.ResponseEntity<java.util.List<uz.lms.app.dto.user.UserDto>> getUsersByRole(@io.swagger.v3.oas.annotations.Parameter(description = "User role")
    @org.springframework.web.bind.annotation.PathVariable()
    @org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.user.Role role) {
        return null;
    }
    
    @org.springframework.web.bind.annotation.PostMapping()
    @io.swagger.v3.oas.annotations.Operation(summary = "Create user", description = "Create a new user")
    @org.springframework.security.access.prepost.PreAuthorize(value = "hasRole('ADMIN')")
    @org.jetbrains.annotations.NotNull()
    public org.springframework.http.ResponseEntity<uz.lms.app.dto.user.UserResponseDto> createUser(@jakarta.validation.Valid()
    @org.springframework.web.bind.annotation.RequestBody()
    @org.jetbrains.annotations.NotNull()
    uz.lms.app.dto.user.UserCreateDto createDto) {
        return null;
    }
    
    @org.springframework.web.bind.annotation.PutMapping(value = {"/{id}"})
    @io.swagger.v3.oas.annotations.Operation(summary = "Update user", description = "Update user information")
    @org.springframework.security.access.prepost.PreAuthorize(value = "hasRole('ADMIN') or @userService.getUserById(#id).username == authentication.name")
    @org.jetbrains.annotations.NotNull()
    public org.springframework.http.ResponseEntity<uz.lms.app.dto.user.UserResponseDto> updateUser(@io.swagger.v3.oas.annotations.Parameter(description = "User ID")
    @org.springframework.web.bind.annotation.PathVariable()
    long id, @jakarta.validation.Valid()
    @org.springframework.web.bind.annotation.RequestBody()
    @org.jetbrains.annotations.NotNull()
    uz.lms.app.dto.user.UserUpdateDto updateDto) {
        return null;
    }
    
    @org.springframework.web.bind.annotation.DeleteMapping(value = {"/{id}"})
    @io.swagger.v3.oas.annotations.Operation(summary = "Delete user", description = "Delete user by ID")
    @org.springframework.security.access.prepost.PreAuthorize(value = "hasRole('ADMIN')")
    @org.jetbrains.annotations.NotNull()
    public org.springframework.http.ResponseEntity<kotlin.Unit> deleteUser(@io.swagger.v3.oas.annotations.Parameter(description = "User ID")
    @org.springframework.web.bind.annotation.PathVariable()
    long id) {
        return null;
    }
    
    @org.springframework.web.bind.annotation.PutMapping(value = {"/{id}/role/{role}"})
    @io.swagger.v3.oas.annotations.Operation(summary = "Change user role", description = "Change user role")
    @org.springframework.security.access.prepost.PreAuthorize(value = "hasRole('ADMIN')")
    @org.jetbrains.annotations.NotNull()
    public org.springframework.http.ResponseEntity<uz.lms.app.dto.user.UserResponseDto> changeUserRole(@io.swagger.v3.oas.annotations.Parameter(description = "User ID")
    @org.springframework.web.bind.annotation.PathVariable()
    long id, @io.swagger.v3.oas.annotations.Parameter(description = "New role")
    @org.springframework.web.bind.annotation.PathVariable()
    @org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.user.Role role) {
        return null;
    }
}