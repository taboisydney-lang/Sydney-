package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface LegitDao {
    // Check History
    @Query("SELECT * FROM check_history ORDER BY timestamp DESC")
    fun observeHistory(): Flow<List<CheckHistoryEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHistory(item: CheckHistoryEntity): Long

    @Query("SELECT * FROM check_history WHERE id = :id LIMIT 1")
    suspend fun getHistoryById(id: Long): CheckHistoryEntity?

    // Community Reports
    @Query("SELECT * FROM community_reports ORDER BY votes DESC, createdAt DESC")
    fun observeCommunityReports(): Flow<List<CommunityReportEntity>>

    @Query("SELECT COUNT(*) FROM community_reports")
    suspend fun getCommunityReportCount(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertReport(report: CommunityReportEntity)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertReportsIfAbsent(reports: List<CommunityReportEntity>)

    @Query("UPDATE community_reports SET votes = votes + 1, hasVoted = 1 WHERE id = :reportId AND hasVoted = 0")
    suspend fun voteScam(reportId: String): Int

    // Course Progress
    @Query("SELECT * FROM course_progress")
    fun observeAllCourseProgress(): Flow<List<CourseProgressEntity>>

    @Query("SELECT * FROM course_progress WHERE courseId = :courseId LIMIT 1")
    suspend fun getCourseProgress(courseId: String): CourseProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertCourseProgress(progress: CourseProgressEntity)
}
