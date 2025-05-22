package com.develovit.aspetri;

import android.graphics.Color;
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

public class ProgramActivity extends AppCompatActivity {
    LinearLayout containerProgram;
    String url = Data.SERVER + "get_program.php";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_program);

        containerProgram = findViewById(R.id.containerProgram);
        loadProgramKerja();
    }

    private void loadProgramKerja() {
        RequestQueue queue = Volley.newRequestQueue(this);

        StringRequest request = new StringRequest(Request.Method.GET, url,
                response -> {
                    try {
                        JSONArray arr = new JSONArray(response);
                        for (int i = 0; i < arr.length(); i++) {
                            JSONObject obj = arr.getJSONObject(i);
                            String nama = obj.getString("nama_program");
                            String deskripsi = obj.getString("deskripsi");
                            String tahun = obj.getString("tahun");
                            String status = obj.getString("status");

                            View card = getLayoutInflater().inflate(R.layout.item_program, null);
                            TextView tvNama = card.findViewById(R.id.tvNamaProgram);
                            TextView tvDeskripsi = card.findViewById(R.id.tvDeskripsi);
                            TextView tvTahun = card.findViewById(R.id.tvTahun);
                            TextView tvStatus = card.findViewById(R.id.tvStatus);

                            tvNama.setText(nama);
                            tvDeskripsi.setText(deskripsi);
                            tvTahun.setText("Tahun: " + tahun);
                            tvStatus.setText("Status: " + status);
                            tvStatus.setTextColor(status.equalsIgnoreCase("aktif") ? Color.GREEN : Color.RED);

                            containerProgram.addView(card);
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
