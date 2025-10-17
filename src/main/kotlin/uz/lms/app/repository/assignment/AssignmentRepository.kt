package uz.lms.app.repository.assignment

import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import org.springframework.stereotype.Repository
import uz.lms.app.entity.assignment.Assignment
import uz.lms.app.entity.assignment.AssignmentType
import uz.lms.app.entity.course.Course
import uz.lms.app.entity.user.User
import java.time.LocalDateTime
import java.util.*

@Repository
interface AssignmentRepository : JpaRepository<Assignment, Long> {

    fun findByCourse(course: Course): List<Assignment>

    fun findByCourseAndType(course: Course, type: AssignmentType): List<Assignment>

    @Query("SELECT a FROM Assignment a WHERE a.course = :course ORDER BY a.dueDate ASC")
    fun findByCourseOrderByDueDate(@Param("course") course: Course): List<Assignment>

    @Query("SELECT a FROM Assignment a WHERE a.dueDate < :now AND a.course = :course")
    fun findOverdueAssignments(@Param("course") course: Course, @Param("now") now: LocalDateTime): List<Assignment>

    @Query("SELECT a FROM Assignment a WHERE a.course IN :courses")
    fun findByCourses(@Param("courses") courses: List<Course>): List<Assignment>

    @Query("SELECT a FROM Assignment a WHERE a.course IN :courses AND a.dueDate BETWEEN :startDate AND :endDate")
    fun findAssignmentsInDateRange(
        @Param("courses") courses: List<Course>,
        @Param("startDate") startDate: LocalDateTime,
        @Param("endDate") endDate: LocalDateTime
    ): List<Assignment>
}
