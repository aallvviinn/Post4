package com.alvin.post4

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Spinner
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var dbHelper: DatabaseHelper

    private lateinit var etNama: EditText
    private lateinit var etNIK: EditText
    private lateinit var etKabupaten: EditText
    private lateinit var etKecamatan: EditText
    private lateinit var etDesa: EditText
    private lateinit var etRT: EditText
    private lateinit var etRW: EditText
    private lateinit var rgGender: RadioGroup
    private lateinit var spStatus: Spinner
    private lateinit var btnSimpan: Button
    private lateinit var btnReset: Button
    private lateinit var lvData: ListView

    private val daftarWarga = mutableListOf<Warga>()
    private lateinit var adapter: DataAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        dbHelper = DatabaseHelper(this)

        etNama = findViewById(R.id.etNama)
        etNIK = findViewById(R.id.etNIK)
        etKabupaten = findViewById(R.id.etKabupaten)
        etKecamatan = findViewById(R.id.etKecamatan)
        etDesa = findViewById(R.id.etDesa)
        etRT = findViewById(R.id.etRT)
        etRW = findViewById(R.id.etRW)
        rgGender = findViewById(R.id.rgGender)
        spStatus = findViewById(R.id.spStatus)
        btnSimpan = findViewById(R.id.btnSimpan)
        btnReset = findViewById(R.id.btnReset)
        lvData = findViewById(R.id.lvData)

        adapter = DataAdapter(this, daftarWarga)
        lvData.adapter = adapter

        // tampilkan data dari database
        tampilkanDataDariDB()

        btnSimpan.setOnClickListener { simpanData() }
        btnReset.setOnClickListener { resetData() }
    }

    private fun tampilkanDataDariDB() {
        daftarWarga.clear()
        daftarWarga.addAll(dbHelper.getAllWarga())
        adapter.notifyDataSetChanged()
    }

    private fun simpanData() {
        val nama = etNama.text.toString()
        val nik = etNIK.text.toString()
        val kabupaten = etKabupaten.text.toString()
        val kecamatan = etKecamatan.text.toString()
        val desa = etDesa.text.toString()
        val rt = etRT.text.toString()
        val rw = etRW.text.toString()
        val genderId = rgGender.checkedRadioButtonId

        if (nama.isEmpty() || nik.isEmpty() || genderId == -1) {
            Toast.makeText(this, "Harap isi semua data!", Toast.LENGTH_SHORT).show()
            return
        }

        val gender = findViewById<RadioButton>(genderId).text.toString()
        val status = spStatus.selectedItem.toString()

        val warga = Warga(nama, nik, kabupaten, kecamatan, desa, rt, rw, gender, status)

        // Simpan ke database
        val sukses = dbHelper.insertWarga(warga)
        if (sukses) {
            Toast.makeText(this, "Data berhasil disimpan!", Toast.LENGTH_SHORT).show()
            tampilkanDataDariDB()
            resetForm()
        } else {
            Toast.makeText(this, "Gagal menyimpan data!", Toast.LENGTH_SHORT).show()
        }
    }

    private fun resetData() {
        dbHelper.deleteAllWarga()
        daftarWarga.clear()
        adapter.notifyDataSetChanged()
        Toast.makeText(this, "Semua data telah dihapus dari database", Toast.LENGTH_SHORT).show()
    }

    private fun resetForm() {
        etNama.text.clear()
        etNIK.text.clear()
        etKabupaten.text.clear()
        etKecamatan.text.clear()
        etDesa.text.clear()
        etRT.text.clear()
        etRW.text.clear()
        rgGender.clearCheck()
        spStatus.setSelection(0)
    }
}