package com.develovit.aspetri;

import android.os.Bundle;
import android.graphics.Color;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class DetailEventActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_event);


        TextView tvNamaEvent = findViewById(R.id.tvNamaEvent);
        TextView tvTanggalEvent = findViewById(R.id.tvTanggalEvent);
        TextView tvLokasiEvent = findViewById(R.id.tvLokasiEvent);
        TextView tvStatusEvent = findViewById(R.id.tvStatusEvent);
        TextView tvDeskripsiEvent = findViewById(R.id.tvDeskripsiEvent);

        // 🔹 Ambil data intent
        String namaEvent = getIntent().getStringExtra("nama_event");
        String deskripsi = getIntent().getStringExtra("deskripsi");
        String tanggal = getIntent().getStringExtra("tanggal");
        String lokasi = getIntent().getStringExtra("lokasi");
        String status = getIntent().getStringExtra("status");

        // 🔹 Null safety
        if (namaEvent == null) namaEvent = "-";
        if (tanggal == null) tanggal = "-";
        if (lokasi == null) lokasi = "-";
        if (status == null) status = "-";

        // 🔹 Format tanggal
        String tanggalFormat = formatTanggalIndonesia(tanggal);

        tvNamaEvent.setText(namaEvent);
        tvTanggalEvent.setText("Tanggal: " + tanggalFormat);
        tvLokasiEvent.setText("Lokasi: " + lokasi);
        tvStatusEvent.setText("Status: " + status);

        // 🔹 Warna status otomatis
        if (status.equalsIgnoreCase("selesai")) {
            tvStatusEvent.setTextColor(Color.parseColor("#2E7D32")); // hijau
        } else if (status.equalsIgnoreCase("terjadwal")) {
            tvStatusEvent.setTextColor(Color.parseColor("#F9A825")); // kuning
        } else {
            tvStatusEvent.setTextColor(Color.GRAY);
        }

        // 🔹 Deskripsi aman
        if (deskripsi == null || deskripsi.trim().isEmpty()) {
            tvDeskripsiEvent.setText("Tidak ada deskripsi.");
        } else {
            tvDeskripsiEvent.setText(deskripsi);
        }
    }

    // ✅ Method HARUS di dalam class
    private String formatTanggalIndonesia(String tanggal) {
        try {
            SimpleDateFormat formatAsli =
                    new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());

            Date date = formatAsli.parse(tanggal);

            SimpleDateFormat formatBaru =
                    new SimpleDateFormat("dd MMMM yyyy", new Locale("id", "ID"));

            return formatBaru.format(date);

        } catch (ParseException | NullPointerException e) {
            return tanggal;
        }
    }
}