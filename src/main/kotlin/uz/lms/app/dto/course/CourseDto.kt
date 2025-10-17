package uz.lms.app.dto.course

import java.math.BigDecimal
import java.time.LocalDateTime

data class CourseDto(
    val id: Long?,
    val title: String,
    val description: String?,
    val price: BigDecimal?,
    val isPublished: Boolean,
    val maxStudents: Int?,
    val tutorId: Long?,
    val tutorName: String,
    val totalSections: Int,
    val totalLessons: Int,
    val totalEnrollments: Long,
    val activeEnrollments: Long,
    val completedEnrollments: Long,
    val createdDate: LocalDateTime?,
    val lastModifiedDate: LocalDateTime?
)

data class CourseCreateDto(
    val title: String,
    val description: String?,
    val price: BigDecimal?,
    val maxStudents: Int?,
    val tutorId: Long
)

data class CourseUpdateDto(
    var title: String?,
    var description: String?,
    var price: BigDecimal?,
    var maxStudents: Int?,
    var isPublished: Boolean?
)

data class CourseResponseDto(
    val id: Long?,
    val title: String,
    val description: String?,
    val price: BigDecimal?,
    val isPublished: Boolean,
    val maxStudents: Int?,
    val tutorId: Long?,
    val tutorName: String,
    val createdDate: LocalDateTime?,
    val lastModifiedDate: LocalDateTime?
)

data class CourseSummaryDto(
    val id: Long?,
    val title: String,
    val description: String?,
    val price: BigDecimal?,
    val isPublished: Boolean,
    val tutorName: String,
    var totalEnrollments: Long,
    var averageRating: Double?
)
