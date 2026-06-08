package main;

import frames.EggFrame;
import java.awt.Image;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;

//BSCS1A - DCIT23 - FINAL PROJECT
//developed and designed by Moises Ryaniel Kich D. Sibayan
//codesigner and producer: Jaeden George Batoon


public class Main {

    public Main() {

        JFrame mainFrame = new JFrame("Main Menu");
        mainFrame.setLayout(null);
        mainFrame.setResizable(false);
        mainFrame.setSize(500, 700);
        Music.playMusic("sounds/0609.wav");
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        BackgroundPanel background = new BackgroundPanel("images/background.jpg");
        background.setLayout(null);
        
        // VOLUME BUTTON
        ImageIcon volumeRaw =
                new ImageIcon("images/volume.png");

        Image volumeScaled =
                volumeRaw.getImage().getScaledInstance(
                        100,
                        100,
                        Image.SCALE_SMOOTH
                );

        ImageIcon volumeIcon =
                new ImageIcon(volumeScaled);

        ImageIcon muteRaw =
                new ImageIcon("images/mute.png");

        Image muteScaled =
                muteRaw.getImage().getScaledInstance(
                        100,
                        100,
                        Image.SCALE_SMOOTH
                );

        ImageIcon muteIcon =
                new ImageIcon(muteScaled);

        JLabel volumeButton =
                new JLabel(volumeIcon);

        volumeButton.setBounds(390, 10, 100, 100);

        volumeButton.setCursor(
                new java.awt.Cursor(
                        java.awt.Cursor.HAND_CURSOR
                )
        );

        volumeButton.addMouseListener(
                new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {

                Music.toggleMute();

                if (Music.isMuted()) {

                    volumeButton.setIcon(muteIcon);

                }
                else {

                    volumeButton.setIcon(volumeIcon);
                }
            }
        });

        background.add(volumeButton);

        mainFrame.setContentPane(background);

        ImageIcon titleRawIcon = new ImageIcon("images/mainMenu.png");
        Image titleScaled = titleRawIcon.getImage().getScaledInstance(
            300,   // width
            150,    // height
            Image.SCALE_SMOOTH
        );

        ImageIcon titleIcon = new ImageIcon(titleScaled);
        JLabel title = new JLabel(titleIcon);
        title.setBounds(110, 80, 300, 150);
        background.add(title);

        int w = 300;
        int h = 200;
        ImageIcon rawIcon = new ImageIcon("images/start1.png");

        Image scaledImage = rawIcon.getImage().getScaledInstance(
            w,
            h,
            Image.SCALE_SMOOTH
        );

        ImageIcon startIcon = new ImageIcon(scaledImage);
        JLabel startButton = new JLabel(startIcon);

        startButton.setBounds(100, 270, 300, 200);

        final int originalY = startButton.getY();
        final boolean[] isAnimating = {false};
        
        ImageIcon[] frames = new ImageIcon[6];

        for (int i = 0; i < 6; i++) {
            ImageIcon raw = new ImageIcon("images/start" + (i+1) + ".png");

            Image scaled = raw.getImage().getScaledInstance(
                w, h, Image.SCALE_SMOOTH
            );

            frames[i] = new ImageIcon(scaled);
        }

        startButton.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {
                startButton.setLocation(startButton.getX(), originalY - 15);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                startButton.setLocation(startButton.getX(), originalY);
            }

            @Override
            public void mouseClicked(MouseEvent e) {

                if (isAnimating[0]) return;
                isAnimating[0] = true;


                final int[] frame = {0};

                Timer animationTimer = new Timer(100, ev -> {

                    startButton.setIcon(frames[frame[0]]);
                    frame[0]++;

                    if (frame[0] >= frames.length) {
                        ((Timer) ev.getSource()).stop();

                        mainFrame.dispose();
                        new EggFrame();
                    }
                });

                animationTimer.start();
            }
        });
        startButton.setCursor(
            new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR)
        );

        background.add(startButton);

        ImageIcon quitRawIcon = new ImageIcon("images/quit.png");

        Image quitScaled = quitRawIcon.getImage().getScaledInstance(
            150,   // width
            80,    // height
            Image.SCALE_SMOOTH
        );

        ImageIcon quitIcon = new ImageIcon(quitScaled);

        JLabel quitButton = new JLabel(quitIcon);

        quitButton.setBounds(175, 480, 150, 80);

        quitButton.setCursor(
            new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR)
        );

        quitButton.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {
                quitButton.setLocation(
                    quitButton.getX(),
                    quitButton.getY() - 10
                );
            }

            @Override
            public void mouseExited(MouseEvent e) {
                quitButton.setLocation(
                    quitButton.getX(),
                    quitButton.getY() + 10
                );
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                System.exit(0);
            }
        });

        background.add(quitButton);

        ImageIcon creditsRawIcon = new ImageIcon("images/credits.png");

        Image creditsScaled = creditsRawIcon.getImage().getScaledInstance(
            150,   // width
            90,    // height
            Image.SCALE_SMOOTH
        );

        ImageIcon creditsIcon = new ImageIcon(creditsScaled);

        JLabel creditsButton = new JLabel(creditsIcon);

        creditsButton.setBounds(180, 560, 150, 90);

        creditsButton.setCursor(
            new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR)
        );

        creditsButton.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {
                creditsButton.setLocation(
                    creditsButton.getX(),
                    creditsButton.getY() - 10
                );
            }

            @Override
            public void mouseExited(MouseEvent e) {
                creditsButton.setLocation(
                    creditsButton.getX(),
                    creditsButton.getY() + 10
                );
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                mainFrame.dispose();
                new Credits();
            }
        });

        background.add(creditsButton);
        mainFrame.setVisible(true);
    }

    public static void main(String[] args) {
        new Main();
    }

    public void setVisible(boolean b) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setVisible'");
    }
}