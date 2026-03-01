package com.develovit.aspetri;

import android.os.Bundle;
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

public class DetailArtikelActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_artikel);



        TextView tvJudul = findViewById(R.id.tvJudulArtikel);
        TextView tvTanggal = findViewById(R.id.tvTanggalArtikel);
        TextView tvPenulis = findViewById(R.id.tvPenulisArtikel);
        TextView tvIsi = findViewById(R.id.tvIsiArtikel);

        // 🔹 Ambil data intent
        String judul = getIntent().getStringExtra("judul");
        String isi = getIntent().getStringExtra("isi");
        String tanggal = getIntent().getStringExtra("tanggal");
        String penulis = getIntent().getStringExtra("penulis");

        // 🔹 Null safety
        if (judul == null) judul = "-";
        if (isi == null) isi = "-";
        if (tanggal == null) tanggal = "-";
        if (penulis == null) penulis = "-";

        String tanggalFormat = formatTanggalIndonesia(tanggal);

        tvJudul.setText(judul);
        tvTanggal.setText("Tanggal: " + tanggalFormat);
        tvPenulis.setText("Penulis: " + penulis);
        tvIsi.setText(isi);
    }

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