package uz.lms.app.controller.user

import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.Parameter
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import org.springframework.data.domain.Page
import org.springframework.data.domain.PageRequest
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.security.access.prepost.PreAuthorize
import org.springframework.web.bind.annotation.*
import uz.lms.app.dto.user.UserCreateDto
import uz.lms.app.dto.user.UserDto
import uz.lms.app.dto.user.UserResponseDto
import uz.lms.app.dto.user.UserUpdateDto
import uz.lms.app.entity.user.Role
import uz.lms.app.service.user.UserService

@RestController
@RequestMapping("/api/users")
@Tag(name = "User Management", description = "User management APIs")
class UserController(
    private val userService: UserService
) {

    @GetMapping("/{id}")
    @Operation(summary = "Get user by ID", description = "Get user information by ID")
    @PreAuthorize("hasRole('ADMIN') or @userService.getUserById(#id).username == authentication.name")
    fun getUserById(@Parameter(description = "User ID") @PathVariable id: Long): ResponseEntity<UserDto> {
        val user = userService.getUserById(id)
        return ResponseEntity.ok(user)
    }

    @GetMapping
    @Operation(summary = "Get all users", description = "Get paginated list of all users")
    @PreAuthorize("hasRole('ADMIN')")
    fun getAllUsers(
        @RequestParam(defaultValue = "0") page: Int,
        @RequestParam(defaultValue = "10") size: Int
    ): ResponseEntity<Page<UserDto>> {
        val pageable = PageRequest.of(page, size)
        val users = userService.getAllUsers(pageable)
        return ResponseEntity.ok(users)
    }

    @GetMapping("/search")
    @Operation(summary = "Search users", description = "Search users by name, email or username")
    @PreAuthorize("hasRole('ADMIN')")
    fun searchUsers(
        @RequestParam searchTerm: String,
        @RequestParam(defaultValue = "0") page: Int,
        @RequestParam(defaultValue = "10") size: Int
    ): ResponseEntity<Page<UserDto>> {
        val pageable = PageRequest.of(page, size)
        val users = userService.searchUsers(searchTerm, pageable)
        return ResponseEntity.ok(users)
    }

    @GetMapping("/role/{role}")
    @Operation(summary = "Get users by role", description = "Get all users with specific role")
    @PreAuthorize("hasRole('ADMIN')")
    fun getUsersByRole(@Parameter(description = "User role") @PathVariable role: Role): ResponseEntity<List<UserDto>> {
        val users = userService.getUsersByRole(role)
        return ResponseEntity.ok(users)
    }

    @PostMapping
    @Operation(summary = "Create user", description = "Create a new user")
    @PreAuthorize("hasRole('ADMIN')")
    fun createUser(@Valid @RequestBody createDto: UserCreateDto): ResponseEntity<UserResponseDto> {
        val user = userService.createUser(createDto)
        return ResponseEntity.status(HttpStatus.CREATED).body(user)
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update user", description = "Update user information")
    @PreAuthorize("hasRole('ADMIN') or @userService.getUserById(#id).username == authentication.name")
    fun updateUser(
        @Parameter(description = "User ID") @PathVariable id: Long,
        @Valid @RequestBody updateDto: UserUpdateDto
    ): ResponseEntity<UserResponseDto> {
        val user = userService.updateUser(id, updateDto)
        return ResponseEntity.ok(user)
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete user", description = "Delete user by ID")
    @PreAuthorize("hasRole('ADMIN')")
    fun deleteUser(@Parameter(description = "User ID") @PathVariable id: Long): ResponseEntity<Unit> {
        userService.deleteUser(id)
        return ResponseEntity.noContent().build()
    }

    @PutMapping("/{id}/role/{role}")
    @Operation(summary = "Change user role", description = "Change user role")
    @PreAuthorize("hasRole('ADMIN')")
    fun changeUserRole(
        @Parameter(description = "User ID") @PathVariable id: Long,
        @Parameter(description = "New role") @PathVariable role: Role
    ): ResponseEntity<UserResponseDto> {
        val user = userService.changeUserRole(id, role)
        return ResponseEntity.ok(user)
    }
}
