package uz.lms.app.service.course;

@org.springframework.stereotype.Service()
@org.springframework.transaction.annotation.Transactional(readOnly = true)
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0017J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0017J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0012H\u0012J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0010\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0012H\u0016J\u001e\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0016\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0010\u0010!\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020\u0014H\u0012J\u0018\u0010#\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010$\u001a\u00020%H\u0012J\u0010\u0010&\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\u0014H\u0012J\u0010\u0010'\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020\u0014H\u0012J\u0010\u0010(\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0012H\u0017J&\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u001f\u001a\u00020\u00122\u0006\u0010*\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u001e\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010*\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0010\u0010,\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0012H\u0017J\u0018\u0010-\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010.\u001a\u00020/H\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00060"}, d2 = {"Luz/lms/app/service/course/CourseService;", "", "courseRepository", "Luz/lms/app/repository/course/CourseRepository;", "enrollmentRepository", "Luz/lms/app/repository/course/EnrollmentRepository;", "userRepository", "Luz/lms/app/repository/user/UserRepository;", "(Luz/lms/app/repository/course/CourseRepository;Luz/lms/app/repository/course/EnrollmentRepository;Luz/lms/app/repository/user/UserRepository;)V", "createCourse", "Luz/lms/app/dto/course/CourseResponseDto;", "createDto", "Luz/lms/app/dto/course/CourseCreateDto;", "tutorUsername", "", "deleteCourse", "", "id", "", "findCourseById", "Luz/lms/app/entity/course/Course;", "getAllCourses", "Lorg/springframework/data/domain/Page;", "Luz/lms/app/dto/course/CourseDto;", "pageable", "Lorg/springframework/data/domain/Pageable;", "getCourseById", "getCourseSummary", "Luz/lms/app/dto/course/CourseSummaryDto;", "courseId", "getCoursesByTutor", "tutorId", "getPublishedCourses", "mapToDto", "course", "mapToEntity", "tutor", "Luz/lms/app/entity/user/User;", "mapToResponseDto", "mapToSummaryDto", "publishCourse", "searchCoursesByTutor", "searchTerm", "searchPublishedCourses", "unpublishCourse", "updateCourse", "updateDto", "Luz/lms/app/dto/course/CourseUpdateDto;", "lms-backend"})
public class CourseService {
    @org.jetbrains.annotations.NotNull()
    private final uz.lms.app.repository.course.CourseRepository courseRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final uz.lms.app.repository.course.EnrollmentRepository enrollmentRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final uz.lms.app.repository.user.UserRepository userRepository = null;
    
    public CourseService(@org.jetbrains.annotations.NotNull()
    uz.lms.app.repository.course.CourseRepository courseRepository, @org.jetbrains.annotations.NotNull()
    uz.lms.app.repository.course.EnrollmentRepository enrollmentRepository, @org.jetbrains.annotations.NotNull()
    uz.lms.app.repository.user.UserRepository userRepository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public uz.lms.app.dto.course.CourseDto getCourseById(long id) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public org.springframework.data.domain.Page<uz.lms.app.dto.course.CourseDto> getAllCourses(@org.jetbrains.annotations.NotNull()
    org.springframework.data.domain.Pageable pageable) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public org.springframework.data.domain.Page<uz.lms.app.dto.course.CourseDto> getPublishedCourses(@org.jetbrains.annotations.NotNull()
    org.springframework.data.domain.Pageable pageable) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public org.springframework.data.domain.Page<uz.lms.app.dto.course.CourseDto> searchPublishedCourses(@org.jetbrains.annotations.NotNull()
    java.lang.String searchTerm, @org.jetbrains.annotations.NotNull()
    org.springframework.data.domain.Pageable pageable) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public org.springframework.data.domain.Page<uz.lms.app.dto.course.CourseDto> getCoursesByTutor(long tutorId, @org.jetbrains.annotations.NotNull()
    org.springframework.data.domain.Pageable pageable) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public org.springframework.data.domain.Page<uz.lms.app.dto.course.CourseDto> searchCoursesByTutor(long tutorId, @org.jetbrains.annotations.NotNull()
    java.lang.String searchTerm, @org.jetbrains.annotations.NotNull()
    org.springframework.data.domain.Pageable pageable) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public uz.lms.app.dto.course.CourseSummaryDto getCourseSummary(long courseId) {
        return null;
    }
    
    @org.springframework.transaction.annotation.Transactional()
    @org.jetbrains.annotations.NotNull()
    public uz.lms.app.dto.course.CourseResponseDto createCourse(@org.jetbrains.annotations.NotNull()
    uz.lms.app.dto.course.CourseCreateDto createDto, @org.jetbrains.annotations.NotNull()
    java.lang.String tutorUsername) {
        return null;
    }
    
    @org.springframework.transaction.annotation.Transactional()
    @org.jetbrains.annotations.NotNull()
    public uz.lms.app.dto.course.CourseResponseDto updateCourse(long id, @org.jetbrains.annotations.NotNull()
    uz.lms.app.dto.course.CourseUpdateDto updateDto) {
        return null;
    }
    
    @org.springframework.transaction.annotation.Transactional()
    public void deleteCourse(long id) {
    }
    
    @org.springframework.transaction.annotation.Transactional()
    @org.jetbrains.annotations.NotNull()
    public uz.lms.app.dto.course.CourseResponseDto publishCourse(long id) {
        return null;
    }
    
    @org.springframework.transaction.annotation.Transactional()
    @org.jetbrains.annotations.NotNull()
    public uz.lms.app.dto.course.CourseResponseDto unpublishCourse(long id) {
        return null;
    }
    
    private uz.lms.app.entity.course.Course findCourseById(long id) {
        return null;
    }
    
    private uz.lms.app.dto.course.CourseDto mapToDto(uz.lms.app.entity.course.Course course) {
        return null;
    }
    
    private uz.lms.app.entity.course.Course mapToEntity(uz.lms.app.dto.course.CourseCreateDto createDto, uz.lms.app.entity.user.User tutor) {
        return null;
    }
    
    private uz.lms.app.dto.course.CourseResponseDto mapToResponseDto(uz.lms.app.entity.course.Course course) {
        return null;
    }
    
    private uz.lms.app.dto.course.CourseSummaryDto mapToSummaryDto(uz.lms.app.entity.course.Course course) {
        return null;
    }
}