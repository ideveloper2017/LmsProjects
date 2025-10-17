package uz.lms.app.repository.notification

import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import org.springframework.stereotype.Repository
import uz.lms.app.entity.notification.Notification
import uz.lms.app.entity.notification.NotificationType
import uz.lms.app.entity.user.User

@Repository
interface NotificationRepository : JpaRepository<Notification, Long> {

    fun findByRecipient(recipient: User): List<Notification>

    fun findByRecipientAndIsRead(recipient: User, isRead: Boolean): List<Notification>

    fun findByRecipientOrderByCreatedDateDesc(recipient: User, pageable: Pageable): Page<Notification>

    fun findByRecipientAndType(recipient: User, type: NotificationType): List<Notification>

    @Query("SELECT n FROM Notification n WHERE n.recipient = :recipient AND n.isRead = false ORDER BY n.createdDate DESC")
    fun findUnreadByRecipient(@Param("recipient") recipient: User): List<Notification>

    @Query("SELECT COUNT(n) FROM Notification n WHERE n.recipient = :recipient AND n.isRead = false")
    fun countUnreadByRecipient(@Param("recipient") recipient: User): Long

    fun deleteByRecipientAndCreatedDateBefore(recipient: User, beforeDate: java.time.LocalDateTime)

    @Query("SELECT n FROM Notification n WHERE n.relatedEntityType = :entityType AND n.relatedEntityId = :entityId")
    fun findByRelatedEntity(@Param("entityType") entityType: String, @Param("entityId") entityId: Long): List<Notification>
}
