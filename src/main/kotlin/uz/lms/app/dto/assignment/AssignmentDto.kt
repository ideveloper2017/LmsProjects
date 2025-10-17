package uz.lms.app.dto.assignment

import uz.lms.app.entity.assignment.AssignmentType
import java.math.BigDecimal
import java.time.LocalDateTime

data class AssignmentDto(
    val id: Long?,
    val title: String,
    val description: String?,
    val dueDate: LocalDateTime,
    val maxPoints: Int,
    val type: AssignmentType,
    val fileUrl: String?,
    val courseId: Long,
    val courseTitle: String,
    val totalSubmissions: Long,
    val gradedSubmissions: Long,
    val createdDate: LocalDateTime?,
    val lastModifiedDate: LocalDateTime?
)

data class AssignmentCreateDto(
    val title: String,
    val description: String?,
    val dueDate: LocalDateTime,
    val maxPoints: Int,
    val type: AssignmentType,
    val fileUrl: String?,
    val courseId: Long
)

data class AssignmentUpdateDto(
    val title: String?,
    val description: String?,
    val dueDate: LocalDateTime?,
    val maxPoints: Int?,
    val type: AssignmentType?,
    val fileUrl: String?
)

data class AssignmentResponseDto(
    val id: Long?,
    val title: String,
    val description: String?,
    val dueDate: LocalDateTime,
    val maxPoints: Int,
    val type: AssignmentType,
    val fileUrl: String?,
    val courseId: Long,
    val createdDate: LocalDateTime?,
    val lastModifiedDate: LocalDateTime?
)
