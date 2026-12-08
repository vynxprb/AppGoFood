/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package view;
import javax.swing.*;
import model.*;
/**
 *
 * @author vynnx
 */
public class FramePesan extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FramePesan.class.getName());

    /**
     * Creates new form FramePesan
     * 
     */
    private Restoran restoran;
    private ItemPesanan[] keranjang = new ItemPesanan[50];
    private int jumlahItem = 0;
    private JCheckBox[] daftarChkTopping;

    // Constructor default (untuk preview NetBeans)
    public FramePesan() {
        initComponents();
    }
    
    public FramePesan(Restoran restoran) {
        this(restoran, new ItemPesanan[50], 0, "");
    }

    // Constructor Overloading 1 (dari FrameUtama)
    public FramePesan(Restoran restoran, ItemPesanan[] keranjangLama, int jumlahItemLama) {
    this(restoran, keranjangLama, jumlahItemLama, "");
    }

    public FramePesan(Restoran restoran, ItemPesanan[] keranjangLama, int jumlahItemLama, String alamatLama) {
    initComponents();
    setResizable(false);
    setLocationRelativeTo(null);
    this.restoran = restoran;
    this.keranjang = keranjangLama;
    this.jumlahItem = jumlahItemLama;

    daftarChkTopping = new JCheckBox[] {
        chkTopping1, chkTopping2, chkTopping3,
        chkTopping4, chkTopping5, chkTopping6
    };

    txtAlamat.setText(alamatLama);
    muatMenuRestoran();
    pasangMenuKeranjang();
    perbaruiTampilanKeranjang();
    }
    
    


    private void pasangMenuKeranjang() {
        JMenuBar bar = new JMenuBar();
        JMenu menu = new JMenu("Keranjang");
        JMenuItem lihat = new JMenuItem("Lihat Keranjang");
        lihat.addActionListener(e -> JOptionPane.showMessageDialog(this,
                jumlahItem == 0 ? "Keranjang masih kosong." : txtKeranjang.getText(), "Keranjang GoFood Mini", JOptionPane.INFORMATION_MESSAGE));
        JMenuItem hapus = new JMenuItem("Hapus Item dari Keranjang");
        hapus.addActionListener(e -> hapusItemKeranjang());
        JMenuItem kosongkan = new JMenuItem("Kosongkan Keranjang");
        kosongkan.addActionListener(e -> btnClearActionPerformed(null));
        menu.add(lihat); menu.add(hapus); menu.add(kosongkan); bar.add(menu);
        JMenu pesanan = new JMenu("Pesanan Saya");
        JMenuItem riwayat = new JMenuItem("Riwayat Pesanan");
        riwayat.addActionListener(e -> new FrameRiwayat().setVisible(true));
        pesanan.add(riwayat); bar.add(pesanan);
        setJMenuBar(bar);
    }

    private void hapusItemKeranjang() {
        if (jumlahItem == 0) {
            JOptionPane.showMessageDialog(this, "Keranjang masih kosong.");
            return;
        }
        String[] opsi = new String[jumlahItem];
        for (int i = 0; i < jumlahItem; i++) opsi[i] = (i + 1) + ". " + keranjang[i].getRingkasan();
        String dipilih = (String) JOptionPane.showInputDialog(this, "Pilih item yang akan dihapus:",
                "Hapus Item", JOptionPane.QUESTION_MESSAGE, null, opsi, opsi[0]);
        if (dipilih == null) return;
        int idx = Integer.parseInt(dipilih.substring(0, dipilih.indexOf('.'))) - 1;
        for (int i = idx; i < jumlahItem - 1; i++) keranjang[i] = keranjang[i + 1];
        keranjang[--jumlahItem] = null;
        perbaruiTampilanKeranjang();
    }

    private void muatMenuRestoran() {
        lblNamaResto.setText(restoran.getNama());

        // 1. Makanan
        cmbMakanan.removeAllItems();
        cmbMakanan.addItem("-- Tidak Pilih Makanan --");
        Makanan[] mkn = restoran.getDaftarMakanan();
        for (int i = 0; i < mkn.length; i++) {
            cmbMakanan.addItem(String.format("%s - Rp%,d", mkn[i].getNama(), mkn[i].getHarga()));
        }

        // 2. Minuman
        cmbMinuman.removeAllItems();
        Minuman[] mnm = restoran.getDaftarMinuman();
        if (mnm.length == 0) {
            cmbMinuman.addItem("Tidak Tersedia");
            cmbMinuman.setEnabled(false);
        } else {
            cmbMinuman.setEnabled(true);
            cmbMinuman.addItem("-- Tidak Pilih Minuman --");
            for (int i = 0; i < mnm.length; i++) {
                String labelHarga = (mnm[i].getHarga() == 0) ? "Free" : String.format("Rp%,d", mnm[i].getHarga());
                cmbMinuman.addItem(mnm[i].getNama() + " - " + labelHarga);
            }
        }

        // 3. Bumbu (Free)
        cmbBumbu.removeAllItems();
        String[] bmb = restoran.getDaftarBumbu();
        if (bmb.length == 0) {
            cmbBumbu.addItem("Tidak Ada Pilihan Bumbu");
            cmbBumbu.setEnabled(false);
        } else {
            cmbBumbu.setEnabled(true);
            for (int i = 0; i < bmb.length; i++) {
                cmbBumbu.addItem(bmb[i] + " (Free)");
            }
        }

        // 4. Sambal (Free)
        cmbSambal.removeAllItems();
        String[] sml = restoran.getDaftarSambal();
        if (sml.length == 0) {
            cmbSambal.addItem("Tidak Ada Pilihan Sambal");
            cmbSambal.setEnabled(false);
        } else {
            cmbSambal.setEnabled(true);
            for (int i = 0; i < sml.length; i++) {
                cmbSambal.addItem(sml[i]);
            }
        }

        // 5. Varian Adonan (Khusus Martabak Nganenin)
        cmbAdonan.removeAllItems();
        Topping[] adn = restoran.getDaftarAdonan();
        if (adn.length == 0) {
            cmbAdonan.addItem("Tidak Ada Varian Adonan");
            cmbAdonan.setEnabled(false);
        } else {
            cmbAdonan.setEnabled(true);
            for (int i = 0; i < adn.length; i++) {
            String labelAdonan = (adn[i].getHarga() == 0)
                ? adn[i].getNama()
                : String.format("%s (+Rp%,d)", adn[i].getNama(), adn[i].getHarga());
            cmbAdonan.addItem(labelAdonan);
            }
        }

        // 6. Topping Berbayar (CheckBox Dinamis)
        Topping[] top = restoran.getDaftarTopping();
        for (int i = 0; i < daftarChkTopping.length; i++) {
            daftarChkTopping[i].setSelected(false);
            if (i < top.length) {
                daftarChkTopping[i].setVisible(true);
                daftarChkTopping[i].setText(String.format("%s (+Rp%,d)", top[i].getNama(), top[i].getHarga()));
            } else {
                daftarChkTopping[i].setVisible(false);
            }
            if (top.length == 0) {
            chkTopping1.setVisible(true);
            chkTopping1.setEnabled(false);
            chkTopping1.setText("Tidak ada topping");
            } else {
            chkTopping1.setEnabled(true);
            }
        }
        //pnlTopping.setVisible(top.length > 0);
    }

    private int hitungTotalKeranjang() {
        int total = 0;
        for (int i = 0; i < jumlahItem; i++) {
            total += keranjang[i].hitungSubtotal();
        }
        return total;
    }

    private void perbaruiTampilanKeranjang() {
        if (jumlahItem == 0) {
            txtKeranjang.setText("Keranjang masih kosong.");
            lblSubtotal.setText("Subtotal: Rp0");
            return;
        }
        String teks = "=== DAFTAR PESANAN ===\n";
        for (int i = 0; i < jumlahItem; i++) {
            teks += (i + 1) + ". " + keranjang[i].getRingkasan() + "\n";
        }
        txtKeranjang.setText(teks);
        lblSubtotal.setText(String.format("Subtotal: Rp%,d", hitungTotalKeranjang()));
    }
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        cmbMakanan = new javax.swing.JComboBox<>();
        cmbMinuman = new javax.swing.JComboBox<>();
        cmbBumbu = new javax.swing.JComboBox<>();
        cmbSambal = new javax.swing.JComboBox<>();
        cmbAdonan = new javax.swing.JComboBox<>();
        pnlTopping = new javax.swing.JPanel();
        chkTopping1 = new javax.swing.JCheckBox();
        chkTopping2 = new javax.swing.JCheckBox();
        chkTopping3 = new javax.swing.JCheckBox();
        chkTopping4 = new javax.swing.JCheckBox();
        chkTopping5 = new javax.swing.JCheckBox();
        chkTopping6 = new javax.swing.JCheckBox();
        txtJumlah = new javax.swing.JTextField();
        btnTambah = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtKeranjang = new javax.swing.JTextArea();
        lblSubtotal = new javax.swing.JLabel();
        btnKembali = new javax.swing.JButton();
        btnCheckout = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        lblNamaResto = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        txtAlamat = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(255, 255, 255));
        setResizable(false);

        cmbMakanan.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cmbMakanan.setPreferredSize(new java.awt.Dimension(220, 22));

        cmbMinuman.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cmbMinuman.setPreferredSize(new java.awt.Dimension(220, 22));

        cmbBumbu.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cmbBumbu.setPreferredSize(new java.awt.Dimension(220, 22));

        cmbSambal.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cmbSambal.setPreferredSize(new java.awt.Dimension(220, 22));

        cmbAdonan.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cmbAdonan.setPreferredSize(new java.awt.Dimension(220, 22));

        pnlTopping.setBackground(new java.awt.Color(255, 255, 255));
        pnlTopping.setBorder(javax.swing.BorderFactory.createTitledBorder("Tambahan Topping (Berbayar)"));
        pnlTopping.setPreferredSize(new java.awt.Dimension(200, 190));

        chkTopping1.setText("jCheckBox1");

        chkTopping2.setText("jCheckBox2");

        chkTopping3.setText("jCheckBox3");

        chkTopping4.setText("jCheckBox4");

        chkTopping5.setText("jCheckBox5");

        chkTopping6.setText("jCheckBox6");

        javax.swing.GroupLayout pnlToppingLayout = new javax.swing.GroupLayout(pnlTopping);
        pnlTopping.setLayout(pnlToppingLayout);
        pnlToppingLayout.setHorizontalGroup(
            pnlToppingLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlToppingLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlToppingLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(chkTopping1)
                    .addComponent(chkTopping2)
                    .addComponent(chkTopping3)
                    .addComponent(chkTopping4)
                    .addComponent(chkTopping5)
                    .addComponent(chkTopping6))
                .addContainerGap(91, Short.MAX_VALUE))
        );
        pnlToppingLayout.setVerticalGroup(
            pnlToppingLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlToppingLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(chkTopping1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(chkTopping2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(chkTopping3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(chkTopping4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(chkTopping5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(chkTopping6)
                .addContainerGap(11, Short.MAX_VALUE))
        );

        txtJumlah.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtJumlah.setText("1");

        btnTambah.setBackground(new java.awt.Color(0, 170, 19));
        btnTambah.setFont(new java.awt.Font("sansserif", 1, 13)); // NOI18N
        btnTambah.setForeground(new java.awt.Color(255, 255, 255));
        btnTambah.setText("Tambah ke Pesanan");
        btnTambah.addActionListener(this::btnTambahActionPerformed);

        btnClear.setBackground(new java.awt.Color(220, 53, 69));
        btnClear.setFont(new java.awt.Font("sansserif", 1, 13)); // NOI18N
        btnClear.setForeground(new java.awt.Color(255, 255, 255));
        btnClear.setText("Clear Pesanan");
        btnClear.addActionListener(this::btnClearActionPerformed);

        txtKeranjang.setEditable(false);
        txtKeranjang.setBackground(new java.awt.Color(255, 255, 255));
        txtKeranjang.setColumns(20);
        txtKeranjang.setFont(new java.awt.Font("Adwaita Mono", 0, 12)); // NOI18N
        txtKeranjang.setLineWrap(true);
        txtKeranjang.setRows(5);
        txtKeranjang.setWrapStyleWord(true);
        jScrollPane1.setViewportView(txtKeranjang);

        lblSubtotal.setFont(new java.awt.Font("sansserif", 1, 15)); // NOI18N
        lblSubtotal.setText("Subtotal: Rp0");

        btnKembali.setBackground(new java.awt.Color(225, 228, 232));
        btnKembali.setFont(new java.awt.Font("sansserif", 1, 13)); // NOI18N
        btnKembali.setText("Kembali");
        btnKembali.addActionListener(this::btnKembaliActionPerformed);

        btnCheckout.setBackground(new java.awt.Color(0, 170, 19));
        btnCheckout.setFont(new java.awt.Font("sansserif", 1, 13)); // NOI18N
        btnCheckout.setForeground(new java.awt.Color(255, 255, 255));
        btnCheckout.setText("Checkout / Lihat Struk");
        btnCheckout.addActionListener(this::btnCheckoutActionPerformed);

        jLabel1.setText("Makanan");

        jLabel2.setText("Minuman");

        jLabel3.setText("Bumbu");

        jLabel4.setText("Sambal");

        jLabel5.setText("Adonan");

        jLabel6.setText("Jumlah");

        jPanel1.setBackground(new java.awt.Color(0, 170, 19));
        jPanel1.setForeground(new java.awt.Color(255, 255, 255));

        lblNamaResto.setFont(new java.awt.Font("Inter Medium", 1, 18)); // NOI18N
        lblNamaResto.setForeground(new java.awt.Color(255, 255, 255));
        lblNamaResto.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblNamaResto.setText("NAMA RESTORAN");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblNamaResto, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(lblNamaResto, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(16, Short.MAX_VALUE))
        );

        jLabel7.setText("Alamat Pengiriman :");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblSubtotal)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel7)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(txtAlamat))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnKembali)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnCheckout))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(btnTambah)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(btnClear))
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel4)
                                            .addComponent(jLabel5)
                                            .addComponent(jLabel3)
                                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.TRAILING)
                                                .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.TRAILING)))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 58, Short.MAX_VALUE)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(cmbSambal, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(cmbAdonan, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(cmbMakanan, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(cmbMinuman, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(cmbBumbu, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(txtJumlah))))
                                .addGap(36, 36, 36)
                                .addComponent(pnlTopping, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                .addComponent(jLabel6)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.LEADING))
                        .addGap(34, 34, 34))))
        );

        layout.linkSize(javax.swing.SwingConstants.HORIZONTAL, new java.awt.Component[] {cmbAdonan, cmbBumbu, cmbMakanan, cmbMinuman, cmbSambal});

        layout.linkSize(javax.swing.SwingConstants.HORIZONTAL, new java.awt.Component[] {jLabel1, jLabel2, jLabel3, jLabel4, jLabel5, jLabel6});

        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnlTopping, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(cmbMakanan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel1))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(cmbMinuman, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel2))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(cmbBumbu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(cmbSambal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel4))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(cmbAdonan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel5))))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtJumlah, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnTambah)
                    .addComponent(btnClear))
                .addGap(12, 12, 12)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblSubtotal)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(txtAlamat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(28, 28, 28)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnCheckout)
                    .addComponent(btnKembali))
                .addContainerGap(24, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnTambahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTambahActionPerformed
        // TODO add your handling code here:
        int qty;
        try {
            qty = Integer.parseInt(txtJumlah.getText().trim());
          if (qty <= 0 || qty > 99) {
            JOptionPane.showMessageDialog(this, "Jumlah pesanan harus antara 1 sampai 99!", "Input Tidak Valid", JOptionPane.WARNING_MESSAGE);
            return;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Masukkan angka yang valid pada kolom jumlah!", "Error Input", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int idxMakanan = cmbMakanan.getSelectedIndex();
        int idxMinuman = cmbMinuman.getSelectedIndex();
        boolean pilihMakanan = (idxMakanan > 0);
        boolean pilihMinuman = (cmbMinuman.isEnabled() && idxMinuman > 0);

        if (!pilihMakanan && !pilihMinuman) {
            JOptionPane.showMessageDialog(this, "Pilih minimal satu makanan atau minuman!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (jumlahItem >= keranjang.length - 1) {
            JOptionPane.showMessageDialog(this, "Keranjang penuh (maksimal 50 item)!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Proses Makanan + Opsi Gratis & Berbayar
        if (pilihMakanan) {
            Makanan mkn = restoran.getDaftarMakanan()[idxMakanan - 1];
            String catatan = "";
            int tambahan = 0;

            if (cmbBumbu.isEnabled()) {
                catatan += cmbBumbu.getSelectedItem().toString() + ", ";
            }
            if (cmbSambal.isEnabled()) {
                catatan += cmbSambal.getSelectedItem().toString() + ", ";
            }
            if (cmbAdonan.isEnabled()) {
                Topping adonan = restoran.getDaftarAdonan()[cmbAdonan.getSelectedIndex()];
                catatan += "Adonan " + adonan.getNama() + ", ";
                tambahan += adonan.getHarga();
            }

            Topping[] top = restoran.getDaftarTopping();
            for (int i = 0; i < top.length; i++) {
                if (daftarChkTopping[i].isSelected()) {
                    catatan += top[i].getNama() + ", ";
                    tambahan += top[i].getHarga();
                }
            }

            if (catatan.endsWith(", ")) {
                catatan = catatan.substring(0, catatan.length() - 2);
            }
            if (catatan.isEmpty()) {
                catatan = "-";
            }

            keranjang[jumlahItem] = new ItemPesanan(mkn, qty, catatan, tambahan);
            jumlahItem++;
        }

        // Proses Minuman
        if (pilihMinuman) {
            Minuman mnm = restoran.getDaftarMinuman()[idxMinuman - 1];
            keranjang[jumlahItem] = new ItemPesanan(mnm, qty);
            jumlahItem++;
        }

        perbaruiTampilanKeranjang();
        txtJumlah.setText("1");
    }//GEN-LAST:event_btnTambahActionPerformed

    private void btnClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearActionPerformed
        // TODO add your handling code here:
        keranjang = new ItemPesanan[50];
        jumlahItem = 0;
        for (int i = 0; i < daftarChkTopping.length; i++) {
            daftarChkTopping[i].setSelected(false);
        }
        if (cmbMakanan.getItemCount() > 0) cmbMakanan.setSelectedIndex(0);
        if (cmbMinuman.isEnabled() && cmbMinuman.getItemCount() > 0) cmbMinuman.setSelectedIndex(0);
        txtJumlah.setText("1");
        perbaruiTampilanKeranjang();
    }//GEN-LAST:event_btnClearActionPerformed

    private void btnKembaliActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKembaliActionPerformed
        // TODO add your handling code here:
        new FrameUtama().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnKembaliActionPerformed

    private void btnCheckoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCheckoutActionPerformed
        // TODO add your handling code here:
    if (jumlahItem == 0) {
        JOptionPane.showMessageDialog(this, "Keranjang masih kosong!", "Peringatan", JOptionPane.WARNING_MESSAGE);
        return;
    }
    String alamat = txtAlamat.getText().trim();
    if (alamat.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Masukkan alamat pengiriman agar driver tahu lokasi Anda!", "Alamat Kosong", JOptionPane.WARNING_MESSAGE);
        txtAlamat.requestFocus();
        return;
    }
    FrameStruk fs = new FrameStruk(restoran, keranjang, jumlahItem, hitungTotalKeranjang(), alamat);
    fs.setVisible(true);
    this.dispose();
    }//GEN-LAST:event_btnCheckoutActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new FramePesan().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCheckout;
    private javax.swing.JButton btnClear;
    private javax.swing.JButton btnKembali;
    private javax.swing.JButton btnTambah;
    private javax.swing.JCheckBox chkTopping1;
    private javax.swing.JCheckBox chkTopping2;
    private javax.swing.JCheckBox chkTopping3;
    private javax.swing.JCheckBox chkTopping4;
    private javax.swing.JCheckBox chkTopping5;
    private javax.swing.JCheckBox chkTopping6;
    private javax.swing.JComboBox<String> cmbAdonan;
    private javax.swing.JComboBox<String> cmbBumbu;
    private javax.swing.JComboBox<String> cmbMakanan;
    private javax.swing.JComboBox<String> cmbMinuman;
    private javax.swing.JComboBox<String> cmbSambal;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblNamaResto;
    private javax.swing.JLabel lblSubtotal;
    private javax.swing.JPanel pnlTopping;
    private javax.swing.JTextField txtAlamat;
    private javax.swing.JTextField txtJumlah;
    private javax.swing.JTextArea txtKeranjang;
    // End of variables declaration//GEN-END:variables
}
