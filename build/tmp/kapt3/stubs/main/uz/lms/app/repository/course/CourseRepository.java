package uz.lms.app.repository.course;

@org.springframework.stereotype.Repository()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\bg\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J\u0012\u0010\u0004\u001a\u00020\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0002H'J\u0012\u0010\u0006\u001a\u00020\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0002H'J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\b2\u0006\u0010\t\u001a\u00020\nH'J\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH&J\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0011H&J\u001e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u000eH&J \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\b2\b\b\u0001\u0010\u0010\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\nH'J*\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\b2\b\b\u0001\u0010\u0010\u001a\u00020\u00112\b\b\u0001\u0010\u0015\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\nH'J \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\b2\b\b\u0001\u0010\u0015\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\nH'\u00a8\u0006\u0018"}, d2 = {"Luz/lms/app/repository/course/CourseRepository;", "Lorg/springframework/data/jpa/repository/JpaRepository;", "Luz/lms/app/entity/course/Course;", "", "countActiveEnrollments", "course", "countCompletedEnrollments", "findAllPublished", "Lorg/springframework/data/domain/Page;", "pageable", "Lorg/springframework/data/domain/Pageable;", "findByIsPublished", "", "isPublished", "", "findByTutor", "tutor", "Luz/lms/app/entity/user/User;", "findByTutorAndIsPublished", "findByTutorPaginated", "searchCoursesByTutor", "searchTerm", "", "searchPublishedCourses", "lms-backend"})
public abstract interface CourseRepository extends org.springframework.data.jpa.repository.JpaRepository<uz.lms.app.entity.course.Course, java.lang.Long> {
    
    @org.jetbrains.annotations.NotNull()
    public abstract java.util.List<uz.lms.app.entity.course.Course> findByTutor(@org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.user.User tutor);
    
    @org.springframework.data.jpa.repository.Query(value = "SELECT c FROM Course c WHERE c.tutor = :tutor")
    @org.jetbrains.annotations.NotNull()
    public abstract org.springframework.data.domain.Page<uz.lms.app.entity.course.Course> findByTutorPaginated(@org.springframework.data.repository.query.Param(value = "tutor")
    @org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.user.User tutor, @org.jetbrains.annotations.NotNull()
    org.springframework.data.domain.Pageable pageable);
    
    @org.jetbrains.annotations.NotNull()
    public abstract java.util.List<uz.lms.app.entity.course.Course> findByTutorAndIsPublished(@org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.user.User tutor, boolean isPublished);
    
    @org.jetbrains.annotations.NotNull()
    public abstract java.util.List<uz.lms.app.entity.course.Course> findByIsPublished(boolean isPublished);
    
    @org.springframework.data.jpa.repository.Query(value = "SELECT c FROM Course c WHERE c.isPublished = true")
    @org.jetbrains.annotations.NotNull()
    public abstract org.springframework.data.domain.Page<uz.lms.app.entity.course.Course> findAllPublished(@org.jetbrains.annotations.NotNull()
    org.springframework.data.domain.Pageable pageable);
    
    @org.springframework.data.jpa.repository.Query(value = "SELECT c FROM Course c WHERE c.isPublished = true AND (LOWER(c.title) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR LOWER(c.description) LIKE LOWER(CONCAT('%', :searchTerm, '%')))")
    @org.jetbrains.annotations.NotNull()
    public abstract org.springframework.data.domain.Page<uz.lms.app.entity.course.Course> searchPublishedCourses(@org.springframework.data.repository.query.Param(value = "searchTerm")
    @org.jetbrains.annotations.NotNull()
    java.lang.String searchTerm, @org.jetbrains.annotations.NotNull()
    org.springframework.data.domain.Pageable pageable);
    
    @org.springframework.data.jpa.repository.Query(value = "SELECT c FROM Course c WHERE c.tutor = :tutor AND (LOWER(c.title) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR LOWER(c.description) LIKE LOWER(CONCAT('%', :searchTerm, '%')))")
    @org.jetbrains.annotations.NotNull()
    public abstract org.springframework.data.domain.Page<uz.lms.app.entity.course.Course> searchCoursesByTutor(@org.springframework.data.repository.query.Param(value = "tutor")
    @org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.user.User tutor, @org.springframework.data.repository.query.Param(value = "searchTerm")
    @org.jetbrains.annotations.NotNull()
    java.lang.String searchTerm, @org.jetbrains.annotations.NotNull()
    org.springframework.data.domain.Pageable pageable);
    
    @org.springframework.data.jpa.repository.Query(value = "SELECT COUNT(e) FROM Enrollment e WHERE e.course = :course AND e.status = 'COMPLETED'")
    public abstract long countCompletedEnrollments(@org.springframework.data.repository.query.Param(value = "course")
    @org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.course.Course course);
    
    @org.springframework.data.jpa.repository.Query(value = "SELECT COUNT(e) FROM Enrollment e WHERE e.course = :course AND e.status IN ('ENROLLED', 'IN_PROGRESS')")
    public abstract long countActiveEnrollments(@org.springframework.data.repository.query.Param(value = "course")
    @org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.course.Course course);
}