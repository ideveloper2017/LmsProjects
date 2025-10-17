package uz.lms.app.service.user

import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.security.core.userdetails.UserDetailsService
import org.springframework.security.core.userdetails.UsernameNotFoundException
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import uz.lms.app.dto.user.UserCreateDto
import uz.lms.app.dto.user.UserDto
import uz.lms.app.dto.user.UserResponseDto
import uz.lms.app.dto.user.UserUpdateDto
import uz.lms.app.entity.user.Role
import uz.lms.app.entity.user.User
import uz.lms.app.repository.user.UserRepository
import uz.lms.app.security.UserPrincipal

@Service
@Transactional(readOnly = true)
class UserService(
    private val userRepository: UserRepository,
    private val passwordEncoder: PasswordEncoder
) : UserDetailsService {

    override fun loadUserByUsername(username: String): UserDetails {
        val user = userRepository.findByUsername(username)
            .orElseThrow { UsernameNotFoundException("User not found with username: $username") }
        return UserPrincipal(user)
    }

    fun getUserById(id: Long): UserDto {
        val user = findUserById(id)
        return mapToDto(user)
    }

    fun getAllUsers(pageable: Pageable): Page<UserDto> {
        return userRepository.findAll(pageable).map { mapToDto(it) }
    }

    fun searchUsers(searchTerm: String, pageable: Pageable): Page<UserDto> {
        // For now, return all users - in a real application, you'd implement search in the repository
        return userRepository.findAll(pageable).map { mapToDto(it) }
    }

    fun getUsersByRole(role: Role): List<UserDto> {
        return userRepository.findByRole(role).map { mapToDto(it) }
    }

    @Transactional
    fun createUser(createDto: UserCreateDto): UserResponseDto {
        if (userRepository.existsByUsername(createDto.username)) {
            throw IllegalArgumentException("Username is already taken")
        }

        if (userRepository.existsByEmail(createDto.email)) {
            throw IllegalArgumentException("Email is already in use")
        }

        val user = mapToEntity(createDto)
        user.password = passwordEncoder.encode(createDto.password)

        val savedUser = userRepository.save(user)
        return mapToResponseDto(savedUser)
    }

    @Transactional
    fun updateUser(id: Long, updateDto: UserUpdateDto): UserResponseDto {
        val user = findUserById(id)

        if (updateDto.firstName != null) user.firstName = updateDto.firstName
        if (updateDto.lastName != null) user.lastName = updateDto.lastName
        if (updateDto.phoneNumber != null) user.phoneNumber = updateDto.phoneNumber
        if (updateDto.isActive != null) user.isActive = updateDto.isActive

        val updatedUser = userRepository.save(user)
        return mapToResponseDto(updatedUser)
    }

    @Transactional
    fun deleteUser(id: Long) {
        val user = findUserById(id)
        userRepository.delete(user)
    }

    @Transactional
    fun changeUserRole(id: Long, newRole: Role): UserResponseDto {
        val user = findUserById(id)
        user.role = newRole
        val updatedUser = userRepository.save(user)
        return mapToResponseDto(updatedUser)
    }

    fun getUserByUsername(username: String): UserDto {
        val user = userRepository.findByUsername(username)
            .orElseThrow { UsernameNotFoundException("User not found with username: $username") }
        return mapToDto(user)
    }

    fun getUserResponseByUsername(username: String): UserResponseDto {
        val user = userRepository.findByUsername(username)
            .orElseThrow { UsernameNotFoundException("User not found with username: $username") }
        return mapToResponseDto(user)
    }

    fun getUserByEmail(email: String): UserDto {
        val user = userRepository.findByEmail(email)
            .orElseThrow { UsernameNotFoundException("User not found with email: $email") }
        return mapToDto(user)
    }

    private fun findUserById(id: Long): User {
        return userRepository.findById(id)
            .orElseThrow { NoSuchElementException("User not found with id: $id") }
    }

    private fun mapToDto(user: User): UserDto {
        return UserDto(
            id = user.id,
            username = user.username,
            email = user.email,
            firstName = user.firstName,
            lastName = user.lastName,
            phoneNumber = user.phoneNumber,
            role = user.role,
            isActive = user.isActive,
            createdDate = user.createdDate,
            lastModifiedDate = user.lastModifiedDate,
            fullName = user.getFullName()
        )
    }

    private fun mapToEntity(createDto: UserCreateDto): User {
        return User(
            username = createDto.username,
            email = createDto.email,
            password = createDto.password, // Will be encoded before saving
            firstName = createDto.firstName,
            lastName = createDto.lastName,
            phoneNumber = createDto.phoneNumber,
            role = createDto.role
        )
    }

    private fun mapToResponseDto(user: User): UserResponseDto {
        return UserResponseDto(
            id = user.id,
            username = user.username,
            email = user.email,
            firstName = user.firstName,
            lastName = user.lastName,
            phoneNumber = user.phoneNumber,
            role = user.role,
            isActive = user.isActive,
            createdDate = user.createdDate,
            lastModifiedDate = user.lastModifiedDate
        )
    }
}
