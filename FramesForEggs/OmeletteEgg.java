package FramesForEggs;

import frames.EggFrame;
import java.awt.Font;
import java.awt.Image;
import javax.swing.*;
import main.BackgroundPanel;
import main.Main;

public class OmeletteEgg extends JFrame {

    private JLabel omeletteImage;
    private JTextArea infoArea;
    private JLabel omeletteTitle;

    private JProgressBar fullnessBar;

    private JCheckBox cheeseBox;
    private JCheckBox hamBox;
    private JCheckBox onionBox;
    private JCheckBox tomatoBox;
    private JCheckBox mushroomBox;

    public OmeletteEgg() {

        setTitle("Omelette Builder");
        setSize(500, 700);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        BackgroundPanel background =
                new BackgroundPanel("images/background.jpg");

        setContentPane(background);
        background.setLayout(null);

        JLabel title =
                new JLabel("🍳 Build Your Omelette");

        title.setFont(new Font("Arial", Font.BOLD, 22));

        title.setBounds(100, 20, 300, 30);

        background.add(title);

        omeletteTitle =
                new JLabel("Classic Plain Omelette");

        omeletteTitle.setFont(
                new Font("Arial", Font.BOLD, 18)
        );

        omeletteTitle.setBounds(110, 60, 300, 30);
        background.add(omeletteTitle);
        omeletteImage = new JLabel();

        omeletteImage.setBounds(100, 100, 300, 200);

        background.add(omeletteImage);

        fullnessBar = new JProgressBar(0, 5);
        fullnessBar.setStringPainted(true);
        fullnessBar.setBounds(100, 310, 300, 25);
        background.add(fullnessBar);

        infoArea = new JTextArea();
        infoArea.setEditable(false);
        infoArea.setLineWrap(true);
        infoArea.setWrapStyleWord(true);

        infoArea.setFont(
                new Font("Arial", Font.PLAIN, 14)
        );

        JScrollPane scroll =
                new JScrollPane(infoArea);

        scroll.setBounds(50, 350, 380, 140);

        background.add(scroll);


        cheeseBox = new JCheckBox("Cheese");
        hamBox = new JCheckBox("Ham");
        onionBox = new JCheckBox("Onion");
        tomatoBox = new JCheckBox("Tomato");
        mushroomBox = new JCheckBox("Mushroom");

        cheeseBox.setBounds(50, 520, 100, 30);
        hamBox.setBounds(180, 520, 100, 30);
        onionBox.setBounds(310, 520, 100, 30);
        tomatoBox.setBounds(100, 560, 100, 30);
        mushroomBox.setBounds(240, 560, 120, 30);

        background.add(cheeseBox);
        background.add(hamBox);
        background.add(onionBox);
        background.add(tomatoBox);
        background.add(mushroomBox);

        cheeseBox.addActionListener(e -> updateOmelette());
        hamBox.addActionListener(e -> updateOmelette());
        onionBox.addActionListener(e -> updateOmelette());
        tomatoBox.addActionListener(e -> updateOmelette());
        mushroomBox.addActionListener(e -> updateOmelette());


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

            new EggFrame().setVisible(true);

        });

        resumeItem.addActionListener(e ->
                menu.setVisible(false)
        );

        mainMenuItem.addActionListener(e -> {

            dispose();

            new Main().setVisible(true);

        });

        quitItem.addActionListener(e ->
                System.exit(0)
        );

        updateOmelette();

        setLocationRelativeTo(null);

        setVisible(true);
    }

    private void updateOmelette() {

        int ingredients = 0;

        if (cheeseBox.isSelected()) ingredients++;
        if (hamBox.isSelected()) ingredients++;
        if (onionBox.isSelected()) ingredients++;
        if (tomatoBox.isSelected()) ingredients++;
        if (mushroomBox.isSelected()) ingredients++;

        fullnessBar.setValue(ingredients);

        String imagePath;

        if (ingredients == 0) {

            imagePath = "images/plain.png";

            omeletteTitle.setText(
                    "Classic Plain Omelette"
            );

        }
        else if (ingredients == 1
                && cheeseBox.isSelected()) {

            imagePath = "images/cheesy.png";

            omeletteTitle.setText(
                    "Cheesy Omelette"
            );

        }
        else {

            imagePath = "images/loaded.png";

            omeletteTitle.setText(
                    "Ultimate Loaded Omelette"
            );
        }

        ImageIcon icon =
                new ImageIcon(imagePath);

        Image scaled =
                icon.getImage().getScaledInstance(
                        300,
                        200,
                        Image.SCALE_SMOOTH
                );

        omeletteImage.setIcon(
                new ImageIcon(scaled)
        );

        StringBuilder text =
                new StringBuilder();

        text.append("Ingredients Added:\n\n");

        if (ingredients == 0) {

            text.append("- Eggs only\n");

        }
        else {

            if (cheeseBox.isSelected())
                text.append("- Cheese\n");

            if (hamBox.isSelected())
                text.append("- Ham\n");

            if (onionBox.isSelected())
                text.append("- Onion\n");

            if (tomatoBox.isSelected())
                text.append("- Tomato\n");

            if (mushroomBox.isSelected())
                text.append("- Mushroom\n");
        }

        text.append("\nChef Comment:\n\n");

        if (ingredients == 0) {

            text.append(
                    "\"Simple but classic.\""
            );

        }
        else if (ingredients == 1
                && cheeseBox.isSelected()) {

            text.append(
                    "\"Cheese makes everything better!\""
            );

        }
        else if (ingredients >= 4) {

            text.append(
                    "\"WOW! That's a massive omelette!\""
            );

        }
        else {

            text.append(
                    "\"Now THAT is a full breakfast!\""
            );
        }

        infoArea.setText(text.toString());
    }
}
