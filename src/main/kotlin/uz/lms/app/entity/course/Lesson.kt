package uz.lms.app.entity.course

import jakarta.persistence.*
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size
import uz.lms.app.entity.BaseEntity


@Entity
@Table(name = "lessons")
data class Lesson(
    @NotBlank
    @Size(max = 200)
    @Column(nullable = false)
    val title: String,

    @Size(max = 2000)
    @Column(length = 2000)
    val content: String? = null,

    @Column
    val videoUrl: String? = null,

    @Column(nullable = false)
    val orderIndex: Int,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "section_id", nullable = false)
    val section: Section

) : BaseEntity()
