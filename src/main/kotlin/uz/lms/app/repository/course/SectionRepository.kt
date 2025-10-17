package uz.lms.app.repository.course

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import uz.lms.app.entity.course.Course
import uz.lms.app.entity.course.Section
import java.util.*

@Repository
interface SectionRepository : JpaRepository<Section, Long> {

    fun findByCourseOrderByOrderIndex(course: Course): List<Section>

    fun findByCourseAndOrderIndex(course: Course, orderIndex: Int): Optional<Section>

    fun countByCourse(course: Course): Long
}
