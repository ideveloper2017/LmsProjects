package uz.lms.app.repository.assignment;

@org.springframework.stereotype.Repository()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\bg\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J2\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u00052\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u00052\b\b\u0001\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\tH'J\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00052\u0006\u0010\f\u001a\u00020\u0007H&J\u001e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\u00052\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000fH&J\u0018\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u00052\b\b\u0001\u0010\f\u001a\u00020\u0007H'J\u001e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u00052\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0005H'J\"\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u00052\b\b\u0001\u0010\f\u001a\u00020\u00072\b\b\u0001\u0010\u0013\u001a\u00020\tH'\u00a8\u0006\u0014"}, d2 = {"Luz/lms/app/repository/assignment/AssignmentRepository;", "Lorg/springframework/data/jpa/repository/JpaRepository;", "Luz/lms/app/entity/assignment/Assignment;", "", "findAssignmentsInDateRange", "", "courses", "Luz/lms/app/entity/course/Course;", "startDate", "Ljava/time/LocalDateTime;", "endDate", "findByCourse", "course", "findByCourseAndType", "type", "Luz/lms/app/entity/assignment/AssignmentType;", "findByCourseOrderByDueDate", "findByCourses", "findOverdueAssignments", "now", "lms-backend"})
public abstract interface AssignmentRepository extends org.springframework.data.jpa.repository.JpaRepository<uz.lms.app.entity.assignment.Assignment, java.lang.Long> {
    
    @org.jetbrains.annotations.NotNull()
    public abstract java.util.List<uz.lms.app.entity.assignment.Assignment> findByCourse(@org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.course.Course course);
    
    @org.jetbrains.annotations.NotNull()
    public abstract java.util.List<uz.lms.app.entity.assignment.Assignment> findByCourseAndType(@org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.course.Course course, @org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.assignment.AssignmentType type);
    
    @org.springframework.data.jpa.repository.Query(value = "SELECT a FROM Assignment a WHERE a.course = :course ORDER BY a.dueDate ASC")
    @org.jetbrains.annotations.NotNull()
    public abstract java.util.List<uz.lms.app.entity.assignment.Assignment> findByCourseOrderByDueDate(@org.springframework.data.repository.query.Param(value = "course")
    @org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.course.Course course);
    
    @org.springframework.data.jpa.repository.Query(value = "SELECT a FROM Assignment a WHERE a.dueDate < :now AND a.course = :course")
    @org.jetbrains.annotations.NotNull()
    public abstract java.util.List<uz.lms.app.entity.assignment.Assignment> findOverdueAssignments(@org.springframework.data.repository.query.Param(value = "course")
    @org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.course.Course course, @org.springframework.data.repository.query.Param(value = "now")
    @org.jetbrains.annotations.NotNull()
    java.time.LocalDateTime now);
    
    @org.springframework.data.jpa.repository.Query(value = "SELECT a FROM Assignment a WHERE a.course IN :courses")
    @org.jetbrains.annotations.NotNull()
    public abstract java.util.List<uz.lms.app.entity.assignment.Assignment> findByCourses(@org.springframework.data.repository.query.Param(value = "courses")
    @org.jetbrains.annotations.NotNull()
    java.util.List<? extends uz.lms.app.entity.course.Course> courses);
    
    @org.springframework.data.jpa.repository.Query(value = "SELECT a FROM Assignment a WHERE a.course IN :courses AND a.dueDate BETWEEN :startDate AND :endDate")
    @org.jetbrains.annotations.NotNull()
    public abstract java.util.List<uz.lms.app.entity.assignment.Assignment> findAssignmentsInDateRange(@org.springframework.data.repository.query.Param(value = "courses")
    @org.jetbrains.annotations.NotNull()
    java.util.List<? extends uz.lms.app.entity.course.Course> courses, @org.springframework.data.repository.query.Param(value = "startDate")
    @org.jetbrains.annotations.NotNull()
    java.time.LocalDateTime startDate, @org.springframework.data.repository.query.Param(value = "endDate")
    @org.jetbrains.annotations.NotNull()
    java.time.LocalDateTime endDate);
}