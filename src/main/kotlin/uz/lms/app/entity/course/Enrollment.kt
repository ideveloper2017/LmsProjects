package uz.lms.app.entity.course

import jakarta.persistence.*
import org.springframework.data.annotation.CreatedBy
import org.springframework.data.annotation.CreatedDate
import org.springframework.data.annotation.LastModifiedBy
import org.springframework.data.annotation.LastModifiedDate
import org.springframework.data.jpa.domain.support.AuditingEntityListener
import uz.lms.app.entity.BaseEntity
import uz.lms.app.entity.user.User
import java.time.LocalDateTime

@Entity
@Table(name = "enrollments")
data class Enrollment(
    @Column(nullable = false)
    val enrolledAt: LocalDateTime = LocalDateTime.now(),

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    val status: EnrollmentStatus,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", nullable = false)
    val student: User,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "course_id", nullable = false)
    val course: Course

) : BaseEntity()

enum class EnrollmentStatus {
    ENROLLED,
    IN_PROGRESS,
    COMPLETED,
    DROPPED
}
