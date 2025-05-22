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

public class ProfilActivity extends AppCompatActivity {
    LinearLayout containerProfil;
    String url = Data.SERVER+"get_profil.php"; // Ganti dengan URL API kamu

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profil);

        containerProfil = findViewById(R.id.containerProfil);
        loadDataProfil();
        loadAnggota();
    }

    private void loadDataProfil() {
        RequestQueue queue = Volley.newRequestQueue(this);

        StringRequest request = new StringRequest(Request.Method.GET, url,
                response -> {
                    try {
                        JSONArray arr = new JSONArray(response);
                        for (int i = 0; i < arr.length(); i++) {
                            JSONObject obj = arr.getJSONObject(i);
                            String judul = obj.getString("judul");
                            String isi = obj.getString("isi");

                            // Buat card view dinamis
                            View card = getLayoutInflater().inflate(R.layout.item_profil, null);
                            TextView tvJudul = card.findViewById(R.id.tvJudul);
                            TextView tvIsi = card.findViewById(R.id.tvIsi);

                            tvJudul.setText(judul);
                            tvIsi.setText(isi);

                            containerProfil.addView(card);
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                        Toast.makeText(this, "Format data error", Toast.LENGTH_SHORT).show();
                    }
                },
                error -> Toast.makeText(this, "Gagal mengambil data", Toast.LENGTH_SHORT).show()
        );

        queue.add(request);
    }

    private void loadAnggota() {
        RequestQueue queue = Volley.newRequestQueue(this);

        String url = Data.SERVER+"get_anggota.php"; // Ganti dengan URL API kamu
        StringRequest request = new StringRequest(Request.Method.GET, url,
                response -> {
                    try {
                        JSONArray arr = new JSONArray(response);
                        TextView anggota =findViewById(R.id.anggota);

                        anggota.setText("Jumlah Anggota : "+arr.length());
                    } catch (JSONException e) {
                        e.printStackTrace();
                        Toast.makeText(this, "Format data error", Toast.LENGTH_SHORT).show();
                    }
                },
                error -> Toast.makeText(this, "Gagal mengambil data", Toast.LENGTH_SHORT).show()
        );

        queue.add(request);
    }
}
