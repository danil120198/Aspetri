package com.develovit.aspetri;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.LinearLayout;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.develovit.aspetri.fragment.AkunFragment;
import com.develovit.aspetri.fragment.HomeFragment;
import com.develovit.aspetri.fragment.InboxFragment;
import com.develovit.aspetri.fragment.VisiMisiFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    LinearLayout menuProfil, menuVisi, menuProgram, menuAcara, menuArtikel, menuGaleri, menuVideo, menuDonasi;

    @SuppressLint("NonConstantResourceId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // --- Inisialisasi menu grid ---
//        menuProfil = findViewById(R.id.menuProfil);
//        menuVisi = findViewById(R.id.menuVisi);
//        menuProgram = findViewById(R.id.menuProgram);
//        menuAcara = findViewById(R.id.menuAcara);
//        menuArtikel = findViewById(R.id.menuArtikel);
//        menuGaleri = findViewById(R.id.menuGaleri);
//        menuVideo = findViewById(R.id.menuVideo);
//        menuDonasi = findViewById(R.id.menuDonasi);

        // --- Aksi klik masing-masing menu ---
//        menuProfil.setOnClickListener(v -> startActivity(new Intent(this, ProfilActivity.class)));
//        menuVisi.setOnClickListener(v -> startActivity(new Intent(this, VisiMisiActivity.class)));
//        menuProgram.setOnClickListener(v -> startActivity(new Intent(this, ProgramActivity.class)));
//        menuAcara.setOnClickListener(v -> startActivity(new Intent(this, AcaraActivity.class)));
//        menuArtikel.setOnClickListener(v -> startActivity(new Intent(this, ArtikelActivity.class)));
//        menuGaleri.setOnClickListener(v -> startActivity(new Intent(this, GaleriActivity.class)));
//        menuVideo.setOnClickListener(v -> startActivity(new Intent(this, VideoActivity.class)));
//        menuDonasi.setOnClickListener(v -> startActivity(new Intent(this, DonasiActivity.class)));

        // --- Bottom Navigation ---
        loadFragment(new HomeFragment());

        BottomNavigationView bottomNav = findViewById(R.id.bottomNavigation);
        bottomNav.setOnItemSelectedListener(item -> {
            Fragment selectedFragment = null;
            int id = item.getItemId();

            if (id == R.id.nav_home) {
                selectedFragment = new HomeFragment();
            } else if (id == R.id.nav_visi) {
                selectedFragment = new VisiMisiFragment();
            } else if (id == R.id.nav_inbox) {
                selectedFragment = new InboxFragment();
            } else if (id == R.id.nav_lainnya) {
                selectedFragment = new AkunFragment();
            }

            if (selectedFragment != null) {
                loadFragment(selectedFragment);
                return true;
            }

            return false;
        });




    }

    private void loadFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.frame_container, fragment)
                .commit();
    }

}
