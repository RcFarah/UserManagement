package com.example.projetocadastro

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import android.content.ContentValues

class DatabaseHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "cadastro.db"
        private const val DATABASE_VERSION = 2
    }

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL("CREATE TABLE usuarios (id INTEGER PRIMARY KEY, nome TEXT, email TEXT, telefone TEXT, endereco TEXT)")
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        if (oldVersion < 2) {
            db.execSQL("ALTER TABLE usuarios ADD COLUMN telefone TEXT")
            db.execSQL("ALTER TABLE usuarios ADD COLUMN endereco TEXT")
        }
    }

    fun createUser(nome: String, email: String, telefone: String, endereco: String): Long {
        val db = writableDatabase
        val contentValues = ContentValues().apply {
            put("nome", nome)
            put("email", email)
            put("telefone", telefone)
            put("endereco", endereco)
        }
        return db.insert("usuarios", null, contentValues)
    }

    fun getAllUsers(): ArrayList<Usuario> {
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM usuarios", null)
        val users = ArrayList<Usuario>()

        while (cursor.moveToNext()) {
            val user = Usuario(
                cursor.getString(cursor.getColumnIndexOrThrow("String")),
                cursor.getString(cursor.getColumnIndexOrThrow("nome")),
                cursor.getString(cursor.getColumnIndexOrThrow("email")),
                cursor.getString(cursor.getColumnIndexOrThrow("telefone")),
                cursor.getString(cursor.getColumnIndexOrThrow("endereco"))
            )
            users.add(user)
        }
        cursor.close()
        return users
    }

    fun updateUser(usuario: Usuario): Int {
        val db = writableDatabase
        val contentValues = ContentValues().apply {
            put("nome", usuario.nome)
            put("email", usuario.email)
            put("telefone", usuario.telefone)
            put("endereco", usuario.endereco)
        }
        return db.update("usuarios", contentValues, "id = ?", arrayOf(usuario.id.toString()))
    }

    fun deleteUser(id: Int): Int {
        val db = writableDatabase
        return db.delete("usuarios", "id = ?", arrayOf(id.toString()))
    }
}