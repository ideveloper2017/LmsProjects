package uz.lms.app.entity.notification

import jakarta.persistence.*
import jakarta.validation.constraints.NotBlank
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
@Table(name = "notifications")
data class Notification(
    @NotBlank
    @Size(max = 200)
    @Column(nullable = false)
    val title: String,

    @Size(max = 1000)
    @Column(length = 1000)
    val message: String? = null,

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    val type: NotificationType,

    @Column(nullable = false)
    val isRead: Boolean = false,

    @Column
    val readAt: LocalDateTime? = null,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "recipient_id", nullable = false)
    val recipient: User,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sender_id")
    val sender: User? = null,

    @Column
    val relatedEntityType: String? = null,

    @Column
    val relatedEntityId: Long? = null

) : BaseEntity()

enum class NotificationType {
    COURSE_UPDATE,
    GRADE_POSTED,
    NEW_MESSAGE,
    SYSTEM_ANNOUNCEMENT
}
