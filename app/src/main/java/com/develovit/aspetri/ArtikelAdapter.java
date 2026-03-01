package com.develovit.aspetri;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ArtikelAdapter extends RecyclerView.Adapter<ArtikelAdapter.ViewHolder> {

    private Context context;
    private List<ArtikelModel> artikelList;

    public ArtikelAdapter(Context context, List<ArtikelModel> artikelList) {
        this.context = context;
        this.artikelList = artikelList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.list_item_artikel, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ArtikelModel artikel = artikelList.get(position);
        holder.tvJudul.setText(artikel.getJudul());
        holder.tvTanggal.setText("Tanggal: " + artikel.getTanggal());

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, DetailArtikelActivity.class);
            intent.putExtra("judul", artikel.getJudul());
            intent.putExtra("isi", artikel.getIsi());
            intent.putExtra("tanggal", artikel.getTanggal());
            intent.putExtra("penulis", artikel.getPenulis());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return artikelList.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvJudul, tvTanggal;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvJudul = itemView.findViewById(R.id.tvJudulArtikel);
            tvTanggal = itemView.findViewById(R.id.tvTanggalArtikel);
        }
    }
}

