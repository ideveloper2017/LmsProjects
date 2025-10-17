package uz.lms.app.repository.grade

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import org.springframework.stereotype.Repository
import uz.lms.app.entity.course.Course
import uz.lms.app.entity.grade.Grade
import uz.lms.app.entity.user.User
import java.util.*

@Repository
interface GradeRepository : JpaRepository<Grade, Long> {

    fun findByStudent(student: User): List<Grade>

    fun findByCourse(course: Course): List<Grade>

    fun findByStudentAndCourse(student: User, course: Course): List<Grade>

    @Query("SELECT g FROM Grade g WHERE g.student = :student ORDER BY g.createdDate DESC")
    fun findByStudentOrderByCreatedDateDesc(@Param("student") student: User): List<Grade>

    @Query("SELECT AVG(CAST(g.score AS DOUBLE)) FROM Grade g WHERE g.course = :course")
    fun getAverageScoreByCourse(@Param("course") course: Course): Double?

    @Query("SELECT AVG(CAST(g.score AS DOUBLE)) FROM Grade g WHERE g.student = :student")
    fun getAverageScoreByStudent(@Param("student") student: User): Double?

    @Query("SELECT COUNT(g) FROM Grade g WHERE g.student = :student AND g.course = :course")
    fun countGradesByStudentAndCourse(@Param("student") student: User, @Param("course") course: Course): Long
}
