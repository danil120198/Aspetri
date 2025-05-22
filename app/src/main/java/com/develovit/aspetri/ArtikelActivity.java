package com.develovit.aspetri;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class ArtikelActivity extends AppCompatActivity {
    LinearLayout containerArtikel;
    String url = Data.SERVER + "get_artikel.php";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_artikel);

        containerArtikel = findViewById(R.id.containerArtikel);
        loadArtikel();
    }

    private void loadArtikel() {
        RequestQueue queue = Volley.newRequestQueue(this);

        StringRequest request = new StringRequest(Request.Method.GET, url,
                response -> {
                    try {
                        JSONArray arr = new JSONArray(response);
                        for (int i = 0; i < arr.length(); i++) {
                            JSONObject obj = arr.getJSONObject(i);
                            String judul = obj.getString("judul");
                            String isi = obj.getString("isi");
                            String tanggal = obj.getString("tanggal");
                            String penulis = obj.getString("penulis");

                            View card = getLayoutInflater().inflate(R.layout.item_artikel, null);
                            ((TextView) card.findViewById(R.id.tvJudul)).setText(judul);
                            ((TextView) card.findViewById(R.id.tvTanggal)).setText("Tanggal: " + tanggal);
                            ((TextView) card.findViewById(R.id.tvPenulis)).setText("Penulis: " + penulis);
                            ((TextView) card.findViewById(R.id.tvIsi)).setText(isi.length() > 150 ? isi.substring(0, 150) + "..." : isi);

                            containerArtikel.addView(card);
                        }
                    } catch (JSONException e) {
                        Toast.makeText(this, "Gagal parsing data", Toast.LENGTH_SHORT).show();
                    }
                },
                error -> Toast.makeText(this, "Gagal koneksi", Toast.LENGTH_SHORT).show()
        );

        queue.add(request);
    }
}
