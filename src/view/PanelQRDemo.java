package view;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.util.Base64;
import javax.imageio.ImageIO;

/** QR demo yang dapat dipindai untuk membaca teks demo, bukan QRIS pembayaran aktif. */
public class PanelQRDemo extends JPanel {
    private BufferedImage gambar;
    private static final String QR_DATA = "iVBORw0KGgoAAAANSUhEUgAAAXIAAAFyAQAAAADAX2ykAAACgUlEQVR4nO2aQW7jMAxF3x8byFIBeoAexb5ZrmYdpQcoYC0DyOAsJLlpBp2iGMetB9QmdvwWHyC+RJGU8ZUVf30JB+edd9555513/iNedfUQJWlkkUZAY2rfxh31OL8V35efYQJIT2gwIKozxfNrD3QZAO2jx/nH8Kk5NEqCcJVN6WQ2AcXY++px/kH8MAPD3Jku86Lv1+P8P/H93btB7jVMSw8h33/9efqd//tqEQwGJID0VEoeFtXVpx31OP8QPkqSzqAR0JhOpssMGllK+ryvHuc34ot/bxwanzPAIuLzVdXY++lxflseMzNjMDOzuWtP5b8M0JUkuvw5/TT9zn+yWjgzDJaxKZhBsNW2ndWc2uN7QL75kq75d66GZZjXryG7f4/J1/2ZtwiGDIS6XbfX7P49Mm8TnWlMPbrMnQGLNIarIPUUY++px/mt+JI/C/ps8fkqiyrptAk6E+G1lTt20eP8tnzLn2dKVfLu1C1IOZ19fz4gv8bS7q9G9WCmbc1+/h6RX8PY1vD+Ekyo0Xf/HpJ/Z9NQCxqsVY2aSZvH96D8jX/rrbdVOuomXezs99+D8jf51R9FrPXoZT2dPb4H49f+YO4FYPH8ioYXYdD6+2V6Zxc9zm/Lr/2j6lXByUpY49iZhglEesq2jx7nH8G/zU/axKLaXwgZSD21U7ijHuc35suFaK5PkHp0eelpOXVt/P9Y/c5/wq/zk8WwZ6pryzglXn/+n3ibWGQT69XoRarX4UPod/5jPp4XlXJ0WelkbWbnW/Q4vwkfrHX1zYx47ozh5vz1/fmg/Pv6c5vfMGtd/bVw6fWrQ/L385MGN4Z9m392/zrvvPPOO+/8dvxvcWPO7siQ5YQAAAAASUVORK5CYII=";
    public PanelQRDemo() {
        setPreferredSize(new Dimension(240, 240));
        setBackground(Color.WHITE);
        try { gambar = ImageIO.read(new ByteArrayInputStream(Base64.getDecoder().decode(QR_DATA))); }
        catch (Exception ex) { gambar = null; }
    }
    @Override protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (gambar != null) {
            int s = Math.min(getWidth()-20, getHeight()-20);
            g.drawImage(gambar, (getWidth()-s)/2, (getHeight()-s)/2, s, s, null);
        } else { g.setColor(Color.BLACK); g.drawString("QR DEMO", 85, getHeight()/2); }
    }
}
