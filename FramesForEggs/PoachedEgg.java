package FramesForEggs;

import frames.EggFrame;
import java.awt.Font;
import java.awt.Image;
import javax.swing.*;
import main.BackgroundPanel;
import main.Main;

public class PoachedEgg extends JFrame {

    private JLabel imageLabel;
    private JLabel temperatureLabel;
    private JLabel resultLabel;

    private JTextArea infoArea;

    private JProgressBar tempBar;

    private int temperature = 60;

    public PoachedEgg() {

        setTitle("Poached Egg Challenge");

        setSize(500, 700);

        setResizable(false);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        BackgroundPanel background =
                new BackgroundPanel("images/background.jpg");

        setContentPane(background);

        background.setLayout(null);

        JLabel title =
                new JLabel("🍳 Poached Egg Challenge");

        title.setFont(
                new Font("Arial", Font.BOLD, 22)
        );

        title.setBounds(90, 20, 350, 30);

        background.add(title);

    

        imageLabel = new JLabel();

        imageLabel.setBounds(100, 70, 300, 200);

        background.add(imageLabel);

        temperatureLabel =
                new JLabel("Water Temperature: 60°C");

        temperatureLabel.setFont(
                new Font("Arial", Font.BOLD, 16)
        );

        temperatureLabel.setBounds(130, 280, 250, 30);

        background.add(temperatureLabel);

   
        // dito yung TEMPERATURE BAR
   

        tempBar = new JProgressBar(0, 100);

        tempBar.setValue(temperature);

        tempBar.setStringPainted(true);

        tempBar.setBounds(100, 320, 300, 25);

        background.add(tempBar);


        JButton increaseHeat =
                new JButton("Increase Heat");

        JButton decreaseHeat =
                new JButton("Decrease Heat");

        JButton cookButton =
                new JButton("Cook Egg");

        increaseHeat.setBounds(70, 370, 150, 40);

        decreaseHeat.setBounds(260, 370, 150, 40);

        cookButton.setBounds(150, 430, 180, 50);
        background.add(increaseHeat);
        background.add(decreaseHeat);
        background.add(cookButton);

        resultLabel =
                new JLabel("Adjust the water carefully!");

        resultLabel.setFont(
                new Font("Arial", Font.BOLD, 16)
        );

        resultLabel.setBounds(100, 500, 320, 30);

        background.add(resultLabel);


        infoArea = new JTextArea();

        infoArea.setEditable(false);

        infoArea.setLineWrap(true);

        infoArea.setWrapStyleWord(true);

        infoArea.setFont(
                new Font("Arial", Font.PLAIN, 14)
        );

        JScrollPane scroll =
                new JScrollPane(infoArea);

        scroll.setBounds(60, 540, 360, 90);

        background.add(scroll);


        increaseHeat.addActionListener(e -> {

            if (temperature < 100) {

                temperature += 5;

                updateTemperature();
            }
        });

        decreaseHeat.addActionListener(e -> {

            if (temperature > 0) {

                temperature -= 5;

                updateTemperature();
            }
        });

        cookButton.addActionListener(e -> {

            cookEgg();
        });

        // HAMBURGER MENU

        JButton hamburger = new JButton("☰");

        hamburger.setFont(
                new Font("Arial", Font.BOLD, 20)
        );

        hamburger.setBounds(430, 10, 50, 40);

        background.add(hamburger);

        JPopupMenu menu = new JPopupMenu();

        JMenuItem backItem =
                new JMenuItem("Back");

        JMenuItem resumeItem =
                new JMenuItem("Resume");

        JMenuItem mainMenuItem =
                new JMenuItem("Main Menu");

        JMenuItem quitItem =
                new JMenuItem("Quit");

        menu.add(backItem);
        menu.add(resumeItem);
        menu.add(mainMenuItem);
        menu.addSeparator();
        menu.add(quitItem);

        hamburger.addActionListener(e ->
                menu.show(
                        hamburger,
                        0,
                        hamburger.getHeight()
                )
        );

        backItem.addActionListener(e -> {

            dispose();

            new EggFrame();

        });

        resumeItem.addActionListener(e ->
                menu.setVisible(false)
        );

        mainMenuItem.addActionListener(e -> {

            dispose();

            new Main();

        });

        quitItem.addActionListener(e ->
                System.exit(0)
        );

        setImage("images/egg.png");

        infoArea.setText(
                "Poached eggs require precision.\n\n" +
                "Keep the temperature near 75°C for the perfect poach!"
        );

        setLocationRelativeTo(null);

        setVisible(true);
    }

    private void updateTemperature() {

        temperatureLabel.setText(
                "Water Temperature: " +
                temperature + "°C"
        );

        tempBar.setValue(temperature);
    }

    private void cookEgg() {

        if (temperature < 65) {

            resultLabel.setText(
                    "❌ Too Cold!"
            );

            infoArea.setText(
                    "The egg spread everywhere.\n" +
                    "The water wasn't hot enough."
            );

            setImage("images/failed.png");
        }

        else if (temperature >= 70
                && temperature <= 80) {

            resultLabel.setText(
                    "✅ PERFECT POACH!"
            );

            infoArea.setText(
                    "Restaurant-quality poached egg!\n" +
                    "The whites are soft and silky."
            );

            setImage("images/poach.png");
        }

        else {

            resultLabel.setText(
                    "⚠ Overcooked!"
            );

            infoArea.setText(
                    "The water boiled too aggressively.\n" +
                    "The egg became rubbery."
            );

            setImage("images/burnt.png");
        }
    }


    private void setImage(String path) {

        ImageIcon icon =
                new ImageIcon(path);

        Image scaled =
                icon.getImage().getScaledInstance(
                        300,
                        200,
                        Image.SCALE_SMOOTH
                );

        imageLabel.setIcon(
                new ImageIcon(scaled)
        );
    }
}

