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

public class DonasiActivity extends AppCompatActivity {
    LinearLayout containerDonasi;
    String url = Data.SERVER + "get_donasi.php";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_donasi);

        containerDonasi = findViewById(R.id.containerDonasi);
        loadDonasi();
    }

    private void loadDonasi() {
        RequestQueue queue = Volley.newRequestQueue(this);

        StringRequest request = new StringRequest(Request.Method.GET, url,
                response -> {
                    try {
                        JSONArray arr = new JSONArray(response);
                        for (int i = 0; i < arr.length(); i++) {
                            JSONObject obj = arr.getJSONObject(i);

                            View card = getLayoutInflater().inflate(R.layout.item_donasi, null);
                            TextView tvJudul = card.findViewById(R.id.tvJudulDonasi);
                            TextView tvIsi = card.findViewById(R.id.tvIsiDonasi);
                            ImageView imgQR = card.findViewById(R.id.imgQR);

                            tvJudul.setText(obj.getString("judul"));
                            tvIsi.setText(obj.getString("isi"));
                            Glide.with(this).load("http://develovit.com/keanggotaan/uploads/donasi/"+obj.getString("gambar")).into(imgQR);

                            containerDonasi.addView(card);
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
