package uz.lms.app.dto.course

import java.time.LocalDateTime

data class SectionDto(
    val id: Long?,
    val title: String,
    val description: String?,
    val orderIndex: Int,
    val courseId: Long,
    val totalLessons: Int,
    val createdDate: LocalDateTime?,
    val lastModifiedDate: LocalDateTime?
)

data class SectionCreateDto(
    val title: String,
    val description: String?,
    val orderIndex: Int,
    val courseId: Long
)

data class SectionUpdateDto(
    val title: String?,
    val description: String?,
    val orderIndex: Int?
)

data class SectionResponseDto(
    val id: Long?,
    val title: String,
    val description: String?,
    val orderIndex: Int,
    val courseId: Long,
    val createdDate: LocalDateTime?,
    val lastModifiedDate: LocalDateTime?
)
