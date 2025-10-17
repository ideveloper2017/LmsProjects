package uz.lms.app.repository.assignment

import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import org.springframework.stereotype.Repository
import uz.lms.app.entity.assignment.Assignment
import uz.lms.app.entity.assignment.Submission
import uz.lms.app.entity.assignment.SubmissionStatus
import uz.lms.app.entity.course.Course
import uz.lms.app.entity.user.User
import java.util.*

@Repository
interface SubmissionRepository : JpaRepository<Submission, Long> {

    fun findByAssignment(assignment: Assignment): List<Submission>

    fun findByStudent(student: User): List<Submission>

    fun findByAssignmentAndStudent(assignment: Assignment, student: User): Optional<Submission>

    fun findByStatus(status: SubmissionStatus): List<Submission>

    fun findByAssignmentAndStatus(assignment: Assignment, status: SubmissionStatus): List<Submission>

    @Query("SELECT s FROM Submission s WHERE s.assignment = :assignment ORDER BY s.submittedAt DESC")
    fun findByAssignmentOrderBySubmittedAtDesc(@Param("assignment") assignment: Assignment): List<Submission>

    @Query("SELECT s FROM Submission s WHERE s.student = :student AND s.assignment.course = :course")
    fun findByStudentAndCourse(@Param("student") student: User, @Param("course") course: Course): List<Submission>

    @Query("SELECT COUNT(s) FROM Submission s WHERE s.assignment = :assignment")
    fun countByAssignment(@Param("assignment") assignment: Assignment): Long

    @Query("SELECT COUNT(s) FROM Submission s WHERE s.assignment = :assignment AND s.status = :status")
    fun countByAssignmentAndStatus(@Param("assignment") assignment: Assignment, @Param("status") status: SubmissionStatus): Long
}
