package uz.lms.app.service.user

import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith
import org.mockito.InjectMocks
import org.mockito.Mock
import org.mockito.junit.jupiter.MockitoExtension
import org.mockito.kotlin.any
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever
import org.springframework.security.crypto.password.PasswordEncoder
import uz.lms.app.dto.user.UserCreateDto
import uz.lms.app.dto.user.UserResponseDto
import uz.lms.app.entity.user.Role
import uz.lms.app.entity.user.User
import uz.lms.app.mapper.user.UserMapper
import uz.lms.app.repository.user.UserRepository
import java.util.*
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertNotNull

@ExtendWith(MockitoExtension::class)
class UserServiceTest {

    @Mock
    private lateinit var userRepository: UserRepository

    @Mock
    private lateinit var userMapper: UserMapper

    @Mock
    private lateinit var passwordEncoder: PasswordEncoder

    @InjectMocks
    private lateinit var userService: UserService

    private lateinit var testUser: User
    private lateinit var testUserDto: UserResponseDto

    @BeforeEach
    fun setUp() {
        testUser = User(
            id = 1L,
            username = "testuser",
            email = "test@example.com",
            password = "encodedPassword",
            firstName = "Test",
            lastName = "User",
            role = Role.STUDENT,
            isActive = true
        )

        testUserDto = UserResponseDto(
            id = 1L,
            username = "testuser",
            email = "test@example.com",
            firstName = "Test",
            lastName = "User",
            phoneNumber = null,
            role = Role.STUDENT,
            isActive = true,
            createdDate = null,
            lastModifiedDate = null
        )
    }

    @Test
    fun `createUser should return UserResponseDto when user is created successfully`() {
        // Given
        val createDto = UserCreateDto(
            username = "testuser",
            email = "test@example.com",
            password = "password123",
            firstName = "Test",
            lastName = "User",
            phoneNumber = null,
            role = Role.STUDENT
        )

        whenever(userRepository.existsByUsername("testuser")).thenReturn(false)
        whenever(userRepository.existsByEmail("test@example.com")).thenReturn(false)
        whenever(passwordEncoder.encode("password123")).thenReturn("encodedPassword")
        whenever(userRepository.save(any<User>())).thenReturn(testUser)
        whenever(userMapper.toResponseDto(testUser)).thenReturn(testUserDto)

        // When
        val result = userService.createUser(createDto)

        // Then
        assertNotNull(result)
        assertEquals("testuser", result.username)
        assertEquals(Role.STUDENT, result.role)

        verify(userRepository).existsByUsername("testuser")
        verify(userRepository).existsByEmail("test@example.com")
        verify(passwordEncoder).encode("password123")
        verify(userRepository).save(any<User>())
        verify(userMapper).toResponseDto(testUser)
    }

    @Test
    fun `createUser should throw exception when username already exists`() {
        // Given
        val createDto = UserCreateDto(
            username = "testuser",
            email = "test@example.com",
            password = "password123",
            firstName = "Test",
            lastName = "User",
            phoneNumber = null,
            role = Role.STUDENT
        )

        whenever(userRepository.existsByUsername("testuser")).thenReturn(true)

        // When & Then
        val exception = assertFailsWith<IllegalArgumentException> {
            userService.createUser(createDto)
        }

        assertEquals("Username is already taken", exception.message)
        verify(userRepository).existsByUsername("testuser")
    }

    @Test
    fun `createUser should throw exception when email already exists`() {
        // Given
        val createDto = UserCreateDto(
            username = "testuser",
            email = "test@example.com",
            password = "password123",
            firstName = "Test",
            lastName = "User",
            phoneNumber = null,
            role = Role.STUDENT
        )

        whenever(userRepository.existsByUsername("testuser")).thenReturn(false)
        whenever(userRepository.existsByEmail("test@example.com")).thenReturn(true)

        // When & Then
        val exception = assertFailsWith<IllegalArgumentException> {
            userService.createUser(createDto)
        }

        assertEquals("Email is already in use", exception.message)
        verify(userRepository).existsByUsername("testuser")
        verify(userRepository).existsByEmail("test@example.com")
    }
}
