package uz.lms.app.controller.course

import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.Parameter
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import org.springframework.data.domain.Page
import org.springframework.data.domain.PageRequest
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.security.access.prepost.PreAuthorize
import org.springframework.security.core.Authentication
import org.springframework.web.bind.annotation.*
import uz.lms.app.dto.course.CourseCreateDto
import uz.lms.app.dto.course.CourseDto
import uz.lms.app.dto.course.CourseResponseDto
import uz.lms.app.dto.course.CourseSummaryDto
import uz.lms.app.dto.course.CourseUpdateDto
import uz.lms.app.service.course.CourseService

@RestController
@RequestMapping("/api/courses")
@Tag(name = "Course Management", description = "Course management APIs")
class CourseController(
    private val courseService: CourseService
) {

    @GetMapping("/{id}")
    @Operation(summary = "Get course by ID", description = "Get course information by ID")
    fun getCourseById(@Parameter(description = "Course ID") @PathVariable id: Long): ResponseEntity<CourseDto> {
        val course = courseService.getCourseById(id)
        return ResponseEntity.ok(course)
    }

    @GetMapping
    @Operation(summary = "Get all courses", description = "Get paginated list of all courses")
    @PreAuthorize("hasRole('ADMIN') or hasRole('MANAGER')")
    fun getAllCourses(
        @RequestParam(defaultValue = "0") page: Int,
        @RequestParam(defaultValue = "10") size: Int
    ): ResponseEntity<Page<CourseDto>> {
        val pageable = PageRequest.of(page, size)
        val courses = courseService.getAllCourses(pageable)
        return ResponseEntity.ok(courses)
    }

    @GetMapping("/published")
    @Operation(summary = "Get published courses", description = "Get paginated list of published courses")
    fun getPublishedCourses(
        @RequestParam(defaultValue = "0") page: Int,
        @RequestParam(defaultValue = "10") size: Int
    ): ResponseEntity<Page<CourseDto>> {
        val pageable = PageRequest.of(page, size)
        val courses = courseService.getPublishedCourses(pageable)
        return ResponseEntity.ok(courses)
    }

    @GetMapping("/published/search")
    @Operation(summary = "Search published courses", description = "Search published courses by title or description")
    fun searchPublishedCourses(
        @RequestParam searchTerm: String,
        @RequestParam(defaultValue = "0") page: Int,
        @RequestParam(defaultValue = "10") size: Int
    ): ResponseEntity<Page<CourseDto>> {
        val pageable = PageRequest.of(page, size)
        val courses = courseService.searchPublishedCourses(searchTerm, pageable)
        return ResponseEntity.ok(courses)
    }

    @GetMapping("/tutor/{tutorId}")
    @Operation(summary = "Get courses by tutor", description = "Get courses taught by specific tutor")
    @PreAuthorize("hasRole('ADMIN') or hasRole('MANAGER') or @courseService.getCourseById(#id).tutorId == authentication.principal.id")
    fun getCoursesByTutor(
        @Parameter(description = "Tutor ID") @PathVariable tutorId: Long,
        @RequestParam(defaultValue = "0") page: Int,
        @RequestParam(defaultValue = "10") size: Int
    ): ResponseEntity<Page<CourseDto>> {
        val pageable = PageRequest.of(page, size)
        val courses = courseService.getCoursesByTutor(tutorId, pageable)
        return ResponseEntity.ok(courses)
    }

    @GetMapping("/{id}/summary")
    @Operation(summary = "Get course summary", description = "Get course summary with statistics")
    fun getCourseSummary(@Parameter(description = "Course ID") @PathVariable id: Long): ResponseEntity<CourseSummaryDto> {
        val summary = courseService.getCourseSummary(id)
        return ResponseEntity.ok(summary)
    }

    @PostMapping
    @Operation(summary = "Create course", description = "Create a new course")
    @PreAuthorize("hasRole('ADMIN') or hasRole('TUTOR')")
    fun createCourse(
        @Valid @RequestBody createDto: CourseCreateDto,
        authentication: Authentication
    ): ResponseEntity<CourseResponseDto> {
        val course = courseService.createCourse(createDto, authentication.name)
        return ResponseEntity.status(HttpStatus.CREATED).body(course)
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update course", description = "Update course information")
    @PreAuthorize("hasRole('ADMIN') or @courseService.getCourseById(#id).tutorId == authentication.principal.id")
    fun updateCourse(
        @Parameter(description = "Course ID") @PathVariable id: Long,
        @Valid @RequestBody updateDto: CourseUpdateDto
    ): ResponseEntity<CourseResponseDto> {
        val course = courseService.updateCourse(id, updateDto)
        return ResponseEntity.ok(course)
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete course", description = "Delete course by ID")
    @PreAuthorize("hasRole('ADMIN')")
    fun deleteCourse(@Parameter(description = "Course ID") @PathVariable id: Long): ResponseEntity<Unit> {
        courseService.deleteCourse(id)
        return ResponseEntity.noContent().build()
    }

    @PostMapping("/{id}/publish")
    @Operation(summary = "Publish course", description = "Publish a course")
    @PreAuthorize("hasRole('ADMIN') or @courseService.getCourseById(#id).tutorId == authentication.principal.id")
    fun publishCourse(@Parameter(description = "Course ID") @PathVariable id: Long): ResponseEntity<CourseResponseDto> {
        val course = courseService.publishCourse(id)
        return ResponseEntity.ok(course)
    }

    @PostMapping("/{id}/unpublish")
    @Operation(summary = "Unpublish course", description = "Unpublish a course")
    @PreAuthorize("hasRole('ADMIN') or @courseService.getCourseById(#id).tutorId == authentication.principal.id")
    fun unpublishCourse(@Parameter(description = "Course ID") @PathVariable id: Long): ResponseEntity<CourseResponseDto> {
        val course = courseService.unpublishCourse(id)
        return ResponseEntity.ok(course)
    }
}
