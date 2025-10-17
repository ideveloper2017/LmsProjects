package uz.lms.app.dto.assignment;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b-\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B}\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0005\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0002\u0010\u0014J\u0010\u0010*\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\"J\t\u0010+\u001a\u00020\u0003H\u00c6\u0003J\t\u0010,\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\bH\u00c6\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\bH\u00c6\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\bH\u00c6\u0003J\t\u00102\u001a\u00020\nH\u00c6\u0003J\u0010\u00103\u001a\u0004\u0018\u00010\fH\u00c6\u0003\u00a2\u0006\u0002\u0010\u001fJ\u000b\u00104\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\t\u00105\u001a\u00020\u0003H\u00c6\u0003J\t\u00106\u001a\u00020\u0005H\u00c6\u0003J\u00a0\u0001\u00107\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\bH\u00c6\u0001\u00a2\u0006\u0002\u00108J\u0013\u00109\u001a\u00020:2\b\u0010;\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010<\u001a\u00020\fH\u00d6\u0001J\t\u0010=\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u000e\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000f\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\f\u00a2\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001fR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010#\u001a\u0004\b!\u0010\"R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001bR\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u0010\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0016R\u0011\u0010\u0011\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0018R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001b\u00a8\u0006>"}, d2 = {"Luz/lms/app/dto/assignment/SubmissionDto;", "", "id", "", "content", "", "fileUrl", "submittedAt", "Ljava/time/LocalDateTime;", "status", "Luz/lms/app/entity/assignment/SubmissionStatus;", "grade", "", "feedback", "assignmentId", "assignmentTitle", "studentId", "studentName", "createdDate", "lastModifiedDate", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDateTime;Luz/lms/app/entity/assignment/SubmissionStatus;Ljava/lang/Integer;Ljava/lang/String;JLjava/lang/String;JLjava/lang/String;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;)V", "getAssignmentId", "()J", "getAssignmentTitle", "()Ljava/lang/String;", "getContent", "getCreatedDate", "()Ljava/time/LocalDateTime;", "getFeedback", "getFileUrl", "getGrade", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getLastModifiedDate", "getStatus", "()Luz/lms/app/entity/assignment/SubmissionStatus;", "getStudentId", "getStudentName", "getSubmittedAt", "component1", "component10", "component11", "component12", "component13", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDateTime;Luz/lms/app/entity/assignment/SubmissionStatus;Ljava/lang/Integer;Ljava/lang/String;JLjava/lang/String;JLjava/lang/String;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;)Luz/lms/app/dto/assignment/SubmissionDto;", "equals", "", "other", "hashCode", "toString", "lms-backend"})
public final class SubmissionDto {
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Long id = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String content = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String fileUrl = null;
    @org.jetbrains.annotations.Nullable()
    private final java.time.LocalDateTime submittedAt = null;
    @org.jetbrains.annotations.NotNull()
    private final uz.lms.app.entity.assignment.SubmissionStatus status = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Integer grade = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String feedback = null;
    private final long assignmentId = 0L;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String assignmentTitle = null;
    private final long studentId = 0L;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String studentName = null;
    @org.jetbrains.annotations.Nullable()
    private final java.time.LocalDateTime createdDate = null;
    @org.jetbrains.annotations.Nullable()
    private final java.time.LocalDateTime lastModifiedDate = null;
    
    public SubmissionDto(@org.jetbrains.annotations.Nullable()
    java.lang.Long id, @org.jetbrains.annotations.Nullable()
    java.lang.String content, @org.jetbrains.annotations.Nullable()
    java.lang.String fileUrl, @org.jetbrains.annotations.Nullable()
    java.time.LocalDateTime submittedAt, @org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.assignment.SubmissionStatus status, @org.jetbrains.annotations.Nullable()
    java.lang.Integer grade, @org.jetbrains.annotations.Nullable()
    java.lang.String feedback, long assignmentId, @org.jetbrains.annotations.NotNull()
    java.lang.String assignmentTitle, long studentId, @org.jetbrains.annotations.NotNull()
    java.lang.String studentName, @org.jetbrains.annotations.Nullable()
    java.time.LocalDateTime createdDate, @org.jetbrains.annotations.Nullable()
    java.time.LocalDateTime lastModifiedDate) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long getId() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getContent() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getFileUrl() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.time.LocalDateTime getSubmittedAt() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final uz.lms.app.entity.assignment.SubmissionStatus getStatus() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer getGrade() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getFeedback() {
        return null;
    }
    
    public final long getAssignmentId() {
        return 0L;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getAssignmentTitle() {
        return null;
    }
    
    public final long getStudentId() {
        return 0L;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getStudentName() {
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
    
    public final long component10() {
        return 0L;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component11() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.time.LocalDateTime component12() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.time.LocalDateTime component13() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component2() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component3() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.time.LocalDateTime component4() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final uz.lms.app.entity.assignment.SubmissionStatus component5() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer component6() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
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
    public final uz.lms.app.dto.assignment.SubmissionDto copy(@org.jetbrains.annotations.Nullable()
    java.lang.Long id, @org.jetbrains.annotations.Nullable()
    java.lang.String content, @org.jetbrains.annotations.Nullable()
    java.lang.String fileUrl, @org.jetbrains.annotations.Nullable()
    java.time.LocalDateTime submittedAt, @org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.assignment.SubmissionStatus status, @org.jetbrains.annotations.Nullable()
    java.lang.Integer grade, @org.jetbrains.annotations.Nullable()
    java.lang.String feedback, long assignmentId, @org.jetbrains.annotations.NotNull()
    java.lang.String assignmentTitle, long studentId, @org.jetbrains.annotations.NotNull()
    java.lang.String studentName, @org.jetbrains.annotations.Nullable()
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