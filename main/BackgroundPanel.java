package main;

import java.awt.*;
import javax.swing.*;

public class BackgroundPanel extends JPanel {

    private Image bg;

    public BackgroundPanel(String path) {
        bg = new ImageIcon(path).getImage();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2d = (Graphics2D) g;

        g2d.setRenderingHint(
            RenderingHints.KEY_INTERPOLATION,
            RenderingHints.VALUE_INTERPOLATION_BILINEAR
        );

        g2d.drawImage(bg, 0, 0, getWidth(), getHeight(), this);
    }
}