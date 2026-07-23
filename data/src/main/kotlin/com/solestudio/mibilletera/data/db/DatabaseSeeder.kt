package com.solestudio.mibilletera.data.db

import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import java.util.UUID

/**
 * Seeds the initial categories/subcategories from the spec on first
 * database creation: General (Mercado, Almuerzo, Luz, Agua, Internet),
 * Transporte (Gasolina, Peajes, Parqueadero) and Salidas (Cine,
 * Restaurante, Viajes, Paseos).
 */
class DatabaseSeeder : RoomDatabase.Callback() {

    override fun onCreate(db: SupportSQLiteDatabase) {
        super.onCreate(db)

        val generalId = insertCategory(db, "General", isUserDefined = false)
        val transporteId = insertCategory(db, "Transporte", isUserDefined = false)
        val salidasId = insertCategory(db, "Salidas", isUserDefined = false)

        listOf("Mercado", "Almuerzo", "Luz", "Agua", "Internet")
            .forEach { insertSubcategory(db, it, generalId) }
        listOf("Gasolina", "Peajes", "Parqueadero")
            .forEach { insertSubcategory(db, it, transporteId) }
        listOf("Cine", "Restaurante", "Viajes", "Paseos")
            .forEach { insertSubcategory(db, it, salidasId) }
    }

    private fun insertCategory(db: SupportSQLiteDatabase, name: String, isUserDefined: Boolean): String {
        val id = UUID.randomUUID().toString()
        db.execSQL(
            "INSERT INTO categories (id, name, isUserDefined) VALUES (?, ?, ?)",
            arrayOf(id, name, if (isUserDefined) 1 else 0),
        )
        return id
    }

    private fun insertSubcategory(db: SupportSQLiteDatabase, name: String, categoryId: String) {
        db.execSQL(
            "INSERT INTO subcategories (id, name, categoryId, isUserDefined) VALUES (?, ?, ?, ?)",
            arrayOf(UUID.randomUUID().toString(), name, categoryId, 0),
        )
    }
}
