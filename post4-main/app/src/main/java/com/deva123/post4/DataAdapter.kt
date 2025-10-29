package com.deva123.post4

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TextView

class DataAdapter(context: Context, private val dataList: List<Warga>) :
    ArrayAdapter<Warga>(context, 0, dataList) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_warga, parent, false)
        val warga = dataList[position]

        view.findViewById<TextView>(R.id.tvNama).text = "Nama: ${warga.nama}"
        view.findViewById<TextView>(R.id.tvNik).text = "NIK: ${warga.nik}"
        view.findViewById<TextView>(R.id.tvAlamat).text =
            "Alamat: ${warga.desa}, ${warga.kecamatan}, ${warga.kabupaten}"
        view.findViewById<TextView>(R.id.tvGenderStatus).text =
            "Gender: ${warga.gender} | Status: ${warga.status}"

        return view
    }
}
