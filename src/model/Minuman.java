/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package model;

/**
 *
 * @author vynnx
 */
public class Minuman extends MenuItem {
    private String ukuran;

    public Minuman(String nama, int harga) {
        super(nama, harga);
        this.ukuran = "Reguler";
    }

    public Minuman(String nama, int harga, String ukuran) {
        super(nama, harga);
        this.ukuran = ukuran;
    }

    public String getUkuran() {
        return ukuran;
    }
}
