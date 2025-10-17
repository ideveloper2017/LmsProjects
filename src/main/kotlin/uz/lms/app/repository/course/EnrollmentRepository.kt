package uz.lms.app.repository.course

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import org.springframework.stereotype.Repository
import uz.lms.app.entity.course.Course
import uz.lms.app.entity.course.Enrollment
import uz.lms.app.entity.course.EnrollmentStatus
import uz.lms.app.entity.user.User
import java.util.*

@Repository
interface EnrollmentRepository : JpaRepository<Enrollment, Long> {

    fun findByStudentAndCourse(student: User, course: Course): Optional<Enrollment>

    fun findByStudent(student: User): List<Enrollment>

    fun findByCourse(course: Course): List<Enrollment>

    fun findByCourseAndStatus(course: Course, status: EnrollmentStatus): List<Enrollment>

    @Query("SELECT e FROM Enrollment e WHERE e.student = :student AND e.status IN ('ENROLLED', 'IN_PROGRESS')")
    fun findActiveEnrollmentsByStudent(@Param("student") student: User): List<Enrollment>

    @Query("SELECT e FROM Enrollment e WHERE e.course = :course AND e.student = :student AND e.status IN ('ENROLLED', 'IN_PROGRESS')")
    fun findActiveEnrollment(@Param("student") student: User, @Param("course") course: Course): Optional<Enrollment>

    @Query("SELECT COUNT(e) FROM Enrollment e WHERE e.course = :course")
    fun countTotalEnrollments(@Param("course") course: Course): Long

    @Query("SELECT COUNT(e) FROM Enrollment e WHERE e.course = :course AND e.status = :status")
    fun countEnrollmentsByStatus(@Param("course") course: Course, @Param("status") status: EnrollmentStatus): Long
}
