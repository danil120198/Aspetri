package com.develovit.aspetri.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.develovit.aspetri.LoginActivity;
import com.develovit.aspetri.ProfilActivity;
import com.develovit.aspetri.R;
import com.develovit.aspetri.SessionManager;
import com.develovit.aspetri.TentangActivity;
import com.develovit.aspetri.UserProfil;

public class AkunFragment extends Fragment {
    public AkunFragment() {}


        TextView tvNamaUser, tvEmailUser;

        @Nullable
        @Override
        public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                                 @Nullable Bundle savedInstanceState) {
            View view = inflater.inflate(R.layout.fragment_akun, container, false);

            SessionManager sessionManager = new SessionManager(getActivity());
            tvNamaUser = view.findViewById(R.id.tvNamaUser);
            tvEmailUser = view.findViewById(R.id.tvEmailUser);

            // Data dummy (bisa diganti dari session / SharedPreferences)
            tvNamaUser.setText(sessionManager.getNamaUser());
            tvEmailUser.setText(sessionManager.getEmailUser());

            // Intent ke fitur lain
            view.findViewById(R.id.menuProfilLengkap).setOnClickListener(v ->
                    startActivity(new Intent(getActivity(), UserProfil.class))
            );

            view.findViewById(R.id.menuTentang).setOnClickListener(v ->
                    startActivity(new Intent(getActivity(), TentangActivity.class))
            );

            view.findViewById(R.id.menuLogout).setOnClickListener(v -> {
                Toast.makeText(getActivity(), "Berhasil logout", Toast.LENGTH_SHORT).show();
                // Kosongkan session jika ada dan arahkan ke LoginActivity
                sessionManager.logout();
                startActivity(new Intent(getActivity(), LoginActivity.class));
                getActivity().finish();
            });

            return view;
        }
    }


