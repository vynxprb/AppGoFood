/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package model;

/**
 *
 * @author vynnx
 */

public class DataRestoran {

    public static Restoran[] getSemuaRestoran() {
        Restoran[] list = new Restoran[7];

        // 1. Geprek Maszeh
        list[0] = new Restoran(
            "Geprek Maszeh",
            "Paket ayam geprek hemat & jumbo (free es teh/sirup sesuai paket) dengan pilihan bumbu & sambal.",
            new Makanan[] {
                new Makanan("Panas Hemat (free es teh/sirup uk. kecil)", 11000),
                new Makanan("Panas Pas (free es teh/sirup uk. kecil)", 13000),
                new Makanan("Panas Jumbo (free es teh/sirup uk. kecil)", 15000),
                new Makanan("Pakmin Hemat (free es teh/sirup uk. jumbo)", 13000),
                new Makanan("Pakmin Pas (free es teh/sirup uk. jumbo)", 15000),
                new Makanan("Pakmin Jumbo (free es teh/sirup uk. jumbo)", 17000)
            },
            new Minuman[] {
                new Minuman("Es Teh (uk. jumbo)", 3000, "Jumbo"),
                new Minuman("Es Sirup (uk. jumbo)", 3000, "Jumbo")
            },
            new String[] { "Bumbu Rendang", "Bumbu Bebek" },
            new String[] { "Sambal Bawang", "Sambal Cabe Ijo" },
            new Topping[0],
            new Topping[0]
        );

        // 2. Mie Nusantara
        list[1] = new Restoran(
            "Mie Nusantara",
            "Aneka mie ayam autentik dengan minuman teh dan jeruk segar.",
            new Makanan[] {
                new Makanan("Mie Ayam", 12000),
                new Makanan("Mie Ayam Bakso", 15000),
                new Makanan("Mie Ayam Jamur", 15000)
            },
            new Minuman[] {
                new Minuman("Es Teh", 3000),
                new Minuman("Teh Hangat", 3000),
                new Minuman("Es Jeruk", 5000),
                new Minuman("Jeruk Hangat", 5000)
            },
            new String[0],
            new String[0],
            new Topping[0],
            new Topping[0]
        );

        // 3. Ayam Malay
        list[2] = new Restoran(
            "Ayam Malay",
            "Ayam goreng bumbu khas Malay (pilihan ayam saja atau plus nasi) dengan sambal gratis.",
            new Makanan[] {
                new Makanan("Ayam Malay (Ayam saja)", 8000),
                new Makanan("Ayam Malay (Ayam + Nasi)", 12000)
            },
            new Minuman[0],
            new String[0],
            new String[] { "Sambal Malay (Free)", "Tanpa Sambal" },
            new Topping[0],
            new Topping[0]
        );

        // 4. Cibus
        list[3] = new Restoran(
            "Cibus",
            "Spesialis geprek kekinian dan aneka oseng daging, paru, tongkol, serta cumi.",
            new Makanan[] {
                new Makanan("Geprek Ayam (Ori)", 13000),
                new Makanan("Geprek Ayam Bakar", 15000),
                new Makanan("Geprek Ayam Mozarella", 15000),
                new Makanan("Oseng Daging Sapi", 18000),
                new Makanan("Oseng Paru Sapi", 15000),
                new Makanan("Oseng Daging Ayam", 15000),
                new Makanan("Oseng Ikan Tongkol", 16000),
                new Makanan("Oseng Cumi", 15000)
            },
            new Minuman[0],
            new String[0],
            new String[0],
            new Topping[0],
            new Topping[0]
        );

        // 5. Ayam Geprek Gokil
        list[4] = new Restoran(
            "Ayam Geprek Gokil",
            "Geprek pedas dengan 5 pilihan sambal gratis, topping telur/nugget/sosis, dan minuman segar.",
            new Makanan[] {
                new Makanan("Nasi Ayam Geprek", 13000),
                new Makanan("Nasgor Ayam Geprek", 17000),
                new Makanan("Mie Ayam Geprek", 14000),
                new Makanan("Nasi Jamur Geprek", 12000)
            },
            new Minuman[] {
                new Minuman("Air Mineral 150ml", 4000),
                new Minuman("Es Teh", 3000),
                new Minuman("Es Coklat", 5000),
                new Minuman("Joshua", 5000),
                new Minuman("Good Day", 5000)
            },
            new String[0],
            new String[] { "Sambel Gokil", "Sambal Bawang", "Saos Sadis", "Sambal Ijo", "Saos Keju" },
            new Topping[0],
            new Topping[] {
                new Topping("Telur Dadar", 4000),
                new Topping("Nugget", 1000),
                new Topping("Sosis", 2000)
            }
        );

        // 6. Martabak Nganenin
        list[5] = new Restoran(
            "Martabak Nganenin",
            "Martabak manis dengan pilihan varian adonan dan aneka topping berbayar.",
            new Makanan[] {
                new Makanan("Cokelat Pisang", 15000, "Martabak"),
                new Makanan("Cokelat Kacang", 15000, "Martabak"),
                new Makanan("Cokelat Keju", 15000, "Martabak"),
                new Makanan("Vanilla Oreo", 17000, "Martabak"),
                new Makanan("Blueberry Double Keju", 18000, "Martabak"),
                new Makanan("Oreo Cheese Cream", 19000, "Martabak"),
                new Makanan("Pisang", 12000, "Martabak"),
                new Makanan("Pisang Keju", 13000, "Martabak"),
                new Makanan("Pisang Milo", 14000, "Martabak"),
                new Makanan("Pisang Cokelat Keju", 17000, "Martabak"),
                new Makanan("Kacang Milo", 14000, "Martabak"),
                new Makanan("Keju Milo", 16000, "Martabak")
            },
            new Minuman[0],
            new String[0],
            new String[0],
            new Topping[] {
                new Topping("Original (Free)", 0),
                new Topping("Pandan (Free)", 0),
                new Topping("Green Tea", 2000),
                new Topping("Black Forest", 2000),
                new Topping("Red Velvet", 2000)
            },
            new Topping[] {
                new Topping("Kacang", 2000),
                new Topping("Wijen", 2000),
                new Topping("Cokelat", 3000),
                new Topping("Keju", 2000),
                new Topping("Pisang", 2000),
                new Topping("Kismis", 2000)
            }
        );

        // 7. Nasi Goreng Jawa
        list[6] = new Restoran(
            "Nasi Goreng Jawa",
            "Masakan Jawa khas (Nasi/Mie Goreng/Mawut) dengan tambahan telur/tetelan dan es degan.",
            new Makanan[] {
                new Makanan("Nasi Goreng Jawa", 15000),
                new Makanan("Mie Goreng Jawa", 15000),
                new Makanan("Nasi Mawut Jawa", 16000),
                new Makanan("Nasi Goreng Kecap Jawa", 15000)
            },
            new Minuman[] {
                new Minuman("Es Teh", 4000),
                new Minuman("Es Degan", 5000),
                new Minuman("Air Putih (Free)", 0)
            },
            new String[0],
            new String[0],
            new Topping[0],
            new Topping[] {
                new Topping("Telur", 4000),
                new Topping("Tetelan Ayam", 3000)
            }
        );

        return list;
    }
}