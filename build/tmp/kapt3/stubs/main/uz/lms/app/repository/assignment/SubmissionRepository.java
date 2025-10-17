package uz.lms.app.repository.assignment;

@org.springframework.stereotype.Repository()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J\u0012\u0010\u0004\u001a\u00020\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H'J\u001c\u0010\u0007\u001a\u00020\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\b\u001a\u00020\tH'J\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0006H&J\u001e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH&J\u001e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0010H&J\u0018\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\b\b\u0001\u0010\u0005\u001a\u00020\u0006H'J\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\u0006\u0010\b\u001a\u00020\tH&J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0010H&J\"\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\b\b\u0001\u0010\u000f\u001a\u00020\u00102\b\b\u0001\u0010\u0015\u001a\u00020\u0016H'\u00a8\u0006\u0017"}, d2 = {"Luz/lms/app/repository/assignment/SubmissionRepository;", "Lorg/springframework/data/jpa/repository/JpaRepository;", "Luz/lms/app/entity/assignment/Submission;", "", "countByAssignment", "assignment", "Luz/lms/app/entity/assignment/Assignment;", "countByAssignmentAndStatus", "status", "Luz/lms/app/entity/assignment/SubmissionStatus;", "findByAssignment", "", "findByAssignmentAndStatus", "findByAssignmentAndStudent", "Ljava/util/Optional;", "student", "Luz/lms/app/entity/user/User;", "findByAssignmentOrderBySubmittedAtDesc", "findByStatus", "findByStudent", "findByStudentAndCourse", "course", "Luz/lms/app/entity/course/Course;", "lms-backend"})
public abstract interface SubmissionRepository extends org.springframework.data.jpa.repository.JpaRepository<uz.lms.app.entity.assignment.Submission, java.lang.Long> {
    
    @org.jetbrains.annotations.NotNull()
    public abstract java.util.List<uz.lms.app.entity.assignment.Submission> findByAssignment(@org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.assignment.Assignment assignment);
    
    @org.jetbrains.annotations.NotNull()
    public abstract java.util.List<uz.lms.app.entity.assignment.Submission> findByStudent(@org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.user.User student);
    
    @org.jetbrains.annotations.NotNull()
    public abstract java.util.Optional<uz.lms.app.entity.assignment.Submission> findByAssignmentAndStudent(@org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.assignment.Assignment assignment, @org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.user.User student);
    
    @org.jetbrains.annotations.NotNull()
    public abstract java.util.List<uz.lms.app.entity.assignment.Submission> findByStatus(@org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.assignment.SubmissionStatus status);
    
    @org.jetbrains.annotations.NotNull()
    public abstract java.util.List<uz.lms.app.entity.assignment.Submission> findByAssignmentAndStatus(@org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.assignment.Assignment assignment, @org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.assignment.SubmissionStatus status);
    
    @org.springframework.data.jpa.repository.Query(value = "SELECT s FROM Submission s WHERE s.assignment = :assignment ORDER BY s.submittedAt DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract java.util.List<uz.lms.app.entity.assignment.Submission> findByAssignmentOrderBySubmittedAtDesc(@org.springframework.data.repository.query.Param(value = "assignment")
    @org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.assignment.Assignment assignment);
    
    @org.springframework.data.jpa.repository.Query(value = "SELECT s FROM Submission s WHERE s.student = :student AND s.assignment.course = :course")
    @org.jetbrains.annotations.NotNull()
    public abstract java.util.List<uz.lms.app.entity.assignment.Submission> findByStudentAndCourse(@org.springframework.data.repository.query.Param(value = "student")
    @org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.user.User student, @org.springframework.data.repository.query.Param(value = "course")
    @org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.course.Course course);
    
    @org.springframework.data.jpa.repository.Query(value = "SELECT COUNT(s) FROM Submission s WHERE s.assignment = :assignment")
    public abstract long countByAssignment(@org.springframework.data.repository.query.Param(value = "assignment")
    @org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.assignment.Assignment assignment);
    
    @org.springframework.data.jpa.repository.Query(value = "SELECT COUNT(s) FROM Submission s WHERE s.assignment = :assignment AND s.status = :status")
    public abstract long countByAssignmentAndStatus(@org.springframework.data.repository.query.Param(value = "assignment")
    @org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.assignment.Assignment assignment, @org.springframework.data.repository.query.Param(value = "status")
    @org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.assignment.SubmissionStatus status);
}