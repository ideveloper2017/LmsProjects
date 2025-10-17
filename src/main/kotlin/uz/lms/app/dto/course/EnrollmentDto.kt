package uz.lms.app.dto.course

import uz.lms.app.entity.course.EnrollmentStatus
import java.time.LocalDateTime

data class EnrollmentDto(
    val id: Long?,
    val enrolledAt: LocalDateTime,
    val status: EnrollmentStatus,
    val completedAt: LocalDateTime?,
    val progressPercentage: Int,
    val studentId: Long,
    val studentName: String,
    val courseId: Long,
    val courseTitle: String,
    val createdDate: LocalDateTime?,
    val lastModifiedDate: LocalDateTime?
)

data class EnrollmentCreateDto(
    val studentId: Long,
    val courseId: Long
)

data class EnrollmentUpdateDto(
    val status: EnrollmentStatus?,
    val progressPercentage: Int?,
    val completedAt: LocalDateTime?
)

data class EnrollmentResponseDto(
    val id: Long?,
    val enrolledAt: LocalDateTime,
    val status: EnrollmentStatus,
    val completedAt: LocalDateTime?,
    val progressPercentage: Int,
    val studentId: Long,
    val courseId: Long,
    val createdDate: LocalDateTime?,
    val lastModifiedDate: LocalDateTime?
)
