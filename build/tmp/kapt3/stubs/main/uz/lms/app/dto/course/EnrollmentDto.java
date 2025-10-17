package uz.lms.app.dto.course;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b%\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Be\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0012J\u0010\u0010%\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001cJ\u000b\u0010&\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\t\u0010(\u001a\u00020\u0005H\u00c6\u0003J\t\u0010)\u001a\u00020\u0007H\u00c6\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\t\u0010+\u001a\u00020\nH\u00c6\u0003J\t\u0010,\u001a\u00020\u0003H\u00c6\u0003J\t\u0010-\u001a\u00020\rH\u00c6\u0003J\t\u0010.\u001a\u00020\u0003H\u00c6\u0003J\t\u0010/\u001a\u00020\rH\u00c6\u0003J\u0084\u0001\u00100\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001\u00a2\u0006\u0002\u00101J\u0013\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u00105\u001a\u00020\nH\u00d6\u0001J\t\u00106\u001a\u00020\rH\u00d6\u0001R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u000e\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000f\u001a\u00020\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u000b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0016R\u0011\u0010\f\u001a\u00020\r\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0018\u00a8\u00067"}, d2 = {"Luz/lms/app/dto/course/EnrollmentDto;", "", "id", "", "enrolledAt", "Ljava/time/LocalDateTime;", "status", "Luz/lms/app/entity/course/EnrollmentStatus;", "completedAt", "progressPercentage", "", "studentId", "studentName", "", "courseId", "courseTitle", "createdDate", "lastModifiedDate", "(Ljava/lang/Long;Ljava/time/LocalDateTime;Luz/lms/app/entity/course/EnrollmentStatus;Ljava/time/LocalDateTime;IJLjava/lang/String;JLjava/lang/String;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;)V", "getCompletedAt", "()Ljava/time/LocalDateTime;", "getCourseId", "()J", "getCourseTitle", "()Ljava/lang/String;", "getCreatedDate", "getEnrolledAt", "getId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getLastModifiedDate", "getProgressPercentage", "()I", "getStatus", "()Luz/lms/app/entity/course/EnrollmentStatus;", "getStudentId", "getStudentName", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Long;Ljava/time/LocalDateTime;Luz/lms/app/entity/course/EnrollmentStatus;Ljava/time/LocalDateTime;IJLjava/lang/String;JLjava/lang/String;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;)Luz/lms/app/dto/course/EnrollmentDto;", "equals", "", "other", "hashCode", "toString", "lms-backend"})
public final class EnrollmentDto {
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
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String studentName = null;
    private final long courseId = 0L;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String courseTitle = null;
    @org.jetbrains.annotations.Nullable()
    private final java.time.LocalDateTime createdDate = null;
    @org.jetbrains.annotations.Nullable()
    private final java.time.LocalDateTime lastModifiedDate = null;
    
    public EnrollmentDto(@org.jetbrains.annotations.Nullable()
    java.lang.Long id, @org.jetbrains.annotations.NotNull()
    java.time.LocalDateTime enrolledAt, @org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.course.EnrollmentStatus status, @org.jetbrains.annotations.Nullable()
    java.time.LocalDateTime completedAt, int progressPercentage, long studentId, @org.jetbrains.annotations.NotNull()
    java.lang.String studentName, long courseId, @org.jetbrains.annotations.NotNull()
    java.lang.String courseTitle, @org.jetbrains.annotations.Nullable()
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
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getStudentName() {
        return null;
    }
    
    public final long getCourseId() {
        return 0L;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getCourseTitle() {
        return null;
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
    
    @org.jetbrains.annotations.Nullable()
    public final java.time.LocalDateTime component10() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.time.LocalDateTime component11() {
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
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component7() {
        return null;
    }
    
    public final long component8() {
        return 0L;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component9() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final uz.lms.app.dto.course.EnrollmentDto copy(@org.jetbrains.annotations.Nullable()
    java.lang.Long id, @org.jetbrains.annotations.NotNull()
    java.time.LocalDateTime enrolledAt, @org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.course.EnrollmentStatus status, @org.jetbrains.annotations.Nullable()
    java.time.LocalDateTime completedAt, int progressPercentage, long studentId, @org.jetbrains.annotations.NotNull()
    java.lang.String studentName, long courseId, @org.jetbrains.annotations.NotNull()
    java.lang.String courseTitle, @org.jetbrains.annotations.Nullable()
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