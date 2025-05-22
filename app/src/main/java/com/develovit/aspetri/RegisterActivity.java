package com.develovit.aspetri;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
public class RegisterActivity extends AppCompatActivity {
    private EditText etNamaLengkap, etEmail, etPassword, etNoHp, etAlamat, etJenjang, etTempatPraktek, etNoStpt, etKeterangan;
    private Spinner spinnerDaerah;
    private Button btnSubmit;

    ArrayList<Daerah> listDaerah = new ArrayList<>();
    ArrayAdapter<Daerah> adapterDaerah;
    String idDaerah;
    private final String URL_REGISTER = Data.SERVER+"register.php";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);

        // Inisialisasi komponen
        etNamaLengkap = findViewById(R.id.etNamaLengkap);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        etNoHp = findViewById(R.id.etNoHp);
        etAlamat = findViewById(R.id.etAlamat);
        spinnerDaerah = findViewById(R.id.daerah);
        etJenjang = findViewById(R.id.etJenjang);
        etTempatPraktek = findViewById(R.id.etTempatPraktek);
        etNoStpt = findViewById(R.id.etNoStpt);
        etKeterangan = findViewById(R.id.etKeterangan);
        btnSubmit = findViewById(R.id.btnSubmit);

        adapterDaerah = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, listDaerah);
        adapterDaerah.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerDaerah.setAdapter(adapterDaerah);

        loadDataDaerah(); // ambil data dari server

        spinnerDaerah.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                Daerah daerahDipilih = (Daerah) parent.getItemAtPosition(position);
                 idDaerah = daerahDipilih.getIdDaerah();
//                Toast.makeText(RegisterActivity.this, "ID Daerah: " + idDaerah, Toast.LENGTH_SHORT).show();
                // bisa kamu simpan atau kirim idDaerah ini ke API lain
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // kosongkan atau kasih default
            }
        });

        // Jika perlu, setup adapter untuk spinner spinnerDaerah

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                registerUser();
            }
        });
    }

    private void loadDataDaerah() {
        String url = Data.SERVER+"get_daerah.php"; // ganti dengan API kamu

        StringRequest stringRequest = new StringRequest(Request.Method.GET, url,
                response -> {
                    try {
                        JSONArray jsonArray = new JSONArray(response);

                        listDaerah.add(new Daerah("0", "Silahkan Pilih"));
                        adapterDaerah.notifyDataSetChanged();
                        for (int i = 0; i < jsonArray.length(); i++) {
                            JSONObject object = jsonArray.getJSONObject(i);
                            String idDaerah = object.getString("id_daerah");
                            String namaDaerah = object.getString("nama_daerah");

                            listDaerah.add(new Daerah(idDaerah, namaDaerah));
                        }
                        adapterDaerah.notifyDataSetChanged();
                    } catch (JSONException e) {
                        e.printStackTrace();
                        Toast.makeText(RegisterActivity.this, "Error parsing data", Toast.LENGTH_SHORT).show();
                    }
                },
                error -> {
                    Toast.makeText(RegisterActivity.this, "Gagal load data", Toast.LENGTH_SHORT).show();
                });

        Volley.newRequestQueue(this).add(stringRequest);
    }


    private void registerUser() {
        // Mengambil input dari form
        final String namaLengkap = etNamaLengkap.getText().toString().trim();
        final String email = etEmail.getText().toString().trim();
        final String password = etPassword.getText().toString().trim();
        final String noHp = etNoHp.getText().toString().trim();
        final String alamat = etAlamat.getText().toString().trim();
        final String daerah = spinnerDaerah.getSelectedItem().toString(); // pastikan spinner berisi data yang relevan
        final String jenjang = etJenjang.getText().toString().trim();
        final String tempatPraktek = etTempatPraktek.getText().toString().trim();
        final String noStpt = etNoStpt.getText().toString().trim();
        final String keterangan = etKeterangan.getText().toString().trim();

        // Validasi sederhana (tambahkan validasi lebih lanjut sesuai kebutuhan)
        if (namaLengkap.isEmpty() || email.isEmpty() || password.isEmpty() || idDaerah.equals("")) {
            Toast.makeText(RegisterActivity.this, "Nama, email, dan password wajib diisi dan daerah wajib di pilih", Toast.LENGTH_SHORT).show();
            return;
        }

        // Mengirim data ke server menggunakan Volley
        StringRequest stringRequest = new StringRequest(Request.Method.POST, URL_REGISTER,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        // Tangani respons dari API
                        try {
                            JSONObject jsonObject = new JSONObject(response);
                            boolean error = jsonObject.getBoolean("error");
                            String message = jsonObject.getString("message");

                            if (!error) {
                                Toast.makeText(RegisterActivity.this, "Pendaftaran berhasil: " + message, Toast.LENGTH_SHORT).show();
                                // Misalnya, pindah ke halaman login atau aktivitas berikutnya
                                finish();
                            } else {
                                Toast.makeText(RegisterActivity.this, "Gagal: " + message, Toast.LENGTH_SHORT).show();
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                            Toast.makeText(RegisterActivity.this, "Kesalahan JSON", Toast.LENGTH_SHORT).show();
                        }
                    }
                }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                // Tangani error koneksi
                Toast.makeText(RegisterActivity.this, "Error: " + error.toString(), Toast.LENGTH_SHORT).show();
            }
        }) {
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                // Parameter yang dikirim ke API
                Map<String, String> params = new HashMap<>();
                params.put("nama_lengkap", namaLengkap);
                params.put("email", email);
                params.put("password", password);
                params.put("no_hp", noHp);
                params.put("alamat", alamat);
                params.put("id_daerah", idDaerah); // disesuaikan dengan nilai yang diinginkan
                params.put("jenjang_anggota", jenjang);
                params.put("tempat_praktek", tempatPraktek);
                params.put("no_stpt", noStpt);
                params.put("keterangan", keterangan);
                return params;
            }
        };

        // Menambahkan request ke queue Volley
        RequestQueue requestQueue = Volley.newRequestQueue(this);
        requestQueue.add(stringRequest);
    }
}