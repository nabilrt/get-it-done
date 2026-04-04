package com.abidnabil.getitdone

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Task::class], version = 1)
abstract class GetITDoneDatabase : RoomDatabase() {

    abstract fun getTaskDao(): TaskDao

    companion object{
        fun createDatabase(context: Context): GetITDoneDatabase {
            return Room.databaseBuilder(context, GetITDoneDatabase::class.java, "get-it-done").build()
        }
    }
}

