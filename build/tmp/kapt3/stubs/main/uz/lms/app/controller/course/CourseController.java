package uz.lms.app.controller.course;

@org.springframework.web.bind.annotation.RestController()
@org.springframework.web.bind.annotation.RequestMapping(value = {"/api/courses"})
@io.swagger.v3.oas.annotations.tags.Tag(name = "Course Management", description = "Course management APIs")
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0017J\u0018\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u00062\b\b\u0001\u0010\u000e\u001a\u00020\u000fH\u0017J(\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u00062\b\b\u0001\u0010\u0013\u001a\u00020\u00142\b\b\u0001\u0010\u0015\u001a\u00020\u0014H\u0017J\u0018\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00062\b\b\u0001\u0010\u000e\u001a\u00020\u000fH\u0017J\u0018\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u00062\b\b\u0001\u0010\u000e\u001a\u00020\u000fH\u0017J2\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u00062\b\b\u0001\u0010\u001a\u001a\u00020\u000f2\b\b\u0001\u0010\u0013\u001a\u00020\u00142\b\b\u0001\u0010\u0015\u001a\u00020\u0014H\u0017J(\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u00062\b\b\u0001\u0010\u0013\u001a\u00020\u00142\b\b\u0001\u0010\u0015\u001a\u00020\u0014H\u0017J\u0018\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u000e\u001a\u00020\u000fH\u0017J2\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u00062\b\b\u0001\u0010\u001e\u001a\u00020\u001f2\b\b\u0001\u0010\u0013\u001a\u00020\u00142\b\b\u0001\u0010\u0015\u001a\u00020\u0014H\u0017J\u0018\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u000e\u001a\u00020\u000fH\u0017J\"\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u000e\u001a\u00020\u000f2\b\b\u0001\u0010\"\u001a\u00020#H\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006$"}, d2 = {"Luz/lms/app/controller/course/CourseController;", "", "courseService", "Luz/lms/app/service/course/CourseService;", "(Luz/lms/app/service/course/CourseService;)V", "createCourse", "Lorg/springframework/http/ResponseEntity;", "Luz/lms/app/dto/course/CourseResponseDto;", "createDto", "Luz/lms/app/dto/course/CourseCreateDto;", "authentication", "Lorg/springframework/security/core/Authentication;", "deleteCourse", "", "id", "", "getAllCourses", "Lorg/springframework/data/domain/Page;", "Luz/lms/app/dto/course/CourseDto;", "page", "", "size", "getCourseById", "getCourseSummary", "Luz/lms/app/dto/course/CourseSummaryDto;", "getCoursesByTutor", "tutorId", "getPublishedCourses", "publishCourse", "searchPublishedCourses", "searchTerm", "", "unpublishCourse", "updateCourse", "updateDto", "Luz/lms/app/dto/course/CourseUpdateDto;", "lms-backend"})
public class CourseController {
    @org.jetbrains.annotations.NotNull()
    private final uz.lms.app.service.course.CourseService courseService = null;
    
    public CourseController(@org.jetbrains.annotations.NotNull()
    uz.lms.app.service.course.CourseService courseService) {
        super();
    }
    
    @org.springframework.web.bind.annotation.GetMapping(value = {"/{id}"})
    @io.swagger.v3.oas.annotations.Operation(summary = "Get course by ID", description = "Get course information by ID")
    @org.jetbrains.annotations.NotNull()
    public org.springframework.http.ResponseEntity<uz.lms.app.dto.course.CourseDto> getCourseById(@io.swagger.v3.oas.annotations.Parameter(description = "Course ID")
    @org.springframework.web.bind.annotation.PathVariable()
    long id) {
        return null;
    }
    
    @org.springframework.web.bind.annotation.GetMapping()
    @io.swagger.v3.oas.annotations.Operation(summary = "Get all courses", description = "Get paginated list of all courses")
    @org.springframework.security.access.prepost.PreAuthorize(value = "hasRole('ADMIN') or hasRole('MANAGER')")
    @org.jetbrains.annotations.NotNull()
    public org.springframework.http.ResponseEntity<org.springframework.data.domain.Page<uz.lms.app.dto.course.CourseDto>> getAllCourses(@org.springframework.web.bind.annotation.RequestParam(defaultValue = "0")
    int page, @org.springframework.web.bind.annotation.RequestParam(defaultValue = "10")
    int size) {
        return null;
    }
    
    @org.springframework.web.bind.annotation.GetMapping(value = {"/published"})
    @io.swagger.v3.oas.annotations.Operation(summary = "Get published courses", description = "Get paginated list of published courses")
    @org.jetbrains.annotations.NotNull()
    public org.springframework.http.ResponseEntity<org.springframework.data.domain.Page<uz.lms.app.dto.course.CourseDto>> getPublishedCourses(@org.springframework.web.bind.annotation.RequestParam(defaultValue = "0")
    int page, @org.springframework.web.bind.annotation.RequestParam(defaultValue = "10")
    int size) {
        return null;
    }
    
    @org.springframework.web.bind.annotation.GetMapping(value = {"/published/search"})
    @io.swagger.v3.oas.annotations.Operation(summary = "Search published courses", description = "Search published courses by title or description")
    @org.jetbrains.annotations.NotNull()
    public org.springframework.http.ResponseEntity<org.springframework.data.domain.Page<uz.lms.app.dto.course.CourseDto>> searchPublishedCourses(@org.springframework.web.bind.annotation.RequestParam()
    @org.jetbrains.annotations.NotNull()
    java.lang.String searchTerm, @org.springframework.web.bind.annotation.RequestParam(defaultValue = "0")
    int page, @org.springframework.web.bind.annotation.RequestParam(defaultValue = "10")
    int size) {
        return null;
    }
    
    @org.springframework.web.bind.annotation.GetMapping(value = {"/tutor/{tutorId}"})
    @io.swagger.v3.oas.annotations.Operation(summary = "Get courses by tutor", description = "Get courses taught by specific tutor")
    @org.springframework.security.access.prepost.PreAuthorize(value = "hasRole('ADMIN') or hasRole('MANAGER') or @courseService.getCourseById(#id).tutorId == authentication.principal.id")
    @org.jetbrains.annotations.NotNull()
    public org.springframework.http.ResponseEntity<org.springframework.data.domain.Page<uz.lms.app.dto.course.CourseDto>> getCoursesByTutor(@io.swagger.v3.oas.annotations.Parameter(description = "Tutor ID")
    @org.springframework.web.bind.annotation.PathVariable()
    long tutorId, @org.springframework.web.bind.annotation.RequestParam(defaultValue = "0")
    int page, @org.springframework.web.bind.annotation.RequestParam(defaultValue = "10")
    int size) {
        return null;
    }
    
    @org.springframework.web.bind.annotation.GetMapping(value = {"/{id}/summary"})
    @io.swagger.v3.oas.annotations.Operation(summary = "Get course summary", description = "Get course summary with statistics")
    @org.jetbrains.annotations.NotNull()
    public org.springframework.http.ResponseEntity<uz.lms.app.dto.course.CourseSummaryDto> getCourseSummary(@io.swagger.v3.oas.annotations.Parameter(description = "Course ID")
    @org.springframework.web.bind.annotation.PathVariable()
    long id) {
        return null;
    }
    
    @org.springframework.web.bind.annotation.PostMapping()
    @io.swagger.v3.oas.annotations.Operation(summary = "Create course", description = "Create a new course")
    @org.springframework.security.access.prepost.PreAuthorize(value = "hasRole('ADMIN') or hasRole('TUTOR')")
    @org.jetbrains.annotations.NotNull()
    public org.springframework.http.ResponseEntity<uz.lms.app.dto.course.CourseResponseDto> createCourse(@jakarta.validation.Valid()
    @org.springframework.web.bind.annotation.RequestBody()
    @org.jetbrains.annotations.NotNull()
    uz.lms.app.dto.course.CourseCreateDto createDto, @org.jetbrains.annotations.NotNull()
    org.springframework.security.core.Authentication authentication) {
        return null;
    }
    
    @org.springframework.web.bind.annotation.PutMapping(value = {"/{id}"})
    @io.swagger.v3.oas.annotations.Operation(summary = "Update course", description = "Update course information")
    @org.springframework.security.access.prepost.PreAuthorize(value = "hasRole('ADMIN') or @courseService.getCourseById(#id).tutorId == authentication.principal.id")
    @org.jetbrains.annotations.NotNull()
    public org.springframework.http.ResponseEntity<uz.lms.app.dto.course.CourseResponseDto> updateCourse(@io.swagger.v3.oas.annotations.Parameter(description = "Course ID")
    @org.springframework.web.bind.annotation.PathVariable()
    long id, @jakarta.validation.Valid()
    @org.springframework.web.bind.annotation.RequestBody()
    @org.jetbrains.annotations.NotNull()
    uz.lms.app.dto.course.CourseUpdateDto updateDto) {
        return null;
    }
    
    @org.springframework.web.bind.annotation.DeleteMapping(value = {"/{id}"})
    @io.swagger.v3.oas.annotations.Operation(summary = "Delete course", description = "Delete course by ID")
    @org.springframework.security.access.prepost.PreAuthorize(value = "hasRole('ADMIN')")
    @org.jetbrains.annotations.NotNull()
    public org.springframework.http.ResponseEntity<kotlin.Unit> deleteCourse(@io.swagger.v3.oas.annotations.Parameter(description = "Course ID")
    @org.springframework.web.bind.annotation.PathVariable()
    long id) {
        return null;
    }
    
    @org.springframework.web.bind.annotation.PostMapping(value = {"/{id}/publish"})
    @io.swagger.v3.oas.annotations.Operation(summary = "Publish course", description = "Publish a course")
    @org.springframework.security.access.prepost.PreAuthorize(value = "hasRole('ADMIN') or @courseService.getCourseById(#id).tutorId == authentication.principal.id")
    @org.jetbrains.annotations.NotNull()
    public org.springframework.http.ResponseEntity<uz.lms.app.dto.course.CourseResponseDto> publishCourse(@io.swagger.v3.oas.annotations.Parameter(description = "Course ID")
    @org.springframework.web.bind.annotation.PathVariable()
    long id) {
        return null;
    }
    
    @org.springframework.web.bind.annotation.PostMapping(value = {"/{id}/unpublish"})
    @io.swagger.v3.oas.annotations.Operation(summary = "Unpublish course", description = "Unpublish a course")
    @org.springframework.security.access.prepost.PreAuthorize(value = "hasRole('ADMIN') or @courseService.getCourseById(#id).tutorId == authentication.principal.id")
    @org.jetbrains.annotations.NotNull()
    public org.springframework.http.ResponseEntity<uz.lms.app.dto.course.CourseResponseDto> unpublishCourse(@io.swagger.v3.oas.annotations.Parameter(description = "Course ID")
    @org.springframework.web.bind.annotation.PathVariable()
    long id) {
        return null;
    }
}