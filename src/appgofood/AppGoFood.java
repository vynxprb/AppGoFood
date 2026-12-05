/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package appgofood;

/**
 *
 * @author vynnx
 */
public class AppGoFood {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        try {
            javax.swing.UIManager.LookAndFeelInfo[] daftarTema = javax.swing.UIManager.getInstalledLookAndFeels();
            for (int i = 0; i < daftarTema.length; i++) {
                if ("Nimbus".equals(daftarTema[i].getName())) {
                    javax.swing.UIManager.setLookAndFeel(daftarTema[i].getClassName());
                    break;
                }
            }
        } catch (Exception ex) {
            // Lanjut dengan tema default jika gagal
        }

        new view.FrameUtama().setVisible(true);
    }
}
    

