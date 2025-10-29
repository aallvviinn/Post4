package com.deva123.post4

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "datawarga.db"
        private const val DATABASE_VERSION = 1
        private const val TABLE_WARGA = "warga"

        private const val COL_ID = "id"
        private const val COL_NAMA = "nama"
        private const val COL_NIK = "nik"
        private const val COL_KABUPATEN = "kabupaten"
        private const val COL_KECAMATAN = "kecamatan"
        private const val COL_DESA = "desa"
        private const val COL_RT = "rt"
        private const val COL_RW = "rw"
        private const val COL_GENDER = "gender"
        private const val COL_STATUS = "status"
    }

    override fun onCreate(db: SQLiteDatabase?) {
        val createTable = """
            CREATE TABLE $TABLE_WARGA (
                $COL_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COL_NAMA TEXT,
                $COL_NIK TEXT,
                $COL_KABUPATEN TEXT,
                $COL_KECAMATAN TEXT,
                $COL_DESA TEXT,
                $COL_RT TEXT,
                $COL_RW TEXT,
                $COL_GENDER TEXT,
                $COL_STATUS TEXT
            )
        """
        db?.execSQL(createTable)
    }

    override fun onUpgrade(db: SQLiteDatabase?, oldVersion: Int, newVersion: Int) {
        db?.execSQL("DROP TABLE IF EXISTS $TABLE_WARGA")
        onCreate(db)
    }

    fun insertWarga(warga: Warga): Boolean {
        val db = writableDatabase
        val values = ContentValues().apply {
            put(COL_NAMA, warga.nama)
            put(COL_NIK, warga.nik)
            put(COL_KABUPATEN, warga.kabupaten)
            put(COL_KECAMATAN, warga.kecamatan)
            put(COL_DESA, warga.desa)
            put(COL_RT, warga.rt)
            put(COL_RW, warga.rw)
            put(COL_GENDER, warga.gender)
            put(COL_STATUS, warga.status)
        }
        val result = db.insert(TABLE_WARGA, null, values)
        // ❌ Jangan tutup di sini
        return result != -1L
    }

    fun getAllWarga(): List<Warga> {
        val wargaList = mutableListOf<Warga>()
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM $TABLE_WARGA", null)

        if (cursor.moveToFirst()) {
            do {
                val warga = Warga(
                    cursor.getString(cursor.getColumnIndexOrThrow(COL_NAMA)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COL_NIK)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COL_KABUPATEN)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COL_KECAMATAN)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COL_DESA)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COL_RT)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COL_RW)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COL_GENDER)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COL_STATUS))
                )
                wargaList.add(warga)
            } while (cursor.moveToNext())
        }

        cursor.close()
        // ❌ Jangan close db di sini juga
        return wargaList
    }

    fun deleteAllWarga() {
        val db = writableDatabase
        db.execSQL("DELETE FROM $TABLE_WARGA")
        // ❌ Jangan close di sini
    }
}
