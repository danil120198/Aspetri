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

public class VisiMisiActivity extends AppCompatActivity {
    LinearLayout containerVisiMisi;
    String url = Data.SERVER + "get_visi_misi.php";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_visi_misi2);

        containerVisiMisi = findViewById(R.id.containerVisiMisi);
        loadData();
    }

    private void loadData() {
        RequestQueue queue = Volley.newRequestQueue(this);

        StringRequest request = new StringRequest(Request.Method.GET, url,
                response -> {
                    try {
                        JSONArray arr = new JSONArray(response);
                        for (int i = 0; i < arr.length(); i++) {
                            JSONObject obj = arr.getJSONObject(i);
                            String jenis = obj.getString("jenis");
                            String isi = obj.getString("isi");

                            View card = getLayoutInflater().inflate(R.layout.item_visimisi, null);
                            TextView tvJenis = card.findViewById(R.id.tvJenis);
                            TextView tvIsi = card.findViewById(R.id.tvIsi);

                            tvJenis.setText(jenis.substring(0, 1).toUpperCase() + jenis.substring(1));
                            tvIsi.setText(isi);

                            containerVisiMisi.addView(card);
                        }
                    } catch (JSONException e) {
                        Toast.makeText(this, "Data error!", Toast.LENGTH_SHORT).show();
                    }
                },
                error -> Toast.makeText(this, "Gagal terhubung", Toast.LENGTH_SHORT).show()
        );

        queue.add(request);
    }
}
