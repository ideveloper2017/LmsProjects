package uz.lms.app.entity.user

import jakarta.persistence.*
import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size
import org.springframework.data.annotation.CreatedBy
import org.springframework.data.annotation.CreatedDate
import org.springframework.data.annotation.LastModifiedBy
import org.springframework.data.annotation.LastModifiedDate
import org.springframework.data.jpa.domain.support.AuditingEntityListener
import uz.lms.app.entity.BaseEntity

@Entity
@Table(name = "users")
@EntityListeners(AuditingEntityListener::class)
class User(
    @NotBlank
    @Size(min = 3, max = 50)
    @Column(unique = true, nullable = false)
    val username: String,

    @NotBlank
    @Email
    @Column(unique = true, nullable = false)
    val email: String,

    @NotBlank
    @Size(min = 6)
    @Column(nullable = false)
    var password: String,

    @NotBlank
    @Size(max = 100)
    @Column(nullable = false)
    var firstName: String,

    @NotBlank
    @Size(max = 100)
    @Column(nullable = false)
    var lastName: String,

    @Column(nullable = false)
    var phoneNumber: String? = null,

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    var role: Role,

    @Column(nullable = false)
    var isActive: Boolean = true

) : BaseEntity() {

    fun getFullName(): String = "$firstName $lastName"

    override fun toString(): String {
        return "User(username='$username', email='$email', firstName='$firstName', lastName='$lastName', role=$role, isActive=$isActive)"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is User) return false
        return username == other.username && email == other.email
    }

    override fun hashCode(): Int {
        return username.hashCode() * 31 + email.hashCode()
    }
}

enum class Role {
    ADMIN,
    TUTOR,
    STUDENT,
    MANAGER
}
