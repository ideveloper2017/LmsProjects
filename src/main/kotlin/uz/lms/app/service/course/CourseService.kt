package uz.lms.app.service.course

import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import uz.lms.app.dto.course.CourseCreateDto
import uz.lms.app.dto.course.CourseDto
import uz.lms.app.dto.course.CourseResponseDto
import uz.lms.app.dto.course.CourseSummaryDto
import uz.lms.app.dto.course.CourseUpdateDto
import uz.lms.app.entity.course.Course
import uz.lms.app.entity.user.User
import uz.lms.app.repository.course.CourseRepository
import uz.lms.app.repository.course.EnrollmentRepository
import uz.lms.app.repository.user.UserRepository

@Service
@Transactional(readOnly = true)
class CourseService(
    private val courseRepository: CourseRepository,
    private val enrollmentRepository: EnrollmentRepository,
    private val userRepository: UserRepository,

) {

    fun getCourseById(id: Long): CourseDto {
        val course = findCourseById(id)
        return mapToDto(course)
    }

    fun getAllCourses(pageable: Pageable): Page<CourseDto> {
        return courseRepository.findAll(pageable).map { mapToDto(it) }
    }

    fun getPublishedCourses(pageable: Pageable): Page<CourseDto> {
        return courseRepository.findAllPublished(pageable).map { mapToDto(it) }
    }

    fun searchPublishedCourses(searchTerm: String, pageable: Pageable): Page<CourseDto> {
        return courseRepository.searchPublishedCourses(searchTerm, pageable).map { mapToDto(it) }
    }

    fun getCoursesByTutor(tutorId: Long, pageable: Pageable): Page<CourseDto> {
        val tutor = userRepository.findById(tutorId)
            .orElseThrow { NoSuchElementException("Tutor not found with id: $tutorId") }

        return courseRepository.findByTutorPaginated(tutor, pageable).map { mapToDto(it) }
    }

    fun searchCoursesByTutor(tutorId: Long, searchTerm: String, pageable: Pageable): Page<CourseDto> {
        val tutor = userRepository.findById(tutorId)
            .orElseThrow { NoSuchElementException("Tutor not found with id: $tutorId") }

        return courseRepository.searchCoursesByTutor(tutor, searchTerm, pageable).map { mapToDto(it) }
    }

    fun getCourseSummary(courseId: Long): CourseSummaryDto {
        val course = findCourseById(courseId)
        val summaryDto = mapToSummaryDto(course)

        // Calculate additional statistics
        summaryDto.totalEnrollments = enrollmentRepository.countTotalEnrollments(course)
        summaryDto.averageRating = 4.5 // This would come from a rating system

        return summaryDto
    }

    @Transactional
    fun createCourse(createDto: CourseCreateDto, tutorUsername: String): CourseResponseDto {
        val tutor = userRepository.findByUsername(tutorUsername)
            .orElseThrow { NoSuchElementException("Tutor not found with username: $tutorUsername") }

        val course = mapToEntity(createDto, tutor)
        val savedCourse = courseRepository.save(course)
        return mapToResponseDto(savedCourse)
    }

    @Transactional
    fun updateCourse(id: Long, updateDto: CourseUpdateDto): CourseResponseDto {
        val course = findCourseById(id)

        updateDto.title?.let { course.title = it }
        updateDto.description?.let { course.description = it }
        updateDto.price?.let { course.price = it }
        updateDto.maxStudents?.let { course.maxStudents = it }
        updateDto.isPublished?.let { course.isPublished = it }

        val updatedCourse = courseRepository.save(course)
        return mapToResponseDto(updatedCourse)
    }

    @Transactional
    fun deleteCourse(id: Long) {
        val course = findCourseById(id)
        courseRepository.delete(course)
    }

    @Transactional
    fun publishCourse(id: Long): CourseResponseDto {
        val course = findCourseById(id)
        course.isPublished = true
        val updatedCourse = courseRepository.save(course)
        return mapToResponseDto(updatedCourse)
    }

    @Transactional
    fun unpublishCourse(id: Long): CourseResponseDto {
        val course = findCourseById(id)
        course.isPublished = false
        val updatedCourse = courseRepository.save(course)
        return mapToResponseDto(updatedCourse)
    }

    private fun findCourseById(id: Long): Course {
        return courseRepository.findById(id)
            .orElseThrow { NoSuchElementException("Course not found with id: $id") }
    }

    private fun mapToDto(course: Course): CourseDto {
        return CourseDto(
            id = course.id,
            title = course.title,
            description = course.description,
            price = course.price,
            isPublished = course.isPublished,
            maxStudents = course.maxStudents,
            tutorId = course.tutor.id,
            tutorName = course.tutor.getFullName(),
            totalSections = course.sections.size,
            totalLessons = course.sections.sumOf { it.lessons.size },
            totalEnrollments = 0L, // Would need to calculate from enrollments
            activeEnrollments = 0L,
            completedEnrollments = 0L,
            createdDate = course.createdDate,
            lastModifiedDate = course.lastModifiedDate
        )
    }

    private fun mapToEntity(createDto: CourseCreateDto, tutor: User): Course {
        return Course(
            title = createDto.title,
            description = createDto.description,
            price = createDto.price,
            isPublished = false,
            maxStudents = createDto.maxStudents,
            tutor = tutor
        )
    }

    private fun mapToResponseDto(course: Course): CourseResponseDto {
        return CourseResponseDto(
            id = course.id,
            title = course.title,
            description = course.description,
            price = course.price,
            isPublished = course.isPublished,
            maxStudents = course.maxStudents,
            tutorId = course.tutor.id,
            tutorName = course.tutor.getFullName(),
            createdDate = course.createdDate,
            lastModifiedDate = course.lastModifiedDate
        )
    }

    private fun mapToSummaryDto(course: Course): CourseSummaryDto {
        return CourseSummaryDto(
            id = course.id,
            title = course.title,
            description = course.description,
            price = course.price,
            isPublished = course.isPublished,
            tutorName = course.tutor.getFullName(),
            totalEnrollments = 0L,
            averageRating = null
        )
    }
}
