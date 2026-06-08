package main;

import java.awt.Font;
import javax.swing.*;

public class Credits extends JFrame {

    public Credits() {

        setTitle("Credits");

        setSize(500, 700);

        setResizable(false);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(null);

        BackgroundPanel background = new BackgroundPanel("images/background.jpg");
        setContentPane(background);
        background.setLayout(null);

        JLabel title =
                new JLabel("🎬 CREDITS");

        title.setFont(
                new Font("Arial", Font.BOLD, 28)
        );

        title.setBounds(150, 60, 250, 40);

        background.add(title);

        // =========================
        // MAIN DEVELOPER
        // =========================

        JLabel dev1 =
                new JLabel(
                        "Moises Ryaniel Kich D. Sibayan"
                );

        dev1.setFont(
                new Font("Arial", Font.BOLD, 18)
        );

        dev1.setBounds(60, 180, 400, 30);

        background.add(dev1);

        JLabel role1 =
                new JLabel(
                        "Developer & Designer"
                );

        role1.setFont(
                new Font("Arial", Font.PLAIN, 16)
        );

        role1.setBounds(150, 215, 220, 25);

        background.add(role1);

        // =========================
        // SECOND MEMBER
        // =========================

        JLabel dev2 =
                new JLabel(
                        "Jaeden George Batoon"
                );

        dev2.setFont(
                new Font("Arial", Font.BOLD, 18)
        );

        dev2.setBounds(110, 320, 300, 30);

        background.add(dev2);

        JLabel role2 =
                new JLabel(
                        "Project Contributor"
                );

        role2.setFont(
                new Font("Arial", Font.PLAIN, 16)
        );

        role2.setBounds(150, 355, 200, 25);

        background.add(role2);

        JLabel thanks =
                new JLabel(
                        "Thank you for using Eggcellent Recipes!"
                );

        thanks.setFont(
                new Font("Arial", Font.ITALIC, 15)
        );

        thanks.setBounds(70, 500, 350, 30);

        background.add(thanks);

        JButton backButton =
                new JButton("Back");

        backButton.setFont(
                new Font("Arial", Font.BOLD, 16)
        );

        backButton.setBounds(180, 580, 120, 40);

        background.add(backButton);

        backButton.addActionListener(e -> {

            dispose();

            new Main();

        });

        setLocationRelativeTo(null);

        setVisible(true);
    }
}