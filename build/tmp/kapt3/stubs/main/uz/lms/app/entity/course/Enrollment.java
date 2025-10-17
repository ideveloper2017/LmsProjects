package uz.lms.app.entity.course;

@jakarta.persistence.Entity()
@jakarta.persistence.Table(name = "enrollments")
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0097\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\tH\u00c6\u0003J1\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tH\u00c6\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u00d6\u0003J\t\u0010\u001c\u001a\u00020\u001dH\u00d6\u0001J\t\u0010\u001e\u001a\u00020\u001fH\u00d6\u0001R\u0016\u0010\b\u001a\u00020\t8\u0016X\u0097\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0002\u001a\u00020\u00038\u0016X\u0097\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0004\u001a\u00020\u00058\u0016X\u0097\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0006\u001a\u00020\u00078\u0016X\u0097\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012\u00a8\u0006 "}, d2 = {"Luz/lms/app/entity/course/Enrollment;", "Luz/lms/app/entity/BaseEntity;", "enrolledAt", "Ljava/time/LocalDateTime;", "status", "Luz/lms/app/entity/course/EnrollmentStatus;", "student", "Luz/lms/app/entity/user/User;", "course", "Luz/lms/app/entity/course/Course;", "(Ljava/time/LocalDateTime;Luz/lms/app/entity/course/EnrollmentStatus;Luz/lms/app/entity/user/User;Luz/lms/app/entity/course/Course;)V", "getCourse", "()Luz/lms/app/entity/course/Course;", "getEnrolledAt", "()Ljava/time/LocalDateTime;", "getStatus", "()Luz/lms/app/entity/course/EnrollmentStatus;", "getStudent", "()Luz/lms/app/entity/user/User;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "lms-backend"})
public class Enrollment extends uz.lms.app.entity.BaseEntity {
    @jakarta.persistence.Column(nullable = false)
    @org.jetbrains.annotations.NotNull()
    private final java.time.LocalDateTime enrolledAt = null;
    @jakarta.persistence.Enumerated(value = jakarta.persistence.EnumType.STRING)
    @jakarta.persistence.Column(nullable = false)
    @org.jetbrains.annotations.NotNull()
    private final uz.lms.app.entity.course.EnrollmentStatus status = null;
    @jakarta.persistence.ManyToOne(fetch = jakarta.persistence.FetchType.LAZY)
    @jakarta.persistence.JoinColumn(name = "student_id", nullable = false)
    @org.jetbrains.annotations.NotNull()
    private final uz.lms.app.entity.user.User student = null;
    @jakarta.persistence.ManyToOne(fetch = jakarta.persistence.FetchType.LAZY)
    @jakarta.persistence.JoinColumn(name = "course_id", nullable = false)
    @org.jetbrains.annotations.NotNull()
    private final uz.lms.app.entity.course.Course course = null;
    
    public Enrollment(@org.jetbrains.annotations.NotNull()
    java.time.LocalDateTime enrolledAt, @org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.course.EnrollmentStatus status, @org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.user.User student, @org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.course.Course course) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public java.time.LocalDateTime getEnrolledAt() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public uz.lms.app.entity.course.EnrollmentStatus getStatus() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public uz.lms.app.entity.user.User getStudent() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public uz.lms.app.entity.course.Course getCourse() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.time.LocalDateTime component1() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final uz.lms.app.entity.course.EnrollmentStatus component2() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final uz.lms.app.entity.user.User component3() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final uz.lms.app.entity.course.Course component4() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final uz.lms.app.entity.course.Enrollment copy(@org.jetbrains.annotations.NotNull()
    java.time.LocalDateTime enrolledAt, @org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.course.EnrollmentStatus status, @org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.user.User student, @org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.course.Course course) {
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