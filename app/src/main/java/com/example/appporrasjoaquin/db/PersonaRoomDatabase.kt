package com.example.appporrasjoaquin.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.appporrasjoaquin.db.dao.PersonaDao
import com.example.appporrasjoaquin.db.entity.PersonaEntity

@Database(entities = [PersonaEntity::class], version = 1)
abstract class PersonaRoomDatabase : RoomDatabase() {
    abstract fun personaDao(): PersonaDao

    companion object {
        @Volatile
        private var INSTANCIA: PersonaRoomDatabase? = null

        fun getDatabase(context: Context): PersonaRoomDatabase {
            return INSTANCIA ?: synchronized(this) {
                val instancia = Room.databaseBuilder(
                    context.applicationContext,
                    PersonaRoomDatabase::class.java,
                    "bdd18159"
                ).build()
                INSTANCIA = instancia
                instancia
            }
        }
    }
}