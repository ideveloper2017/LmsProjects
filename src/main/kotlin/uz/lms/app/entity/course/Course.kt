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
import java.math.BigDecimal
import java.time.LocalDateTime

@Entity
@Table(name = "courses")
data class Course(
    @NotBlank
    @Size(max = 200)
    @Column(nullable = false)
    var title: String,

    @Size(max = 1000)
    @Column(length = 1000)
    var description: String? = null,

    @Column(precision = 10, scale = 2)
    var price: BigDecimal? = null,

    @Column(nullable = false)
    var isPublished: Boolean = false,

    @Column(nullable = false)
    var maxStudents: Int? = null,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tutor_id", nullable = false)
    val tutor: uz.lms.app.entity.user.User,

    @OneToMany(mappedBy = "course", cascade = [CascadeType.ALL], fetch = FetchType.LAZY)
    val sections: List<Section> = mutableListOf()

) : BaseEntity()
