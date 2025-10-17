package uz.lms.app.entity.assignment

import jakarta.persistence.*
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size
import org.springframework.data.annotation.CreatedBy
import org.springframework.data.annotation.CreatedDate
import org.springframework.data.annotation.LastModifiedBy
import org.springframework.data.annotation.LastModifiedDate
import org.springframework.data.jpa.domain.support.AuditingEntityListener
import uz.lms.app.entity.BaseEntity
import uz.lms.app.entity.course.Course
import java.time.LocalDateTime

@Entity
@Table(name = "assignments")
data class Assignment(
    @NotBlank
    @Size(max = 200)
    @Column(nullable = false)
    val title: String,

    @Size(max = 1000)
    @Column(length = 1000)
    val description: String? = null,

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    val type: AssignmentType,

    @Column(nullable = false)
    val points: Int,

    @Column(nullable = false)
    val dueDate: LocalDateTime,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "course_id", nullable = false)
    val course: Course

) : BaseEntity()

enum class AssignmentType {
    QUIZ,
    HOMEWORK,
    PROJECT,
    EXAM
}
