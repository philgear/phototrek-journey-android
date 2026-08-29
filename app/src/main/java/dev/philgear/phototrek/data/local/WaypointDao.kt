package dev.philgear.phototrek.data.local

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface WaypointDao {
    @Query("SELECT * FROM waypoints ORDER BY name ASC")
    fun getAllWaypoints(): Flow<List<WaypointEntity>>

    @Query("SELECT * FROM waypoints WHERE id = :id LIMIT 1")
    suspend fun getWaypointById(id: String): WaypointEntity?

    @Query("SELECT * FROM waypoints WHERE category = :category ORDER BY name ASC")
    fun getWaypointsByCategory(category: String): Flow<List<WaypointEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(waypoints: List<WaypointEntity>)

    @Query("UPDATE waypoints SET isCaptured = :isCaptured, capturedDate = :capturedDate WHERE id = :id")
    suspend fun updateCaptureStatus(id: String, isCaptured: Boolean, capturedDate: Long?)

    @Query("SELECT COUNT(*) FROM waypoints WHERE isCaptured = 1")
    fun getCapturedCount(): Flow<Int>

    @Query("SELECT COUNT(*) FROM waypoints")
    fun getTotalCount(): Flow<Int>
}
