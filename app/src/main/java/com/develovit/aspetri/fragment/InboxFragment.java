package com.develovit.aspetri.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.android.volley.Request;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.develovit.aspetri.Data;
import com.develovit.aspetri.R;
import com.develovit.aspetri.SessionManager;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class InboxFragment extends Fragment {

    EditText etNama, etKeluhan;
    Button btnKirim;
    String url = Data.SERVER + "kirim_keluhan.php";

    Spinner spinnerDaerah;
    ArrayList<String> daftarDaerah = new ArrayList<>();
    ArrayList<Integer> idDaerahList = new ArrayList<>();
    int idDaerahTerpilih = 0; // default

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_inbox, container, false);

        spinnerDaerah = view.findViewById(R.id.spinnerDaerah);
        etKeluhan = view.findViewById(R.id.etKeluhan);
        btnKirim = view.findViewById(R.id.btnKirim);

        btnKirim.setOnClickListener(v -> {
            String nama = spinnerDaerah.getSelectedItem().toString().trim();
            String isi = etKeluhan.getText().toString().trim();

            if ( isi.isEmpty()) {
                Toast.makeText(getActivity(), "Harap lengkapi semua field", Toast.LENGTH_SHORT).show();
                return;
            }

            kirimKeluhan(isi);
        });

        loadDaerah();

        return view;
    }

    private void loadDaerah() {
        String urlDaerah = Data.SERVER + "get_daerah.php";

        StringRequest request = new StringRequest(Request.Method.GET, urlDaerah,
                response -> {
                    try {
                        JSONArray arr = new JSONArray(response);
                        daftarDaerah.clear();
                        idDaerahList.clear();

                        for (int i = 0; i < arr.length(); i++) {
                            JSONObject obj = arr.getJSONObject(i);
                            daftarDaerah.add(obj.getString("nama_daerah"));
                            idDaerahList.add(obj.getInt("id_daerah"));
                        }

                        ArrayAdapter<String> adapter = new ArrayAdapter<>(getActivity(), android.R.layout.simple_spinner_dropdown_item, daftarDaerah);
                        spinnerDaerah.setAdapter(adapter);

                        spinnerDaerah.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                            @Override
                            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                                idDaerahTerpilih = idDaerahList.get(position);
                            }

                            @Override
                            public void onNothingSelected(AdapterView<?> parent) {}
                        });

                    } catch (JSONException e) {
                        e.printStackTrace();
                        Toast.makeText(getActivity(), "Gagal parsing data daerah", Toast.LENGTH_SHORT).show();
                    }
                },
                error -> Toast.makeText(getActivity(), "Gagal koneksi ke server", Toast.LENGTH_SHORT).show()
        );

        Volley.newRequestQueue(getActivity()).add(request);
    }

    private void kirimKeluhan(String isi) { // Hapus parameter 'nama' yang tidak sesuai
        StringRequest request = new StringRequest(Request.Method.POST, url,
                response -> {
                    if (response.equals("success")) {
                        Toast.makeText(getActivity(), "Keluhan berhasil dikirim", Toast.LENGTH_SHORT).show();
                        etKeluhan.setText("");
                    } else {
                        Toast.makeText(getActivity(), "Gagal kirim keluhan: " + response, Toast.LENGTH_LONG).show();
                    }
                },
                error -> Toast.makeText(getActivity(), "Gagal kirim keluhan: " + error.getMessage(), Toast.LENGTH_LONG).show()
        ) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                SessionManager sessionManager = new SessionManager(getActivity());
                params.put("id_pengirim", sessionManager.getIdAnggota());
                params.put("id_daerah", sessionManager.getIdDaerah()); // Ambil id_daerah dari SessionManager
                params.put("isi_keluhan", isi);
                return params;
            }
        };

        Volley.newRequestQueue(getActivity()).add(request);
    }
}


