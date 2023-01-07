package nl.avans.nsplanner.data.datasources.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [PoiDTO::class], version = 1)
abstract class LocalDatabase: RoomDatabase() {
    abstract fun poiDao(): PoiDao
    companion object {
        @Volatile
        private var INSTANCE: LocalDatabase? = null
        fun getInstance(context: Context): LocalDatabase {
            return INSTANCE ?: Room.databaseBuilder(
                context.applicationContext,
                LocalDatabase::class.java,
                "local_database"
            )
                .fallbackToDestructiveMigration()
                .build()
                .also {
                    INSTANCE = it
                }
        }
    }
}