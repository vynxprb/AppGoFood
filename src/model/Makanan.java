/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package model;

/**
 *
 * @author vynnx
 */
public class Makanan extends MenuItem {
    private String kategori;

    public Makanan(String nama, int harga) {
        super(nama, harga);
        this.kategori = "Makanan";
    }

    public Makanan(String nama, int harga, String kategori) {
        super(nama, harga);
        this.kategori = kategori;
    }

    public String getKategori() {
        return kategori;
    }
}