package uz.lms.app.entity.assignment;

@jakarta.persistence.Entity()
@jakarta.persistence.Table(name = "submissions")
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u00a2\u0006\u0002\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\t\u0010\u001d\u001a\u00020\nH\u00c6\u0003J\t\u0010\u001e\u001a\u00020\fH\u00c6\u0003JK\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fH\u00c6\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#H\u00d6\u0003J\t\u0010$\u001a\u00020%H\u00d6\u0001J\t\u0010&\u001a\u00020\u0005H\u00d6\u0001R\u0016\u0010\u000b\u001a\u00020\f8\u0016X\u0097\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0016X\u0097\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00058\u0016X\u0097\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0016\u0010\u0002\u001a\u00020\u00038\u0016X\u0097\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\t\u001a\u00020\n8\u0016X\u0097\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0016X\u0097\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018\u00a8\u0006'"}, d2 = {"Luz/lms/app/entity/assignment/Submission;", "Luz/lms/app/entity/BaseEntity;", "status", "Luz/lms/app/entity/assignment/SubmissionStatus;", "feedback", "", "submittedAt", "Ljava/time/LocalDateTime;", "fileUrl", "student", "Luz/lms/app/entity/user/User;", "assignment", "Luz/lms/app/entity/assignment/Assignment;", "(Luz/lms/app/entity/assignment/SubmissionStatus;Ljava/lang/String;Ljava/time/LocalDateTime;Ljava/lang/String;Luz/lms/app/entity/user/User;Luz/lms/app/entity/assignment/Assignment;)V", "getAssignment", "()Luz/lms/app/entity/assignment/Assignment;", "getFeedback", "()Ljava/lang/String;", "getFileUrl", "getStatus", "()Luz/lms/app/entity/assignment/SubmissionStatus;", "getStudent", "()Luz/lms/app/entity/user/User;", "getSubmittedAt", "()Ljava/time/LocalDateTime;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "lms-backend"})
public class Submission extends uz.lms.app.entity.BaseEntity {
    @jakarta.persistence.Enumerated(value = jakarta.persistence.EnumType.STRING)
    @jakarta.persistence.Column(nullable = false)
    @org.jetbrains.annotations.NotNull()
    private final uz.lms.app.entity.assignment.SubmissionStatus status = null;
    @jakarta.persistence.Column(length = 1000)
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String feedback = null;
    @jakarta.persistence.Column()
    @org.jetbrains.annotations.Nullable()
    private final java.time.LocalDateTime submittedAt = null;
    @jakarta.persistence.Column()
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String fileUrl = null;
    @jakarta.persistence.ManyToOne(fetch = jakarta.persistence.FetchType.LAZY)
    @jakarta.persistence.JoinColumn(name = "student_id", nullable = false)
    @org.jetbrains.annotations.NotNull()
    private final uz.lms.app.entity.user.User student = null;
    @jakarta.persistence.ManyToOne(fetch = jakarta.persistence.FetchType.LAZY)
    @jakarta.persistence.JoinColumn(name = "assignment_id", nullable = false)
    @org.jetbrains.annotations.NotNull()
    private final uz.lms.app.entity.assignment.Assignment assignment = null;
    
    public Submission(@org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.assignment.SubmissionStatus status, @org.jetbrains.annotations.Nullable()
    java.lang.String feedback, @org.jetbrains.annotations.Nullable()
    java.time.LocalDateTime submittedAt, @org.jetbrains.annotations.Nullable()
    java.lang.String fileUrl, @org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.user.User student, @org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.assignment.Assignment assignment) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public uz.lms.app.entity.assignment.SubmissionStatus getStatus() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public java.lang.String getFeedback() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public java.time.LocalDateTime getSubmittedAt() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public java.lang.String getFileUrl() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public uz.lms.app.entity.user.User getStudent() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public uz.lms.app.entity.assignment.Assignment getAssignment() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final uz.lms.app.entity.assignment.SubmissionStatus component1() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component2() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.time.LocalDateTime component3() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component4() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final uz.lms.app.entity.user.User component5() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final uz.lms.app.entity.assignment.Assignment component6() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final uz.lms.app.entity.assignment.Submission copy(@org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.assignment.SubmissionStatus status, @org.jetbrains.annotations.Nullable()
    java.lang.String feedback, @org.jetbrains.annotations.Nullable()
    java.time.LocalDateTime submittedAt, @org.jetbrains.annotations.Nullable()
    java.lang.String fileUrl, @org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.user.User student, @org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.assignment.Assignment assignment) {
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