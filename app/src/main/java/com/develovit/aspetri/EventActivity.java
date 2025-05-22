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

public class EventActivity extends AppCompatActivity {
    LinearLayout containerEvent;
    String url = Data.SERVER + "get_event.php";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_event);

        containerEvent = findViewById(R.id.containerEvent);
        loadEvents();
    }

    private void loadEvents() {
        RequestQueue queue = Volley.newRequestQueue(this);

        StringRequest request = new StringRequest(Request.Method.GET, url,
                response -> {
                    try {
                        JSONArray arr = new JSONArray(response);
                        for (int i = 0; i < arr.length(); i++) {
                            JSONObject obj = arr.getJSONObject(i);

                            View card = getLayoutInflater().inflate(R.layout.item_event, null);
                            ((TextView) card.findViewById(R.id.tvNamaEvent)).setText(obj.getString("nama_event"));
                            ((TextView) card.findViewById(R.id.tvTanggal)).setText("Tanggal: " + obj.getString("tanggal"));
                            ((TextView) card.findViewById(R.id.tvLokasi)).setText("Lokasi: " + obj.getString("lokasi"));
                            ((TextView) card.findViewById(R.id.tvStatus)).setText("Status: " + obj.getString("status"));
                            ((TextView) card.findViewById(R.id.tvDeskripsi)).setText(obj.getString("deskripsi"));

                            containerEvent.addView(card);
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
