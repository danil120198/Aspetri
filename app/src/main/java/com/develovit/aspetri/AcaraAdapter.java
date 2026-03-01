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

public class AcaraAdapter extends RecyclerView.Adapter<AcaraAdapter.ViewHolder> {

    private Context context;
    private List<AcaraModel> acaraList;

    public AcaraAdapter(Context context, List<AcaraModel> acaraList) {
        this.context = context;
        this.acaraList = acaraList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.list_item_acara, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        AcaraModel acara = acaraList.get(position);
        holder.tvJudul.setText(acara.getNamaEvent());
        holder.tvTanggal.setText("Tanggal: " + acara.getTanggal());

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, DetailEventActivity.class);
            intent.putExtra("nama_event", acara.getNamaEvent());
            intent.putExtra("deskripsi", acara.getDeskripsi());
            intent.putExtra("tanggal", acara.getTanggal());
            intent.putExtra("lokasi", acara.getLokasi());
            intent.putExtra("status", acara.getStatus());
            context.startActivity(intent);
        });

        // Gambar default sudah di XML
    }

    @Override
    public int getItemCount() {
        return acaraList.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvJudul, tvTanggal;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvJudul = itemView.findViewById(R.id.tvJudulAcara);
            tvTanggal = itemView.findViewById(R.id.tvTanggalAcara);
        }
    }
}

