package uz.lms.app.entity.notification;

@jakarta.persistence.Entity()
@jakarta.persistence.Table(name = "notifications")
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u001d\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001Be\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\u0002\u0010\u0011J\t\u0010!\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010#\u001a\u00020\u0006H\u00c6\u0003J\t\u0010$\u001a\u00020\bH\u00c6\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\nH\u00c6\u0003J\t\u0010&\u001a\u00020\fH\u00c6\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\fH\u00c6\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010)\u001a\u0004\u0018\u00010\u0010H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001aJr\u0010*\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u00c6\u0001\u00a2\u0006\u0002\u0010+J\u0013\u0010,\u001a\u00020\b2\b\u0010-\u001a\u0004\u0018\u00010.H\u00d6\u0003J\t\u0010/\u001a\u000200H\u00d6\u0001J\t\u00101\u001a\u00020\u0003H\u00d6\u0001R\u0016\u0010\u0007\u001a\u00020\b8\u0016X\u0097\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0012R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0016X\u0097\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0018\u0010\t\u001a\u0004\u0018\u00010\n8\u0016X\u0097\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u000b\u001a\u00020\f8\u0016X\u0097\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0016X\u0097\u0004\u00a2\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0016X\u0097\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0016X\u0097\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0016\u0010\u0002\u001a\u00020\u00038\u0016X\u0097\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0016\u0010\u0005\u001a\u00020\u00068\u0016X\u0097\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 \u00a8\u00062"}, d2 = {"Luz/lms/app/entity/notification/Notification;", "Luz/lms/app/entity/BaseEntity;", "title", "", "message", "type", "Luz/lms/app/entity/notification/NotificationType;", "isRead", "", "readAt", "Ljava/time/LocalDateTime;", "recipient", "Luz/lms/app/entity/user/User;", "sender", "relatedEntityType", "relatedEntityId", "", "(Ljava/lang/String;Ljava/lang/String;Luz/lms/app/entity/notification/NotificationType;ZLjava/time/LocalDateTime;Luz/lms/app/entity/user/User;Luz/lms/app/entity/user/User;Ljava/lang/String;Ljava/lang/Long;)V", "()Z", "getMessage", "()Ljava/lang/String;", "getReadAt", "()Ljava/time/LocalDateTime;", "getRecipient", "()Luz/lms/app/entity/user/User;", "getRelatedEntityId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getRelatedEntityType", "getSender", "getTitle", "getType", "()Luz/lms/app/entity/notification/NotificationType;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Luz/lms/app/entity/notification/NotificationType;ZLjava/time/LocalDateTime;Luz/lms/app/entity/user/User;Luz/lms/app/entity/user/User;Ljava/lang/String;Ljava/lang/Long;)Luz/lms/app/entity/notification/Notification;", "equals", "other", "", "hashCode", "", "toString", "lms-backend"})
public class Notification extends uz.lms.app.entity.BaseEntity {
    @jakarta.persistence.Column(nullable = false)
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String title = null;
    @jakarta.persistence.Column(length = 1000)
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String message = null;
    @jakarta.persistence.Enumerated(value = jakarta.persistence.EnumType.STRING)
    @jakarta.persistence.Column(nullable = false)
    @org.jetbrains.annotations.NotNull()
    private final uz.lms.app.entity.notification.NotificationType type = null;
    @jakarta.persistence.Column(nullable = false)
    private final boolean isRead = false;
    @jakarta.persistence.Column()
    @org.jetbrains.annotations.Nullable()
    private final java.time.LocalDateTime readAt = null;
    @jakarta.persistence.ManyToOne(fetch = jakarta.persistence.FetchType.LAZY)
    @jakarta.persistence.JoinColumn(name = "recipient_id", nullable = false)
    @org.jetbrains.annotations.NotNull()
    private final uz.lms.app.entity.user.User recipient = null;
    @jakarta.persistence.ManyToOne(fetch = jakarta.persistence.FetchType.LAZY)
    @jakarta.persistence.JoinColumn(name = "sender_id")
    @org.jetbrains.annotations.Nullable()
    private final uz.lms.app.entity.user.User sender = null;
    @jakarta.persistence.Column()
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String relatedEntityType = null;
    @jakarta.persistence.Column()
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Long relatedEntityId = null;
    
    public Notification(@jakarta.validation.constraints.NotBlank()
    @jakarta.validation.constraints.Size(max = 200)
    @org.jetbrains.annotations.NotNull()
    java.lang.String title, @jakarta.validation.constraints.Size(max = 1000)
    @org.jetbrains.annotations.Nullable()
    java.lang.String message, @org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.notification.NotificationType type, boolean isRead, @org.jetbrains.annotations.Nullable()
    java.time.LocalDateTime readAt, @org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.user.User recipient, @org.jetbrains.annotations.Nullable()
    uz.lms.app.entity.user.User sender, @org.jetbrains.annotations.Nullable()
    java.lang.String relatedEntityType, @org.jetbrains.annotations.Nullable()
    java.lang.Long relatedEntityId) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public java.lang.String getTitle() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public java.lang.String getMessage() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public uz.lms.app.entity.notification.NotificationType getType() {
        return null;
    }
    
    public boolean isRead() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public java.time.LocalDateTime getReadAt() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public uz.lms.app.entity.user.User getRecipient() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public uz.lms.app.entity.user.User getSender() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public java.lang.String getRelatedEntityType() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public java.lang.Long getRelatedEntityId() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component1() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component2() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final uz.lms.app.entity.notification.NotificationType component3() {
        return null;
    }
    
    public final boolean component4() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.time.LocalDateTime component5() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final uz.lms.app.entity.user.User component6() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final uz.lms.app.entity.user.User component7() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component8() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long component9() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final uz.lms.app.entity.notification.Notification copy(@jakarta.validation.constraints.NotBlank()
    @jakarta.validation.constraints.Size(max = 200)
    @org.jetbrains.annotations.NotNull()
    java.lang.String title, @jakarta.validation.constraints.Size(max = 1000)
    @org.jetbrains.annotations.Nullable()
    java.lang.String message, @org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.notification.NotificationType type, boolean isRead, @org.jetbrains.annotations.Nullable()
    java.time.LocalDateTime readAt, @org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.user.User recipient, @org.jetbrains.annotations.Nullable()
    uz.lms.app.entity.user.User sender, @org.jetbrains.annotations.Nullable()
    java.lang.String relatedEntityType, @org.jetbrains.annotations.Nullable()
    java.lang.Long relatedEntityId) {
        return null;
    }
    
    @java.lang.Override()
    public boolean equals(@org.jetbrains.annotations.Nullable()
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override()
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
}