package uz.lms.app.dto.notification

import uz.lms.app.entity.notification.NotificationType
import java.time.LocalDateTime

data class NotificationDto(
    val id: Long?,
    val title: String,
    val message: String?,
    val type: NotificationType,
    val isRead: Boolean,
    val readAt: LocalDateTime?,
    val recipientId: Long,
    val recipientName: String,
    val senderId: Long?,
    val senderName: String?,
    val relatedEntityType: String?,
    val relatedEntityId: Long?,
    val createdDate: LocalDateTime?,
    val lastModifiedDate: LocalDateTime?
)

data class NotificationCreateDto(
    val title: String,
    val message: String?,
    val type: NotificationType,
    val recipientId: Long,
    val senderId: Long?,
    val relatedEntityType: String?,
    val relatedEntityId: Long?
)

data class NotificationUpdateDto(
    val isRead: Boolean?,
    val readAt: LocalDateTime?
)

data class NotificationResponseDto(
    val id: Long?,
    val title: String,
    val message: String?,
    val type: NotificationType,
    val isRead: Boolean,
    val readAt: LocalDateTime?,
    val recipientId: Long,
    val senderId: Long?,
    val relatedEntityType: String?,
    val relatedEntityId: Long?,
    val createdDate: LocalDateTime?,
    val lastModifiedDate: LocalDateTime?
)
