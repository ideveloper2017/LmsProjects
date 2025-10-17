package uz.lms.app.repository.notification;

@org.springframework.stereotype.Repository()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bg\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J\u0012\u0010\u0004\u001a\u00020\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H'J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nH&J\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0006H&J\u001e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000fH&J\u001e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0012H&J\u001e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0016H&J\"\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\f2\b\b\u0001\u0010\u0018\u001a\u00020\u00192\b\b\u0001\u0010\u001a\u001a\u00020\u0003H'J\u0018\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\f2\b\b\u0001\u0010\u0005\u001a\u00020\u0006H'\u00a8\u0006\u001c"}, d2 = {"Luz/lms/app/repository/notification/NotificationRepository;", "Lorg/springframework/data/jpa/repository/JpaRepository;", "Luz/lms/app/entity/notification/Notification;", "", "countUnreadByRecipient", "recipient", "Luz/lms/app/entity/user/User;", "deleteByRecipientAndCreatedDateBefore", "", "beforeDate", "Ljava/time/LocalDateTime;", "findByRecipient", "", "findByRecipientAndIsRead", "isRead", "", "findByRecipientAndType", "type", "Luz/lms/app/entity/notification/NotificationType;", "findByRecipientOrderByCreatedDateDesc", "Lorg/springframework/data/domain/Page;", "pageable", "Lorg/springframework/data/domain/Pageable;", "findByRelatedEntity", "entityType", "", "entityId", "findUnreadByRecipient", "lms-backend"})
public abstract interface NotificationRepository extends org.springframework.data.jpa.repository.JpaRepository<uz.lms.app.entity.notification.Notification, java.lang.Long> {
    
    @org.jetbrains.annotations.NotNull()
    public abstract java.util.List<uz.lms.app.entity.notification.Notification> findByRecipient(@org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.user.User recipient);
    
    @org.jetbrains.annotations.NotNull()
    public abstract java.util.List<uz.lms.app.entity.notification.Notification> findByRecipientAndIsRead(@org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.user.User recipient, boolean isRead);
    
    @org.jetbrains.annotations.NotNull()
    public abstract org.springframework.data.domain.Page<uz.lms.app.entity.notification.Notification> findByRecipientOrderByCreatedDateDesc(@org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.user.User recipient, @org.jetbrains.annotations.NotNull()
    org.springframework.data.domain.Pageable pageable);
    
    @org.jetbrains.annotations.NotNull()
    public abstract java.util.List<uz.lms.app.entity.notification.Notification> findByRecipientAndType(@org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.user.User recipient, @org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.notification.NotificationType type);
    
    @org.springframework.data.jpa.repository.Query(value = "SELECT n FROM Notification n WHERE n.recipient = :recipient AND n.isRead = false ORDER BY n.createdDate DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract java.util.List<uz.lms.app.entity.notification.Notification> findUnreadByRecipient(@org.springframework.data.repository.query.Param(value = "recipient")
    @org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.user.User recipient);
    
    @org.springframework.data.jpa.repository.Query(value = "SELECT COUNT(n) FROM Notification n WHERE n.recipient = :recipient AND n.isRead = false")
    public abstract long countUnreadByRecipient(@org.springframework.data.repository.query.Param(value = "recipient")
    @org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.user.User recipient);
    
    public abstract void deleteByRecipientAndCreatedDateBefore(@org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.user.User recipient, @org.jetbrains.annotations.NotNull()
    java.time.LocalDateTime beforeDate);
    
    @org.springframework.data.jpa.repository.Query(value = "SELECT n FROM Notification n WHERE n.relatedEntityType = :entityType AND n.relatedEntityId = :entityId")
    @org.jetbrains.annotations.NotNull()
    public abstract java.util.List<uz.lms.app.entity.notification.Notification> findByRelatedEntity(@org.springframework.data.repository.query.Param(value = "entityType")
    @org.jetbrains.annotations.NotNull()
    java.lang.String entityType, @org.springframework.data.repository.query.Param(value = "entityId")
    long entityId);
}