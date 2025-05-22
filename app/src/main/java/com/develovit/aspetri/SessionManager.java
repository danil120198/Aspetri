package com.develovit.aspetri;

import android.content.Context;
import android.content.SharedPreferences;

public class SessionManager {
    private static final String PREF_NAME = "login_pref";
    private static final String IS_LOGIN = "is_login";
    private static final String KEY_ID_ANGGOTA = "id_anggota";
    private static final String KEY_NAMA_USER = "nama";
    private static final String KEY_EMAIL_USER = "email";
    private static final String KEY_NO_HP = "no_hp";
    private static final String KEY_ALAMAT = "alamat";
    private static final String KEY_JENJANG_ANGGOTA = "jenjang_anggota";
    private static final String KEY_TEMPAT_PRAKTEK = "tempat_praktek";
    private static final String KEY_NO_STPT = "no_stpt";
    private static final String KEY_KETERANGAN = "keterangan";
    private static final String KEY_ROLE = "role";
    private static final String KEY_TANGGAL_BERGABUNG = "tanggal_bergabung";
    private static final String KEY_ID_DAERAH = "id_daerah";

    SharedPreferences pref;
    SharedPreferences.Editor editor;
    Context context;

    public SessionManager(Context context) {
        this.context = context;
        pref = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        editor = pref.edit();
    }

    public void createSession(String idAnggota, String namaUser, String emailUser, String noHp, String alamat, String jenjangAnggota, String tempatPraktek, String noStpt, String keterangan, String role, String tanggalBergabung, String idDaerah) {
        editor.putBoolean(IS_LOGIN, true);
        editor.putString(KEY_ID_ANGGOTA, idAnggota);
        editor.putString(KEY_NAMA_USER, namaUser);
        editor.putString(KEY_EMAIL_USER, emailUser);
        editor.putString(KEY_NO_HP, noHp);
        editor.putString(KEY_ALAMAT, alamat);
        editor.putString(KEY_JENJANG_ANGGOTA, jenjangAnggota);
        editor.putString(KEY_TEMPAT_PRAKTEK, tempatPraktek);
        editor.putString(KEY_NO_STPT, noStpt);
        editor.putString(KEY_KETERANGAN, keterangan);
        editor.putString(KEY_ROLE, role);
        editor.putString(KEY_TANGGAL_BERGABUNG, tanggalBergabung);
        editor.putString(KEY_ID_DAERAH, idDaerah);
        editor.apply();
    }

    public boolean isLoggedIn() {
        return pref.getBoolean(IS_LOGIN, false);
    }

    public void logout() {
        editor.clear().apply();
    }

    public String getIdAnggota() { return pref.getString(KEY_ID_ANGGOTA, null); }
    public String getNamaUser() { return pref.getString(KEY_NAMA_USER, null); }
    public String getEmailUser() { return pref.getString(KEY_EMAIL_USER, null); }
    public String getNoHp() { return pref.getString(KEY_NO_HP, null); }
    public String getAlamat() { return pref.getString(KEY_ALAMAT, null); }
    public String getJenjangAnggota() { return pref.getString(KEY_JENJANG_ANGGOTA, null); }
    public String getTempatPraktek() { return pref.getString(KEY_TEMPAT_PRAKTEK, null); }
    public String getNoStpt() { return pref.getString(KEY_NO_STPT, null); }
    public String getKeterangan() { return pref.getString(KEY_KETERANGAN, null); }
    public String getRole() { return pref.getString(KEY_ROLE, null); }
    public String getTanggalBergabung() { return pref.getString(KEY_TANGGAL_BERGABUNG, null); }
    public String getIdDaerah() { return pref.getString(KEY_ID_DAERAH, null); }
}