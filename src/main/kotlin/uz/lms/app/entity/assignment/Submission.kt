package uz.lms.app.entity.assignment

import jakarta.persistence.*
import jakarta.validation.constraints.Size
import org.springframework.data.annotation.CreatedBy
import org.springframework.data.annotation.CreatedDate
import org.springframework.data.annotation.LastModifiedBy
import org.springframework.data.annotation.LastModifiedDate
import org.springframework.data.jpa.domain.support.AuditingEntityListener
import uz.lms.app.entity.BaseEntity
import uz.lms.app.entity.user.User
import java.time.LocalDateTime

@Entity
@Table(name = "submissions")
data class Submission(
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    val status: SubmissionStatus,

    @Column(length = 1000)
    val feedback: String? = null,

    @Column
    val submittedAt: LocalDateTime? = null,

    @Column
    val fileUrl: String? = null,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", nullable = false)
    val student: uz.lms.app.entity.user.User,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "assignment_id", nullable = false)
    val assignment: Assignment

) : BaseEntity()

enum class SubmissionStatus {
    SUBMITTED,
    GRADED,
    LATE
}
