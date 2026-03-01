package com.develovit.aspetri.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.develovit.aspetri.AcaraAdapter;
import com.develovit.aspetri.AcaraModel;
import com.develovit.aspetri.ArtikelActivity;
import com.develovit.aspetri.ArtikelAdapter;
import com.develovit.aspetri.ArtikelModel;
import com.develovit.aspetri.Data;
import com.develovit.aspetri.DonasiActivity;
import com.develovit.aspetri.EventActivity;
import com.develovit.aspetri.GaleriActivity;
import com.develovit.aspetri.ProfilActivity;
import com.develovit.aspetri.ProgramActivity;
import com.develovit.aspetri.R;
import com.develovit.aspetri.VideoActivity;
import com.develovit.aspetri.VisiMisiActivity;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class HomeFragment extends Fragment {

    RecyclerView recyclerAcara;
    List<AcaraModel> listAcara = new ArrayList<>();
    AcaraAdapter acaraAdapter;

    RecyclerView recyclerArtikel;
    List<ArtikelModel> listArtikel = new ArrayList<>();
    ArtikelAdapter artikelAdapter;
    public HomeFragment() {
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        // Profil
        view.findViewById(R.id.menuProfil).setOnClickListener(v -> {
            startActivity(new Intent(getActivity(), ProfilActivity.class));
        });

        // Visi & Misi
        view.findViewById(R.id.menuVisi).setOnClickListener(v -> {
            startActivity(new Intent(getActivity(), VisiMisiActivity.class));
        });

        // Program
        view.findViewById(R.id.menuProgram).setOnClickListener(v -> {
            startActivity(new Intent(getActivity(), ProgramActivity.class));
        });

        // Acara
        view.findViewById(R.id.menuAcara).setOnClickListener(v -> {
            startActivity(new Intent(getActivity(), EventActivity.class));
        });

        // Artikel
        view.findViewById(R.id.menuArtikel).setOnClickListener(v -> {
            startActivity(new Intent(getActivity(), ArtikelActivity.class));
        });

        // Galeri
        view.findViewById(R.id.menuGaleri).setOnClickListener(v -> {
            startActivity(new Intent(getActivity(), GaleriActivity.class));
        });

        // Video
        view.findViewById(R.id.menuVideo).setOnClickListener(v -> {
            startActivity(new Intent(getActivity(), VideoActivity.class));
        });

        // Donasi
        view.findViewById(R.id.menuDonasi).setOnClickListener(v -> {
            startActivity(new Intent(getActivity(), DonasiActivity.class));
        });


        recyclerAcara = view.findViewById(R.id.recyclerAcara);
        recyclerAcara.setLayoutManager(new LinearLayoutManager(getActivity()));

        acaraAdapter = new AcaraAdapter(getActivity(), listAcara);
        recyclerAcara.setAdapter(acaraAdapter);

        loadAcara(); // panggil data


        recyclerArtikel = view.findViewById(R.id.recyclerArtikel);
        recyclerArtikel.setLayoutManager(new LinearLayoutManager(getActivity()));
        artikelAdapter = new ArtikelAdapter(getActivity(), listArtikel);
        recyclerArtikel.setAdapter(artikelAdapter);

        loadArtikel(); // Panggil load data


        return view;
    }

    private void loadAcara() {
        String url = Data.SERVER + "get_event.php";

        StringRequest request = new StringRequest(Request.Method.GET, url,
                response -> {
                    try {
                        JSONArray arr = new JSONArray(response);

                        listAcara.clear(); // penting supaya tidak dobel saat reload

                        for (int i = 0; i < arr.length(); i++) {

                            JSONObject obj = arr.getJSONObject(i);

                            String namaEvent = obj.optString("nama_event", "");
                            String deskripsi = obj.optString("deskripsi", "");
                            String tanggal = obj.optString("tanggal", "");
                            String lokasi = obj.optString("lokasi", "");
                            String status = obj.optString("status", "");

                            listAcara.add(new AcaraModel(
                                    namaEvent,
                                    deskripsi,
                                    tanggal,
                                    lokasi,
                                    status
                            ));

                            // ⛔ Batasi hanya 2 acara
                            if (listAcara.size() >= 3) break;
                        }

                        acaraAdapter.notifyDataSetChanged();

                    } catch (JSONException e) {
                        e.printStackTrace();
                        Toast.makeText(getActivity(), "Gagal parsing", Toast.LENGTH_SHORT).show();
                    }
                },
                error -> Toast.makeText(getActivity(), "Gagal koneksi", Toast.LENGTH_SHORT).show()
        );

        Volley.newRequestQueue(getActivity()).add(request);
    }

    private void loadArtikel() {
        String url = Data.SERVER + "get_artikel.php";

        StringRequest request = new StringRequest(Request.Method.GET, url,
                response -> {
                    try {
                        JSONArray arr = new JSONArray(response);
                        listArtikel.clear();

                        for (int i = 0; i < arr.length(); i++) {

                            JSONObject obj = arr.getJSONObject(i);

                            String judul = obj.optString("judul", "");
                            String isi = obj.optString("isi", "");
                            String tanggal = obj.optString("tanggal", "");
                            String penulis = obj.optString("penulis", "");

                            listArtikel.add(new ArtikelModel(
                                    judul,
                                    isi,
                                    tanggal,
                                    penulis
                            ));
                        }

                        artikelAdapter.notifyDataSetChanged();

                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                },
                error -> Toast.makeText(getActivity(), "Gagal koneksi artikel", Toast.LENGTH_SHORT).show()
        );

        Volley.newRequestQueue(getActivity()).add(request);
    }
}

