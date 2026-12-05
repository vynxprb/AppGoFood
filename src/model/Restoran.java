/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package model;

/**
 *
 * @author vynnx
 */

public class Restoran {
    private String nama;
    private String deskripsi;
    private Makanan[] daftarMakanan;
    private Minuman[] daftarMinuman;
    private String[] daftarBumbu;
    private String[] daftarSambal;
    private Topping[] daftarAdonan;
    private Topping[] daftarTopping;

    public Restoran(String nama, String deskripsi,
                    Makanan[] daftarMakanan, Minuman[] daftarMinuman,
                    String[] daftarBumbu, String[] daftarSambal,
                    Topping[] daftarAdonan, Topping[] daftarTopping) {
        this.nama = nama;
        this.deskripsi = deskripsi;
        this.daftarMakanan = daftarMakanan;
        this.daftarMinuman = daftarMinuman;
        this.daftarBumbu = daftarBumbu;
        this.daftarSambal = daftarSambal;
        this.daftarAdonan = daftarAdonan;
        this.daftarTopping = daftarTopping;
    }

    public String getNama() { return nama; }
    public String getDeskripsi() { return deskripsi; }
    public Makanan[] getDaftarMakanan() { return daftarMakanan; }
    public Minuman[] getDaftarMinuman() { return daftarMinuman; }
    public String[] getDaftarBumbu() { return daftarBumbu; }
    public String[] getDaftarSambal() { return daftarSambal; }
    public Topping[] getDaftarAdonan() { return daftarAdonan; }
    public Topping[] getDaftarTopping() { return daftarTopping; }
}
