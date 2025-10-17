package uz.lms.app.dto.grade

import java.time.LocalDateTime

data class GradeDto(
    val id: Long?,
    val score: Int,
    val letterGrade: String?,
    val comments: String?,
    val studentId: Long,
    val studentName: String,
    val courseId: Long,
    val courseTitle: String,
    val assignmentId: Long?,
    val assignmentTitle: String?,
    val createdDate: LocalDateTime?,
    val lastModifiedDate: LocalDateTime?
)

data class GradeCreateDto(
    val score: Int,
    val letterGrade: String?,
    val comments: String?,
    val studentId: Long,
    val courseId: Long,
    val assignmentId: Long?
)

data class GradeUpdateDto(
    val score: Int?,
    val letterGrade: String?,
    val comments: String?
)

data class GradeResponseDto(
    val id: Long?,
    val score: Int,
    val letterGrade: String?,
    val comments: String?,
    val studentId: Long,
    val courseId: Long,
    val assignmentId: Long?,
    val createdDate: LocalDateTime?,
    val lastModifiedDate: LocalDateTime?
)
