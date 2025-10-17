package uz.lms.app.entity.grade

import jakarta.persistence.*
import jakarta.validation.constraints.Max
import jakarta.validation.constraints.Min
import jakarta.validation.constraints.Size
import org.springframework.data.annotation.CreatedBy
import org.springframework.data.annotation.CreatedDate
import org.springframework.data.annotation.LastModifiedBy
import org.springframework.data.annotation.LastModifiedDate
import org.springframework.data.jpa.domain.support.AuditingEntityListener
import uz.lms.app.entity.BaseEntity
import uz.lms.app.entity.assignment.Assignment
import uz.lms.app.entity.course.Course
import uz.lms.app.entity.user.User
import java.time.LocalDateTime

@Entity
@Table(name = "grades")
data class Grade(
    @Min(0)
    @Max(100)
    @Column(nullable = false)
    val score: Int,

    @Column
    val letterGrade: String? = null,

    @Size(max = 1000)
    @Column(length = 1000)
    val comments: String? = null,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", nullable = false)
    val student: User,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "course_id", nullable = false)
    val course: Course,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "assignment_id")
    val assignment: Assignment? = null

) : BaseEntity()
