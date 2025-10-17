package uz.lms.app.dto.course;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u000fJ\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0017J\t\u0010 \u001a\u00020\u0005H\u00c6\u0003J\t\u0010!\u001a\u00020\u0007H\u00c6\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\t\u0010#\u001a\u00020\nH\u00c6\u0003J\t\u0010$\u001a\u00020\u0003H\u00c6\u0003J\t\u0010%\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003Jp\u0010(\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001\u00a2\u0006\u0002\u0010)J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010-\u001a\u00020\nH\u00d6\u0001J\t\u0010.\u001a\u00020/H\u00d6\u0001R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\f\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0013\u00a8\u00060"}, d2 = {"Luz/lms/app/dto/course/EnrollmentResponseDto;", "", "id", "", "enrolledAt", "Ljava/time/LocalDateTime;", "status", "Luz/lms/app/entity/course/EnrollmentStatus;", "completedAt", "progressPercentage", "", "studentId", "courseId", "createdDate", "lastModifiedDate", "(Ljava/lang/Long;Ljava/time/LocalDateTime;Luz/lms/app/entity/course/EnrollmentStatus;Ljava/time/LocalDateTime;IJJLjava/time/LocalDateTime;Ljava/time/LocalDateTime;)V", "getCompletedAt", "()Ljava/time/LocalDateTime;", "getCourseId", "()J", "getCreatedDate", "getEnrolledAt", "getId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getLastModifiedDate", "getProgressPercentage", "()I", "getStatus", "()Luz/lms/app/entity/course/EnrollmentStatus;", "getStudentId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Long;Ljava/time/LocalDateTime;Luz/lms/app/entity/course/EnrollmentStatus;Ljava/time/LocalDateTime;IJJLjava/time/LocalDateTime;Ljava/time/LocalDateTime;)Luz/lms/app/dto/course/EnrollmentResponseDto;", "equals", "", "other", "hashCode", "toString", "", "lms-backend"})
public final class EnrollmentResponseDto {
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Long id = null;
    @org.jetbrains.annotations.NotNull()
    private final java.time.LocalDateTime enrolledAt = null;
    @org.jetbrains.annotations.NotNull()
    private final uz.lms.app.entity.course.EnrollmentStatus status = null;
    @org.jetbrains.annotations.Nullable()
    private final java.time.LocalDateTime completedAt = null;
    private final int progressPercentage = 0;
    private final long studentId = 0L;
    private final long courseId = 0L;
    @org.jetbrains.annotations.Nullable()
    private final java.time.LocalDateTime createdDate = null;
    @org.jetbrains.annotations.Nullable()
    private final java.time.LocalDateTime lastModifiedDate = null;
    
    public EnrollmentResponseDto(@org.jetbrains.annotations.Nullable()
    java.lang.Long id, @org.jetbrains.annotations.NotNull()
    java.time.LocalDateTime enrolledAt, @org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.course.EnrollmentStatus status, @org.jetbrains.annotations.Nullable()
    java.time.LocalDateTime completedAt, int progressPercentage, long studentId, long courseId, @org.jetbrains.annotations.Nullable()
    java.time.LocalDateTime createdDate, @org.jetbrains.annotations.Nullable()
    java.time.LocalDateTime lastModifiedDate) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long getId() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.time.LocalDateTime getEnrolledAt() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final uz.lms.app.entity.course.EnrollmentStatus getStatus() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.time.LocalDateTime getCompletedAt() {
        return null;
    }
    
    public final int getProgressPercentage() {
        return 0;
    }
    
    public final long getStudentId() {
        return 0L;
    }
    
    public final long getCourseId() {
        return 0L;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.time.LocalDateTime getCreatedDate() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.time.LocalDateTime getLastModifiedDate() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long component1() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.time.LocalDateTime component2() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final uz.lms.app.entity.course.EnrollmentStatus component3() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.time.LocalDateTime component4() {
        return null;
    }
    
    public final int component5() {
        return 0;
    }
    
    public final long component6() {
        return 0L;
    }
    
    public final long component7() {
        return 0L;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.time.LocalDateTime component8() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.time.LocalDateTime component9() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final uz.lms.app.dto.course.EnrollmentResponseDto copy(@org.jetbrains.annotations.Nullable()
    java.lang.Long id, @org.jetbrains.annotations.NotNull()
    java.time.LocalDateTime enrolledAt, @org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.course.EnrollmentStatus status, @org.jetbrains.annotations.Nullable()
    java.time.LocalDateTime completedAt, int progressPercentage, long studentId, long courseId, @org.jetbrains.annotations.Nullable()
    java.time.LocalDateTime createdDate, @org.jetbrains.annotations.Nullable()
    java.time.LocalDateTime lastModifiedDate) {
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