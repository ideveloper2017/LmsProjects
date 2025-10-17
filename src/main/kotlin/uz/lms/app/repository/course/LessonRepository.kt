package uz.lms.app.repository.course

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import uz.lms.app.entity.course.Lesson
import uz.lms.app.entity.course.Section
import java.util.*

@Repository
interface LessonRepository : JpaRepository<Lesson, Long> {


}
