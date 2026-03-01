package com.develovit.aspetri;

public class ArtikelModel {

    private String judul;
    private String isi;
    private String tanggal;
    private String penulis;

    public ArtikelModel(String judul, String isi, String tanggal, String penulis) {
        this.judul = judul;
        this.isi = isi;
        this.tanggal = tanggal;
        this.penulis = penulis;
    }

    public String getJudul() {
        return judul;
    }

    public String getIsi() {
        return isi;
    }

    public String getTanggal() {
        return tanggal;
    }

    public String getPenulis() {
        return penulis;
    }
}