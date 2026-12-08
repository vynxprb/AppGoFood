/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package view;
import javax.swing.JOptionPane;
import javax.swing.*;
import java.awt.*;
import model.*;
import appgofood.AppData;

/**
 *
 * @author vynnx
 */
public class FrameStruk extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrameStruk.class.getName());

    private Restoran restoran;
    private ItemPesanan[] keranjang;
    private int jumlahItem;
    private int subtotal;
    private String alamat;
    private final int ONGKIR = 5000;

    public FrameStruk() {
        initComponents();
    }

    public FrameStruk(Restoran restoran, ItemPesanan[] keranjang, int jumlahItem, int subtotal, String alamat) {
        initComponents();
        setResizable(false);
        setLocationRelativeTo(null);
        ((javax.swing.JComponent) getContentPane()).setOpaque(true);
        getContentPane().setBackground(java.awt.Color.WHITE);
        txtStruk.setFont(new java.awt.Font(java.awt.Font.MONOSPACED, java.awt.Font.PLAIN, 12));
        txtStruk.setLineWrap(true);
        txtStruk.setWrapStyleWord(true);
        txtStruk.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 12, 10, 12));

        this.restoran = restoran;
        this.keranjang = keranjang;
        this.jumlahItem = jumlahItem;
        this.subtotal = subtotal;
        this.alamat = alamat;

        jComboBox1.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tampilkanStruk();
            }
        });

        setJMenuBar(buatMenuPembayaran());
        tampilkanStruk();
    }

    private JMenuBar buatMenuPembayaran() {
        JMenuBar bar = new JMenuBar();
        JMenu menu = new JMenu("GoPay");
        JMenuItem saldo = new JMenuItem("Lihat Saldo");
        saldo.addActionListener(e -> JOptionPane.showMessageDialog(this,
                "Saldo GoPay Mini: Rp" + String.format("%,d", AppData.getSaldo()), "Saldo GoPay", JOptionPane.INFORMATION_MESSAGE));
        JMenuItem topup = new JMenuItem("Top Up Saldo");
        topup.addActionListener(e -> topUpGoPay());
        menu.add(saldo); menu.add(topup); bar.add(menu);
        return bar;
    }

    private void topUpGoPay() {
        Integer[] pilihan = {50000, 100000, 150000, 200000, 250000, 300000};
        Object dipilih = JOptionPane.showInputDialog(this,
                "Pilih nominal top up:\nSaldo saat ini: Rp" + String.format("%,d", AppData.getSaldo()),
                "Top Up GoPay Mini", JOptionPane.QUESTION_MESSAGE, null, pilihan, pilihan[0]);
        if (dipilih instanceof Integer) {
            int nominal = (Integer) dipilih;
            if (AppData.topUp(nominal)) {
                JOptionPane.showMessageDialog(this, "Top up berhasil!\nSaldo sekarang: Rp" + String.format("%,d", AppData.getSaldo()));
                tampilkanStruk();
            } else JOptionPane.showMessageDialog(this, "Top up gagal disimpan.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void tampilkanQR() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        panel.setBackground(Color.WHITE);
        JLabel info = new JLabel("QR PEMBAYARAN DEMO - BUKAN QRIS AKTIF", SwingConstants.CENTER);
        info.setForeground(new Color(180, 40, 40));
        info.setFont(new Font("SansSerif", Font.BOLD, 12));
        JLabel total = new JLabel("Total: Rp" + String.format("%,d", subtotal + ONGKIR), SwingConstants.CENTER);
        total.setFont(new Font("SansSerif", Font.BOLD, 16));
        panel.add(info, BorderLayout.NORTH);
        panel.add(new PanelQRDemo(), BorderLayout.CENTER);
        panel.add(total, BorderLayout.SOUTH);
        JOptionPane.showMessageDialog(this, panel, "Pembayaran QRIS (Simulasi)", JOptionPane.PLAIN_MESSAGE);
    }

    private boolean konfirmasiDenganTimer(String metode, int totalBayar) {
        final JDialog dialog = new JDialog(this, "Konfirmasi Pesanan", true);
        dialog.setLayout(new BorderLayout(12, 12));
        JLabel pesan = new JLabel("Konfirmasi pembayaran " + metode + " - Rp" + String.format("%,d", totalBayar), SwingConstants.CENTER);
        JLabel jam = new JLabel("00:30", SwingConstants.CENTER);
        jam.setFont(new Font("SansSerif", Font.BOLD, 32));
        jam.setForeground(new Color(0, 150, 20));
        JLabel keterangan = new JLabel("Selesaikan konfirmasi sebelum waktu habis", SwingConstants.CENTER);
        JPanel tengah = new JPanel(new GridLayout(3, 1, 4, 4));
        tengah.setBorder(BorderFactory.createEmptyBorder(15, 20, 10, 20));
        tengah.add(pesan); tengah.add(jam); tengah.add(keterangan);
        JButton ya = new JButton("Konfirmasi Pesanan");
        JButton tidak = new JButton("Batalkan");
        ya.setBackground(new Color(0, 170, 19)); ya.setForeground(Color.WHITE);
        JPanel tombol = new JPanel(); tombol.add(ya); tombol.add(tidak);
        final boolean[] hasil = {false};
        ya.addActionListener(e -> { hasil[0] = true; dialog.dispose(); });
        tidak.addActionListener(e -> dialog.dispose());
        dialog.add(tengah, BorderLayout.CENTER); dialog.add(tombol, BorderLayout.SOUTH);
        final int[] sisa = {30};
        javax.swing.Timer timer = new javax.swing.Timer(1000, e -> {
            sisa[0]--;
            jam.setText(String.format("00:%02d", Math.max(0, sisa[0])));
            if (sisa[0] <= 0) { ((javax.swing.Timer)e.getSource()).stop(); dialog.dispose(); }
        });
        dialog.setSize(430, 230); dialog.setLocationRelativeTo(this);
        dialog.addWindowListener(new java.awt.event.WindowAdapter() { public void windowClosed(java.awt.event.WindowEvent e) { timer.stop(); } });
        timer.start(); dialog.setVisible(true); timer.stop();
        return hasil[0];
    }

    private void tampilkanStruk() {
        String metode = (jComboBox1.getSelectedItem() != null)
                ? jComboBox1.getSelectedItem().toString()
                : "QRIS";

        String struk = "";
        struk += "==================================================\n";
        struk += "              RINCIAN PEMBAYARAN GOFOOD           \n";
        struk += "Outlet : " + restoran.getNama() + "\n";
        struk += "Alamat : " + alamat + "\n";
        struk += "Bayar  : " + metode + "\n";
        if ("GoPay".equals(metode)) struk += "Saldo  : Rp" + String.format("%,d", AppData.getSaldo()) + "\n";
        struk += "==================================================\n";

        for (int i = 0; i < jumlahItem; i++) {
            struk += (i + 1) + ". " + keranjang[i].getRingkasan() + "\n";
        }

        int totalBayar = subtotal + ONGKIR;
        struk += "--------------------------------------------------\n";
        struk += String.format("%-35s : Rp%,d\n", "Subtotal Pesanan", subtotal);
        struk += String.format("%-35s : Rp%,d\n", "Ongkos Kirim", ONGKIR);
        struk += "==================================================\n";
        struk += String.format("%-35s : Rp%,d\n", "TOTAL BAYAR", totalBayar);
        struk += "==================================================";

        txtStruk.setText(struk);
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        txtStruk = new javax.swing.JTextArea();
        btnKembali = new javax.swing.JButton();
        btnSelesai = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jComboBox1 = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(255, 255, 255));
        setResizable(false);

        txtStruk.setEditable(false);
        txtStruk.setBackground(new java.awt.Color(255, 255, 255));
        txtStruk.setColumns(20);
        txtStruk.setFont(new java.awt.Font("sansserif", 0, 12)); // NOI18N
        txtStruk.setLineWrap(true);
        txtStruk.setRows(5);
        txtStruk.setWrapStyleWord(true);
        jScrollPane1.setViewportView(txtStruk);

        btnKembali.setBackground(new java.awt.Color(225, 228, 232));
        btnKembali.setFont(new java.awt.Font("sansserif", 1, 13)); // NOI18N
        btnKembali.setForeground(new java.awt.Color(33, 37, 41));
        btnKembali.setText("Kembali");
        btnKembali.addActionListener(this::btnKembaliActionPerformed);

        btnSelesai.setBackground(new java.awt.Color(0, 170, 19));
        btnSelesai.setFont(new java.awt.Font("sansserif", 1, 13)); // NOI18N
        btnSelesai.setForeground(new java.awt.Color(255, 255, 255));
        btnSelesai.setText("Konfirmasi Pembayaran");
        btnSelesai.addActionListener(this::btnSelesaiActionPerformed);

        jPanel1.setBackground(new java.awt.Color(0, 170, 19));

        jLabel1.setFont(new java.awt.Font("sansserif", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("STRUK PEMESANAN GOFOOD");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(122, 122, 122)
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(17, Short.MAX_VALUE)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14))
        );

        jLabel2.setText("Metode Pembayaran :");

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "QRIS", "GoPay", "Transfer Bank (VA)", "COD (Bayar di Tempat)" }));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(31, 31, 31)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, 345, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(btnKembali)
                            .addGap(210, 210, 210)
                            .addComponent(btnSelesai))
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 476, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(34, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(32, 32, 32)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 265, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(31, 31, 31)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnKembali)
                    .addComponent(btnSelesai))
                .addContainerGap(38, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnKembaliActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKembaliActionPerformed
        // TODO add your handling code here:
        FramePesan fp = new FramePesan(restoran, keranjang, jumlahItem, alamat);
        fp.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnKembaliActionPerformed

    private void btnSelesaiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSelesaiActionPerformed
        String metode = jComboBox1.getSelectedItem().toString();
        int totalBayar = subtotal + ONGKIR;

        if ("QRIS".equals(metode)) {
            tampilkanQR();
            int lanjut = JOptionPane.showConfirmDialog(this,
                    "Apakah pembayaran QRIS demo sudah diselesaikan?", "Verifikasi Pembayaran",
                    JOptionPane.YES_NO_OPTION);
            if (lanjut != JOptionPane.YES_OPTION) return;
        }
        if ("GoPay".equals(metode) && AppData.getSaldo() < totalBayar) {
            int topup = JOptionPane.showConfirmDialog(this,
                    "Saldo GoPay tidak cukup. Top up sekarang?", "Saldo Tidak Cukup", JOptionPane.YES_NO_OPTION);
            if (topup == JOptionPane.YES_OPTION) topUpGoPay();
            if (AppData.getSaldo() < totalBayar) return;
        }

        if (!konfirmasiDenganTimer(metode, totalBayar)) {
            JOptionPane.showMessageDialog(this, "Konfirmasi habis waktu atau dibatalkan. Pesanan belum diproses.",
                    "Konfirmasi Gagal", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if ("GoPay".equals(metode) && !AppData.bayarGoPay(totalBayar)) {
            JOptionPane.showMessageDialog(this, "Pembayaran GoPay gagal karena saldo tidak mencukupi.");
            return;
        }

        StringBuilder rincian = new StringBuilder();
        for (int i = 0; i < jumlahItem; i++) rincian.append("- ").append(keranjang[i].getRingkasan()).append("\n");
        AppData.simpanRiwayat(restoran.getNama(), alamat, metode, totalBayar, rincian.toString(), "Diproses");
        if ("GoPay".equals(metode)) {
            JOptionPane.showMessageDialog(this, "Pembayaran berhasil. Sisa saldo GoPay: Rp" + String.format("%,d", AppData.getSaldo()));
        }
        FrameDriver fd = new FrameDriver(restoran.getNama(), alamat, metode, totalBayar);
        fd.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnSelesaiActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new FrameStruk().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnKembali;
    private javax.swing.JButton btnSelesai;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextArea txtStruk;
    // End of variables declaration//GEN-END:variables
}
