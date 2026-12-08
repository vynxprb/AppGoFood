package view;

import javax.swing.*;
import java.awt.*;
import appgofood.AppData;

public class FrameRiwayat extends JFrame {
    public FrameRiwayat() {
        setTitle("GoFood Mini - Riwayat Pesanan");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(620, 520);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.WHITE);
        JLabel judul = new JLabel("RIWAYAT PESANAN GOFOOD MINI", SwingConstants.CENTER);
        judul.setOpaque(true);
        judul.setBackground(new Color(0, 170, 19));
        judul.setForeground(Color.WHITE);
        judul.setFont(new Font("SansSerif", Font.BOLD, 18));
        judul.setBorder(BorderFactory.createEmptyBorder(14, 8, 14, 8));
        JTextArea area = new JTextArea(AppData.bacaRiwayat());
        area.setEditable(false);
        area.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        area.setMargin(new Insets(12, 12, 12, 12));
        JButton tutup = new JButton("Tutup");
        tutup.addActionListener(e -> dispose());
        JPanel bawah = new JPanel();
        bawah.setBackground(Color.WHITE);
        bawah.add(tutup);
        add(judul, BorderLayout.NORTH);
        add(new JScrollPane(area), BorderLayout.CENTER);
        add(bawah, BorderLayout.SOUTH);
    }
}
