package uz.lms.app.repository.course

import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import org.springframework.stereotype.Repository
import uz.lms.app.entity.course.Course
import uz.lms.app.entity.user.User
import java.util.*

@Repository
interface CourseRepository : JpaRepository<Course, Long> {

    fun findByTutor(tutor: User): List<Course>

    @Query("SELECT c FROM Course c WHERE c.tutor = :tutor")
    fun findByTutorPaginated(@Param("tutor") tutor: User, pageable: Pageable): Page<Course>

    fun findByTutorAndIsPublished(tutor: User, isPublished: Boolean): List<Course>

    fun findByIsPublished(isPublished: Boolean): List<Course>

    @Query("SELECT c FROM Course c WHERE c.isPublished = true")
    fun findAllPublished(pageable: Pageable): Page<Course>

    @Query("SELECT c FROM Course c WHERE c.isPublished = true AND " +
           "(LOWER(c.title) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(c.description) LIKE LOWER(CONCAT('%', :searchTerm, '%')))")
    fun searchPublishedCourses(@Param("searchTerm") searchTerm: String, pageable: Pageable): Page<Course>

    @Query("SELECT c FROM Course c WHERE c.tutor = :tutor AND " +
           "(LOWER(c.title) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(c.description) LIKE LOWER(CONCAT('%', :searchTerm, '%')))")
    fun searchCoursesByTutor(@Param("tutor") tutor: User, @Param("searchTerm") searchTerm: String, pageable: Pageable): Page<Course>

    @Query("SELECT COUNT(e) FROM Enrollment e WHERE e.course = :course AND e.status = 'COMPLETED'")
    fun countCompletedEnrollments(@Param("course") course: Course): Long

    @Query("SELECT COUNT(e) FROM Enrollment e WHERE e.course = :course AND e.status IN ('ENROLLED', 'IN_PROGRESS')")
    fun countActiveEnrollments(@Param("course") course: Course): Long
}
