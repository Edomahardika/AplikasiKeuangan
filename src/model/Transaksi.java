package model;

import java.io.Serializable;

public class Transaksi implements Serializable {
    private String tanggal;
    private String kategori;
    private double nominal;
    private String catatan;

    public Transaksi(String tanggal, String kategori, double nominal, String catatan) {
        this.tanggal = tanggal;
        this.kategori = kategori;
        this.nominal = nominal;
        this.catatan = catatan;
    }

    public String getTanggal() { return tanggal; }
    public String getKategori() { return kategori; }
    public double getNominal() { return nominal; }
    public String getCatatan() { return catatan; }

    public void setTanggal(String tanggal) { this.tanggal = tanggal; }
    public void setKategori(String kategori) { this.kategori = kategori; }
    public void setNominal(double nominal) { this.nominal = nominal; }
    public void setCatatan(String catatan) { this.catatan = catatan; }

    @Override
    public String toString() {
        return tanggal + " | " + kategori + " | Rp " + nominal;
    }
}
