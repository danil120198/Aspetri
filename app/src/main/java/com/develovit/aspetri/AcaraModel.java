package com.develovit.aspetri;

public class AcaraModel {

    private String namaEvent;
    private String deskripsi;
    private String tanggal;
    private String lokasi;
    private String status;

    public AcaraModel(String namaEvent, String deskripsi,
                      String tanggal, String lokasi, String status) {
        this.namaEvent = namaEvent;
        this.deskripsi = deskripsi;
        this.tanggal = tanggal;
        this.lokasi = lokasi;
        this.status = status;
    }

    public String getNamaEvent() {
        return namaEvent;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public String getTanggal() {
        return tanggal;
    }

    public String getLokasi() {
        return lokasi;
    }

    public String getStatus() {
        return status;
    }
}