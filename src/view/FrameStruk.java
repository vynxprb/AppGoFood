/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package view;
import javax.swing.JOptionPane;
import model.*;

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

        tampilkanStruk();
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

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "QRIS", "Transfer Bank (VA)", "COD (Bayar di Tempat))" }));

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
        // TODO add your handling code here:
String metode = jComboBox1.getSelectedItem().toString();
        int totalBayar = subtotal + ONGKIR;
        String pesanAwal = "Konfirmasi pembayaran via " + metode
                + String.format(" (Rp%,d)?\n", totalBayar)
                + "Waktu konfirmasi tersisa: 30 detik";

        final JOptionPane pane = new JOptionPane(
                pesanAwal,
                JOptionPane.QUESTION_MESSAGE,
                JOptionPane.YES_NO_OPTION,
                null,
                new Object[] {"Lanjut Pesan", "Batalkan Pesanan"},
                "Lanjut Pesan"
        );
        final javax.swing.JDialog dialog = pane.createDialog(this, "Konfirmasi Pembayaran (30 Detik)");
        final int[] sisa = {30};

        javax.swing.Timer timer30 = new javax.swing.Timer(1000, new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                sisa[0]--;
                if (sisa[0] <= 0) {
                    ((javax.swing.Timer) e.getSource()).stop();
                    pane.setValue("Batalkan Pesanan");
                    dialog.dispose();
                } else {
                    pane.setMessage("Konfirmasi pembayaran via " + metode
                            + String.format(" (Rp%,d)?\n", totalBayar)
                            + "Waktu konfirmasi tersisa: " + sisa[0] + " detik");
                }
            }
        });

        timer30.start();
        dialog.setVisible(true);
        timer30.stop();

        Object pilihan = pane.getValue();
        if ("Lanjut Pesan".equals(pilihan)) {
            FrameDriver fd = new FrameDriver(restoran.getNama(), alamat, metode, totalBayar);
            fd.setVisible(true);
            this.dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Pesanan dibatalkan.", "Dibatalkan", JOptionPane.INFORMATION_MESSAGE);
        }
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
