package uz.lms.app.entity.course

import jakarta.persistence.*
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size
import org.springframework.data.annotation.CreatedBy
import org.springframework.data.annotation.CreatedDate
import org.springframework.data.annotation.LastModifiedBy
import org.springframework.data.annotation.LastModifiedDate
import org.springframework.data.jpa.domain.support.AuditingEntityListener
import uz.lms.app.entity.BaseEntity
import java.time.LocalDateTime

@Entity
@Table(name = "sections")
data class Section(
    @NotBlank
    @Size(max = 200)
    @Column(nullable = false)
    val title: String,

    @Size(max = 1000)
    @Column(length = 1000)
    val description: String? = null,

    @Column(nullable = false)
    val orderIndex: Int,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "course_id", nullable = false)
    val course: Course,

    @OneToMany(mappedBy = "section", cascade = [CascadeType.ALL], fetch = FetchType.LAZY)
    val lessons: List<Lesson> = mutableListOf()

) : BaseEntity()
