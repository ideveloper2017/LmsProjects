package uz.lms.app.dto.assignment

import uz.lms.app.entity.assignment.SubmissionStatus
import java.time.LocalDateTime

data class SubmissionDto(
    val id: Long?,
    val content: String?,
    val fileUrl: String?,
    val submittedAt: LocalDateTime?,
    val status: SubmissionStatus,
    val grade: Int?,
    val feedback: String?,
    val assignmentId: Long,
    val assignmentTitle: String,
    val studentId: Long,
    val studentName: String,
    val createdDate: LocalDateTime?,
    val lastModifiedDate: LocalDateTime?
)

data class SubmissionCreateDto(
    val content: String?,
    val fileUrl: String?,
    val assignmentId: Long
)

data class SubmissionUpdateDto(
    val grade: Int?,
    val feedback: String?,
    val status: SubmissionStatus?
)

data class SubmissionResponseDto(
    val id: Long?,
    val content: String?,
    val fileUrl: String?,
    val submittedAt: LocalDateTime?,
    val status: SubmissionStatus,
    val grade: Int?,
    val feedback: String?,
    val assignmentId: Long,
    val studentId: Long,
    val createdDate: LocalDateTime?,
    val lastModifiedDate: LocalDateTime?
)
