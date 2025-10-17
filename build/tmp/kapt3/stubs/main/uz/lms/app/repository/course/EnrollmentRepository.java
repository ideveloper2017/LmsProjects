package uz.lms.app.repository.course;

@org.springframework.stereotype.Repository()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\bg\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J\u001c\u0010\u0004\u001a\u00020\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\bH'J\u0012\u0010\t\u001a\u00020\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H'J\"\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\b\b\u0001\u0010\f\u001a\u00020\r2\b\b\u0001\u0010\u0005\u001a\u00020\u0006H'J\u0018\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f2\b\b\u0001\u0010\f\u001a\u00020\rH'J\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0006H&J\u001e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&J\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f2\u0006\u0010\f\u001a\u00020\rH&J\u001e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0006H&\u00a8\u0006\u0014"}, d2 = {"Luz/lms/app/repository/course/EnrollmentRepository;", "Lorg/springframework/data/jpa/repository/JpaRepository;", "Luz/lms/app/entity/course/Enrollment;", "", "countEnrollmentsByStatus", "course", "Luz/lms/app/entity/course/Course;", "status", "Luz/lms/app/entity/course/EnrollmentStatus;", "countTotalEnrollments", "findActiveEnrollment", "Ljava/util/Optional;", "student", "Luz/lms/app/entity/user/User;", "findActiveEnrollmentsByStudent", "", "findByCourse", "findByCourseAndStatus", "findByStudent", "findByStudentAndCourse", "lms-backend"})
public abstract interface EnrollmentRepository extends org.springframework.data.jpa.repository.JpaRepository<uz.lms.app.entity.course.Enrollment, java.lang.Long> {
    
    @org.jetbrains.annotations.NotNull()
    public abstract java.util.Optional<uz.lms.app.entity.course.Enrollment> findByStudentAndCourse(@org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.user.User student, @org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.course.Course course);
    
    @org.jetbrains.annotations.NotNull()
    public abstract java.util.List<uz.lms.app.entity.course.Enrollment> findByStudent(@org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.user.User student);
    
    @org.jetbrains.annotations.NotNull()
    public abstract java.util.List<uz.lms.app.entity.course.Enrollment> findByCourse(@org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.course.Course course);
    
    @org.jetbrains.annotations.NotNull()
    public abstract java.util.List<uz.lms.app.entity.course.Enrollment> findByCourseAndStatus(@org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.course.Course course, @org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.course.EnrollmentStatus status);
    
    @org.springframework.data.jpa.repository.Query(value = "SELECT e FROM Enrollment e WHERE e.student = :student AND e.status IN ('ENROLLED', 'IN_PROGRESS')")
    @org.jetbrains.annotations.NotNull()
    public abstract java.util.List<uz.lms.app.entity.course.Enrollment> findActiveEnrollmentsByStudent(@org.springframework.data.repository.query.Param(value = "student")
    @org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.user.User student);
    
    @org.springframework.data.jpa.repository.Query(value = "SELECT e FROM Enrollment e WHERE e.course = :course AND e.student = :student AND e.status IN ('ENROLLED', 'IN_PROGRESS')")
    @org.jetbrains.annotations.NotNull()
    public abstract java.util.Optional<uz.lms.app.entity.course.Enrollment> findActiveEnrollment(@org.springframework.data.repository.query.Param(value = "student")
    @org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.user.User student, @org.springframework.data.repository.query.Param(value = "course")
    @org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.course.Course course);
    
    @org.springframework.data.jpa.repository.Query(value = "SELECT COUNT(e) FROM Enrollment e WHERE e.course = :course")
    public abstract long countTotalEnrollments(@org.springframework.data.repository.query.Param(value = "course")
    @org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.course.Course course);
    
    @org.springframework.data.jpa.repository.Query(value = "SELECT COUNT(e) FROM Enrollment e WHERE e.course = :course AND e.status = :status")
    public abstract long countEnrollmentsByStatus(@org.springframework.data.repository.query.Param(value = "course")
    @org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.course.Course course, @org.springframework.data.repository.query.Param(value = "status")
    @org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.course.EnrollmentStatus status);
}