package com.develovit.aspetri;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class UserProfil extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_user_profil);

        // Di dalam Activity atau Fragment Anda

        SessionManager sessionManager = new SessionManager(this);

        TextView tvNamaUser = findViewById(R.id.tvNamaUser);
        TextView tvEmailUser = findViewById(R.id.tvEmailUser);
        TextView noHp = findViewById(R.id.no_hp);
        TextView alamat = findViewById(R.id.alamat);
        TextView jenjangAnggota = findViewById(R.id.jenjang_anggota);
        TextView tempatPraktek = findViewById(R.id.tempat_praktek);
        TextView noStpt = findViewById(R.id.no_stpt);
        TextView keterangan = findViewById(R.id.keterangan);
        TextView role = findViewById(R.id.role);
        TextView tanggalBergabung = findViewById(R.id.tanggal_bergabung);

        if (sessionManager.isLoggedIn()) {
            tvNamaUser.setText(sessionManager.getNamaUser());
            tvEmailUser.setText(sessionManager.getEmailUser());
            noHp.setText("No. HP\n" + sessionManager.getNoHp());
            alamat.setText("Alamat\n" + sessionManager.getAlamat());
            jenjangAnggota.setText("Jenjang Anggota\n" + sessionManager.getJenjangAnggota());
            tempatPraktek.setText("Tempat Praktik\n" + sessionManager.getTempatPraktek());
            noStpt.setText("No. STPT\n" + sessionManager.getNoStpt());
            keterangan.setText("Keterangan\n" + sessionManager.getKeterangan());
            role.setText("Role\n" + sessionManager.getRole());
            tanggalBergabung.setText("Tanggal Bergabung\n" + sessionManager.getTanggalBergabung());
        }

    }
}