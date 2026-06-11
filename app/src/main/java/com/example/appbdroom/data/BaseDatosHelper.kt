package com.example.appbdroom.data

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class BaseDatosHelper(context: Context) : SQLiteOpenHelper(context, "personas.db", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            "CREATE TABLE personas (id INTEGER PRIMARY KEY AUTOINCREMENT, nombre TEXT, edad INTEGER)"
        )
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS personas")
        onCreate(db)
    }

    fun insertarPersona(nombre: String, edad: Int): Long {
        val db = writableDatabase
        val values = ContentValues()
        values.put("nombre", nombre)
        values.put("edad", edad)
        return db.insert("personas", null, values)
    }

    fun obtenerPersonas(): List<String> {
        val lista = mutableListOf<String>()
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM personas", null)
        while (cursor.moveToNext()) {
            val id = cursor.getInt(0)
            val nombre = cursor.getString(1)
            val edad = cursor.getInt(2)
            lista.add("$id - $nombre - $edad")
        }
        cursor.close()
        return lista
    }

    fun actualizarPersona(id: Int, nombre: String, edad: Int): Int {
        val db = writableDatabase
        val values = ContentValues()
        values.put("nombre", nombre)
        values.put("edad", edad)
        return db.update("personas", values, "id = ?", arrayOf(id.toString()))
    }

    fun eliminarPersona(id: Int): Int {
        val db = writableDatabase
        return db.delete("personas", "id = ?", arrayOf(id.toString()))
    }
}
