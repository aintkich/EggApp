package frames;

import FramesForEggs.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;
import main.BackgroundPanel;
import main.Main;

public class EggFrame extends JFrame {

    public EggFrame() {

        setTitle("Egg Dishes");
        setSize(500, 700);
        this.setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        BackgroundPanel background = new BackgroundPanel("images/background.jpg");
        setContentPane(background);
        background.setLayout(null);

        //Title
        ImageIcon text2RawIcon = new ImageIcon("images/text2.png");
        Image text2Scaled = text2RawIcon.getImage().getScaledInstance(
            300,   // width
            120,    // height
            Image.SCALE_SMOOTH
        );

        ImageIcon text2Icon = new ImageIcon(text2Scaled);
        JLabel text2 = new JLabel(text2Icon);
        text2.setBounds(110, 30, 300, 120);
        background.add(text2);

        // DISHES - To DO: Add images/icons for each dish and make them look nicer
        //Put mouse events para pag clinick yung label/picture llbas yung new frame

        ImageIcon boiledRawIcon = new ImageIcon("images/boiled.png");

        Image boiledScaled = boiledRawIcon.getImage().getScaledInstance(
            150,   // width
            90,    // height
            Image.SCALE_SMOOTH
        );

        ImageIcon boiledIcon = new ImageIcon(boiledScaled);

        JLabel boiledButton = new JLabel(boiledIcon);

        boiledButton.setBounds(70, 200, 150, 90);

        boiledButton.setCursor(
            new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR)
        );

        boiledButton.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {
                boiledButton.setLocation(
                    boiledButton.getX(),
                    boiledButton.getY() - 10
                );
            }

            @Override
            public void mouseExited(MouseEvent e) {
                boiledButton.setLocation(
                    boiledButton.getX(),
                    boiledButton.getY() + 10
                );
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                EggFrame.this.dispose();
                new BoiledEgg();
            }
        });

        background.add(boiledButton);

        JLabel boil = new JLabel("Boiled Eggs");
        boil.setBounds(110, 290, 80, 20);
        background.add(boil);


        ImageIcon scarmbledRawIcon = new ImageIcon("images/scrambled.png");
        Image scrambledScaled = scarmbledRawIcon.getImage().getScaledInstance(
            150,   // width
            90,    // height
            Image.SCALE_SMOOTH
        );

        ImageIcon scrambledIcon = new ImageIcon(scrambledScaled);
        JLabel scrambledButton = new JLabel(scrambledIcon);
        scrambledButton.setBounds(270, 200, 150, 90);
        scrambledButton.setCursor(
            new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR)
        );
        scrambledButton.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {
                scrambledButton.setLocation(
                    scrambledButton.getX(),
                    scrambledButton.getY() - 10
                );
            }

            @Override
            public void mouseExited(MouseEvent e) {
                scrambledButton.setLocation(
                    scrambledButton.getX(),
                    scrambledButton.getY() + 10
                );
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                EggFrame.this.dispose();
                new ScrambledEgg();
            }
        });

        background.add(scrambledButton);

        JLabel scrambled = new JLabel("Scrambled Eggs");
        scrambled.setBounds(300, 290, 100, 20);
        background.add(scrambled);


        ImageIcon friedRawIcon = new ImageIcon("images/fried.png");

        Image friedScaled = friedRawIcon.getImage().getScaledInstance(
            150,   // width
            90,    // height
            Image.SCALE_SMOOTH
        );

        ImageIcon friedIcon = new ImageIcon(friedScaled);

        JLabel friedButton = new JLabel(friedIcon);

        friedButton.setBounds(70, 370, 150, 90);

        friedButton.setCursor(
            new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR)
        );

        friedButton.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {
                friedButton.setLocation(
                    friedButton.getX(),
                    friedButton.getY() - 10
                );
            }

            @Override
            public void mouseExited(MouseEvent e) {
                friedButton.setLocation(
                    friedButton.getX(),
                    friedButton.getY() + 10
                );
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                EggFrame.this.dispose();
                new FriedEgg();
            }
        });

        background.add(friedButton);

        JLabel fried = new JLabel("Fried Eggs");
        fried.setBounds(110, 470, 80, 20);
        background.add(fried);


        ImageIcon omeletteRawIcon = new ImageIcon("images/omelette.png");

        Image omeletteScaled = omeletteRawIcon.getImage().getScaledInstance(
            190,   // width
            140,    // height
            Image.SCALE_SMOOTH
        );

        ImageIcon omeletteIcon = new ImageIcon(omeletteScaled);

        JLabel omeletteButton = new JLabel(omeletteIcon);

        omeletteButton.setBounds(270, 340, 190, 140);

        omeletteButton.setCursor(
            new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR)
        );

        omeletteButton.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {
                omeletteButton.setLocation(
                    omeletteButton.getX(),
                    omeletteButton.getY() - 10
                );
            }

            @Override
            public void mouseExited(MouseEvent e) {
                omeletteButton.setLocation(
                    omeletteButton.getX(),
                    omeletteButton.getY() + 10
                );
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                EggFrame.this.dispose();
                new OmeletteEgg();
            }
        });

        background.add(omeletteButton);
        JLabel omelette = new JLabel("Omelette Eggs");
        omelette.setBounds(310, 470, 100, 20);
        background.add(omelette);


        ImageIcon poachedRawIcon = new ImageIcon("images/poached.png");

        Image poachedScaled = poachedRawIcon.getImage().getScaledInstance(
            180,   // width
            120,    // height
            Image.SCALE_SMOOTH
        );

        ImageIcon poachedIcon = new ImageIcon(poachedScaled);

        JLabel poachedButton = new JLabel(poachedIcon);

        poachedButton.setBounds(170, 500, 180, 120);

        poachedButton.setCursor(
            new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR)
        );

        poachedButton.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {
                poachedButton.setLocation(
                    poachedButton.getX(),
                    poachedButton.getY() - 10
                );
            }

            @Override
            public void mouseExited(MouseEvent e) {
                poachedButton.setLocation(
                    poachedButton.getX(),
                    poachedButton.getY() + 10
                );
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                EggFrame.this.dispose();
                new PoachedEgg();
            }
        });

        background.add(poachedButton);

        JLabel poached = new JLabel("Poached Eggs");
        poached.setBounds(220, 630, 100, 20);
        background.add(poached);

        // HAMBURGER BUTTON
        JButton hamburger = new JButton("☰");
        hamburger.setFont(new Font("Arial", Font.BOLD, 20));
        hamburger.setBounds(440, 10, 50, 40);
        background.add(hamburger);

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
            new Main();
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

        setVisible(true);
    }
}
