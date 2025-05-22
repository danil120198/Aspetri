package com.develovit.aspetri;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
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

public class VideoActivity extends AppCompatActivity {
    LinearLayout containerVideo;
    String url = Data.SERVER + "get_video.php";

    @SuppressLint("SetJavaScriptEnabled")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_video);

        containerVideo = findViewById(R.id.containerVideo);
        loadVideo();
    }

    private void loadVideo() {
        RequestQueue queue = Volley.newRequestQueue(this);

        StringRequest request = new StringRequest(Request.Method.GET, url,
                response -> {
                    try {
                        JSONArray arr = new JSONArray(response);
                        for (int i = 0; i < arr.length(); i++) {
                            JSONObject obj = arr.getJSONObject(i);

                            View card = getLayoutInflater().inflate(R.layout.item_video, null);
                            WebView webVideo = card.findViewById(R.id.webVideo);
                            TextView tvJudul = card.findViewById(R.id.tvJudulVideo);
                            TextView tvDeskripsi = card.findViewById(R.id.tvDeskripsiVideo);
                            TextView tvTanggal = card.findViewById(R.id.tvTanggalVideo);

                            String embedLink = obj.getString("link_youtube");
                            String frame = "<iframe width=\"100%\" height=\"100%\" src=\"" + embedLink + "\" frameborder=\"0\" allowfullscreen></iframe>";

                            webVideo.getSettings().setJavaScriptEnabled(true);
                            webVideo.loadData(frame, "text/html", "utf-8");

                            tvJudul.setText(obj.getString("judul"));
                            tvDeskripsi.setText(obj.getString("deskripsi"));
                            tvTanggal.setText("Tanggal: " + obj.getString("tanggal_upload"));

                            containerVideo.addView(card);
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
