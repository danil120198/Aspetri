package com.develovit.aspetri;

public class ArtikelModel {
    private String judul, tanggal;

    public ArtikelModel(String judul, String tanggal) {
        this.judul = judul;
        this.tanggal = tanggal;
    }

    public String getJudul() {
        return judul;
    }

    public String getTanggal() {
        return tanggal;
    }
}

