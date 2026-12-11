package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "check_history")
data class CheckHistoryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val checkTypeName: String,
    val inputSummary: String,
    val verdictName: String,
    val score: Int,
    val reasonsJson: String,
    val evidence: String,
    val advice: String,
    val verdictActionInstruction: String,
    val estimatedSavedKes: Int,
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "community_reports")
data class CommunityReportEntity(
    @PrimaryKey val id: String,
    val businessOrIdentifier: String,
    val phone: String,
    val tillOrPaybill: String,
    val link: String,
    val description: String,
    val aiAssessment: String,
    val aiVerdict: String,
    val votes: Int,
    val hasVoted: Boolean = false,
    val createdAt: Long = System.currentTimeMillis(),
    val isSynced: Boolean = false
)

@Entity(tableName = "course_progress")
data class CourseProgressEntity(
    @PrimaryKey val courseId: String,
    val isUnlocked: Boolean,
    val completedLessonsCsv: String = "",
    val unlockedAt: Long = System.currentTimeMillis(),
    val mpesaPhone: String = ""
) {
    fun completedLessonNumbers(): Set<Int> {
        if (completedLessonsCsv.isBlank()) return emptySet()
        return completedLessonsCsv.split(",")
            .mapNotNull { it.trim().toIntOrNull() }
            .toSet()
    }
}
