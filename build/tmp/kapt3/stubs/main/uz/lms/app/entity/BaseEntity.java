package uz.lms.app.entity;

@jakarta.persistence.MappedSuperclass()
@jakarta.persistence.EntityListeners(value = {org.springframework.data.jpa.domain.support.AuditingEntityListener.class})
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\f\b'\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR \u0010\t\u001a\u0004\u0018\u00010\n8\u0016@\u0016X\u0097\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0016@\u0016X\u0097\u000e\u00a2\u0006\u0010\n\u0002\u0010\u0015\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R \u0010\u0016\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0006\"\u0004\b\u0018\u0010\bR \u0010\u0019\u001a\u0004\u0018\u00010\n8\u0016@\u0016X\u0097\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\f\"\u0004\b\u001b\u0010\u000e\u00a8\u0006\u001c"}, d2 = {"Luz/lms/app/entity/BaseEntity;", "Ljava/io/Serializable;", "()V", "createdBy", "", "getCreatedBy", "()Ljava/lang/String;", "setCreatedBy", "(Ljava/lang/String;)V", "createdDate", "Ljava/time/LocalDateTime;", "getCreatedDate", "()Ljava/time/LocalDateTime;", "setCreatedDate", "(Ljava/time/LocalDateTime;)V", "id", "", "getId", "()Ljava/lang/Long;", "setId", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "lastModifiedBy", "getLastModifiedBy", "setLastModifiedBy", "lastModifiedDate", "getLastModifiedDate", "setLastModifiedDate", "lms-backend"})
public abstract class BaseEntity implements java.io.Serializable {
    @jakarta.persistence.Id()
    @jakarta.persistence.GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    @org.jetbrains.annotations.Nullable()
    private java.lang.Long id;
    @org.springframework.data.annotation.CreatedDate()
    @jakarta.persistence.Column(nullable = false, updatable = false)
    @org.jetbrains.annotations.Nullable()
    private java.time.LocalDateTime createdDate;
    @org.springframework.data.annotation.CreatedBy()
    @jakarta.persistence.Column(updatable = false)
    @org.jetbrains.annotations.Nullable()
    private java.lang.String createdBy;
    @org.springframework.data.annotation.LastModifiedDate()
    @jakarta.persistence.Column(nullable = false)
    @org.jetbrains.annotations.Nullable()
    private java.time.LocalDateTime lastModifiedDate;
    @org.springframework.data.annotation.LastModifiedBy()
    @org.jetbrains.annotations.Nullable()
    private java.lang.String lastModifiedBy;
    
    public BaseEntity() {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public java.lang.Long getId() {
        return null;
    }
    
    public void setId(@org.jetbrains.annotations.Nullable()
    java.lang.Long p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public java.time.LocalDateTime getCreatedDate() {
        return null;
    }
    
    public void setCreatedDate(@org.jetbrains.annotations.Nullable()
    java.time.LocalDateTime p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public java.lang.String getCreatedBy() {
        return null;
    }
    
    public void setCreatedBy(@org.jetbrains.annotations.Nullable()
    java.lang.String p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public java.time.LocalDateTime getLastModifiedDate() {
        return null;
    }
    
    public void setLastModifiedDate(@org.jetbrains.annotations.Nullable()
    java.time.LocalDateTime p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public java.lang.String getLastModifiedBy() {
        return null;
    }
    
    public void setLastModifiedBy(@org.jetbrains.annotations.Nullable()
    java.lang.String p0) {
    }
}