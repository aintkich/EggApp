package FramesForEggs;

import boiledframes.*;
import frames.EggFrame;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;
import main.BackgroundPanel;
import main.Main;

public class BoiledEgg extends JFrame {

    public BoiledEgg() {

        setTitle("Boiled Eggs");
        setSize(500, 700);
        this.setResizable(false);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        BackgroundPanel background =
            new BackgroundPanel("images/background.jpg");

        setContentPane(background);
        background.setLayout(null);

        ImageIcon text1RawIcon = new ImageIcon("images/text1.png");
        Image text1Scaled = text1RawIcon.getImage().getScaledInstance(
            300,   // width
            150,    // height
            Image.SCALE_SMOOTH
        );

        ImageIcon text1Icon = new ImageIcon(text1Scaled);
        JLabel text1 = new JLabel(text1Icon);
        text1.setBounds(110, 80, 300, 150);
        background.add(text1);


        ImageIcon softRawIcon = new ImageIcon("images/soft.png");
        Image softScaled = softRawIcon.getImage().getScaledInstance(
            150,   // width
            90,    // height
            Image.SCALE_SMOOTH
        );

        ImageIcon softIcon = new ImageIcon(softScaled);

        JLabel softButton = new JLabel(softIcon);

        softButton.setBounds(60, 270, 150, 90);

        softButton.setCursor(
            new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR)
        );

        softButton.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {
                softButton.setLocation(
                    softButton.getX(),
                    softButton.getY() - 10
                );
            }

            @Override
            public void mouseExited(MouseEvent e) {
                softButton.setLocation(
                    softButton.getX(),
                    softButton.getY() + 10
                );
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                BoiledEgg.this.dispose();
                new Softboil();
            }
        });

        background.add(softButton);

        JLabel soft = new JLabel("Soft Boiled Eggs");
        soft.setBounds(80, 380, 130, 20);
        background.add(soft);


        ImageIcon mediumRawIcon = new ImageIcon("images/medium.png");
        Image mediumScaled = mediumRawIcon.getImage().getScaledInstance(
            150,   // width
            90,    // height
            Image.SCALE_SMOOTH
        );

        ImageIcon mediumIcon = new ImageIcon(mediumScaled);
        JLabel mediumButton = new JLabel(mediumIcon);
        mediumButton.setBounds(310, 265, 150, 90);

        mediumButton.setCursor(
            new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR)
        );

        mediumButton.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {
                mediumButton.setLocation(
                    mediumButton.getX(),
                    mediumButton.getY() - 10
                );
            }

            @Override
            public void mouseExited(MouseEvent e) {
                mediumButton.setLocation(
                    mediumButton.getX(),
                    mediumButton.getY() + 10
                );
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                BoiledEgg.this.dispose();
                new Mediumboil();
            }
        });

        background.add(mediumButton);

        JLabel medium = new JLabel("Medium Boiled Eggs");
        medium.setBounds(330, 380, 130, 20);
        background.add(medium);


        ImageIcon hardRawIcon = new ImageIcon("images/hard.png");
        Image hardScaled = hardRawIcon.getImage().getScaledInstance(
            150,   // width
            90,    // height
            Image.SCALE_SMOOTH
        );

        ImageIcon hardIcon = new ImageIcon(hardScaled);

        JLabel hardButton = new JLabel(hardIcon);

        hardButton.setBounds(190, 470, 150, 90);

        hardButton.setCursor(
            new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR)
        );

        hardButton.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {
                hardButton.setLocation(
                    hardButton.getX(),
                    hardButton.getY() - 10
                );
            }

            @Override
            public void mouseExited(MouseEvent e) {
                hardButton.setLocation(
                    hardButton.getX(),
                    hardButton.getY() + 10
                );
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                BoiledEgg.this.dispose();
                new Hardboil();
            }
        });

        background.add(hardButton);

        JLabel hard = new JLabel("Hard Boiled Eggs");
        hard.setBounds(210, 570, 130, 20);
        background.add(hard);
        

        // HAMBURGER BUTTON
        JButton hamburger = new JButton("☰");
        hamburger.setFont(new Font("Arial", Font.BOLD, 20));
        hamburger.setBounds(440, 10, 50, 40);
        add(hamburger);

        // DROPDOWN MENU
        JPopupMenu menu = new JPopupMenu();

        JMenuItem backItem = new JMenuItem("Back");
        JMenuItem resumeItem = new JMenuItem("Resume");
        JMenuItem mainMenuItem = new JMenuItem("Main Menu");
        JMenuItem quitItem = new JMenuItem("Quit");

        menu.add(backItem);
        menu.add(resumeItem);
        menu.add(mainMenuItem);
        menu.addSeparator();
        menu.add(quitItem);
    
        // SHOW MENU
        hamburger.addActionListener(e -> {
            menu.show(hamburger, 0, hamburger.getHeight());
        });

        // BACK
        backItem.addActionListener(e -> {
            dispose();
            new EggFrame();
        });

        // RESUME
        resumeItem.addActionListener(e -> {
            menu.setVisible(false);
        });

        // MAIN MENU
        mainMenuItem.addActionListener(e -> {
            dispose();
            new Main();
        });

        // QUIT
        quitItem.addActionListener(e -> {
            System.exit(0);
        });
        //sir tinitignan niyo po ba talaga code namin?

        setVisible(true);
    }
}