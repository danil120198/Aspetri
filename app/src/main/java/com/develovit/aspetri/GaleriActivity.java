package com.develovit.aspetri;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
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
import com.bumptech.glide.Glide;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class GaleriActivity extends AppCompatActivity {
    LinearLayout containerGaleri;
    String url = Data.SERVER + "get_galeri.php";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_galeri);

        containerGaleri = findViewById(R.id.containerGaleri);
        loadGaleri();
    }

    private void loadGaleri() {
        RequestQueue queue = Volley.newRequestQueue(this);

        StringRequest request = new StringRequest(Request.Method.GET, url,
                response -> {
                    try {
                        JSONArray arr = new JSONArray(response);
                        for (int i = 0; i < arr.length(); i++) {
                            JSONObject obj = arr.getJSONObject(i);
                            String judul = obj.getString("judul");
                            String deskripsi = obj.getString("deskripsi");
                            String fotoUrl = obj.getString("foto");
                            String tanggal = obj.getString("tanggal_upload");

                            View card = getLayoutInflater().inflate(R.layout.item_galeri, null);
                            TextView tvJudul = card.findViewById(R.id.tvJudulFoto);
                            TextView tvDeskripsi = card.findViewById(R.id.tvDeskripsiFoto);
                            TextView tvTanggal = card.findViewById(R.id.tvTanggalFoto);
                            ImageView imgFoto = card.findViewById(R.id.imgFoto);

                            tvJudul.setText(judul);
                            tvDeskripsi.setText(deskripsi);
                            tvTanggal.setText("Tanggal: " + tanggal);


                            Glide.with(this)
                                    .load("http://develovit.com/keanggotaan/uploads/galeri/"+fotoUrl)
                                    .into(imgFoto);


                            containerGaleri.addView(card);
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
