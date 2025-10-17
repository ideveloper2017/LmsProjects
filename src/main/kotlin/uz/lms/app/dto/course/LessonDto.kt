package uz.lms.app.dto.course

import java.time.LocalDateTime

data class LessonDto(
    val id: Long?,
    val title: String,
    val content: String?,
    val videoUrl: String?,
    val duration: Int?,
    val orderIndex: Int,
    val isPreview: Boolean,
    val sectionId: Long,
    val createdDate: LocalDateTime?,
    val lastModifiedDate: LocalDateTime?
)

data class LessonCreateDto(
    val title: String,
    val content: String?,
    val videoUrl: String?,
    val duration: Int?,
    val orderIndex: Int,
    val isPreview: Boolean,
    val sectionId: Long
)

data class LessonUpdateDto(
    val title: String?,
    val content: String?,
    val videoUrl: String?,
    val duration: Int?,
    val orderIndex: Int?,
    val isPreview: Boolean?
)

data class LessonResponseDto(
    val id: Long?,
    val title: String,
    val content: String?,
    val videoUrl: String?,
    val duration: Int?,
    val orderIndex: Int,
    val isPreview: Boolean,
    val sectionId: Long,
    val createdDate: LocalDateTime?,
    val lastModifiedDate: LocalDateTime?
)
