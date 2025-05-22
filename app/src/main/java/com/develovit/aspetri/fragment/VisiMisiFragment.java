package com.develovit.aspetri.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.develovit.aspetri.Data;
import com.develovit.aspetri.R;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class VisiMisiFragment extends Fragment {
    public VisiMisiFragment() {}
    LinearLayout containerVisiMisi;
    String url = Data.SERVER + "get_visi_misi.php";
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view =  inflater.inflate(R.layout.fragment_visi_misi, container, false);

        containerVisiMisi = view.findViewById(R.id.containerVisiMisi);
        loadData();
        return view;
    }

    private void loadData() {
        RequestQueue queue = Volley.newRequestQueue(getActivity());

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
                        Toast.makeText(getActivity(), "Data error!", Toast.LENGTH_SHORT).show();
                    }
                },
                error -> Toast.makeText(getActivity(), "Gagal terhubung", Toast.LENGTH_SHORT).show()
        );

        queue.add(request);
    }
}

