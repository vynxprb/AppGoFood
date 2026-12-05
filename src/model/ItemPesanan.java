/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package model;

/**
 *
 * @author vynnx
 */

public class ItemPesanan implements IHitungHarga {
    private MenuItem item;
    private int jumlah;
    private String catatanOpsi;
    private int biayaTambahan;

    // Constructor Overloading 1 (tanpa opsi tambahan)
    public ItemPesanan(MenuItem item, int jumlah) {
        this(item, jumlah, "-", 0);
    }

    // Constructor Overloading 2 (dengan opsi gratis/berbayar)
    public ItemPesanan(MenuItem item, int jumlah, String catatanOpsi, int biayaTambahan) {
        this.item = item;
        this.jumlah = jumlah;
        this.catatanOpsi = catatanOpsi;
        this.biayaTambahan = biayaTambahan;
    }

    public MenuItem getItem() {
        return item;
    }

    public int getJumlah() {
        return jumlah;
    }

    public String getCatatanOpsi() {
        return catatanOpsi;
    }

    public int getBiayaTambahan() {
        return biayaTambahan;
    }

    @Override
    public int hitungSubtotal() {
        return (item.getHarga() + biayaTambahan) * jumlah;
    }

    @Override
    public String getRingkasan() {
        String teks = String.format("%-32s x%-2d = Rp%,d",
                item.getNama(), jumlah, hitungSubtotal());
        if (!catatanOpsi.equals("-") && !catatanOpsi.isEmpty()) {
            teks += "\n   Opsi: " + catatanOpsi;
            if (biayaTambahan > 0) {
                teks += String.format(" (+Rp%,d/porsi)", biayaTambahan);
            }
        }
        return teks;
    }
}