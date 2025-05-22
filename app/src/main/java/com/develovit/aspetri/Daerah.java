package com.develovit.aspetri;

public class Daerah {
    private String idDaerah;
    private String namaDaerah;

    public Daerah(String idDaerah, String namaDaerah) {
        this.idDaerah = idDaerah;
        this.namaDaerah = namaDaerah;
    }

    public String getIdDaerah() {
        return idDaerah;
    }

    public String getNamaDaerah() {
        return namaDaerah;
    }

    @Override
    public String toString() {
        return namaDaerah; // supaya Spinner otomatis nampilin namaDaerah
    }
}

