package dev.philgear.phototrek.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [WaypointEntity::class], version = 1, exportSchema = false)
abstract class PhotoTrekDatabase : RoomDatabase() {
    abstract fun waypointDao(): WaypointDao

    companion object {
        @Volatile
        private var INSTANCE: PhotoTrekDatabase? = null

        fun getDatabase(context: Context): PhotoTrekDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    PhotoTrekDatabase::class.java,
                    "phototrek.db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
