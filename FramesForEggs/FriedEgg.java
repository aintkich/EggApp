package FramesForEggs;

import frames.EggFrame;
import java.awt.*;
import javax.swing.*;
import main.BackgroundPanel;
import main.Main;

public class FriedEgg extends JFrame {

    public FriedEgg() {
        setTitle("Fried Eggs");
        setSize(500, 700);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        BackgroundPanel background =
                new BackgroundPanel("images/background.jpg");

        setContentPane(background);
        background.setLayout(null);

        JLabel title = new JLabel("Fried Eggs");
        title.setFont(new Font("Arial", Font.BOLD, 26));
        title.setBounds(170, 20, 200, 40);
        background.add(title);


        int gifWidth = 300;
        int gifHeight = 150;

        ImageIcon eggGif = new ImageIcon("images/friedegg.gif");
        JLabel gifLabel = new JLabel(eggGif);
        gifLabel.setBounds(100, 70, gifWidth, gifHeight);
        gifLabel.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));

        background.add(gifLabel);

        // MOISESSSSSSSS
        //ohh
        JLabel caption = new JLabel("Freshly cooked, simple, and timeless.");
        caption.setFont(new Font("Arial", Font.ITALIC, 12));
        caption.setBounds(120, 250, 300, 20);
        background.add(caption);

        
        JTextArea ingredients = new JTextArea();
        ingredients.setText("""
                            Ingredients:
                            - 1 fresh egg
                            - 1 tbsp oil or butter
                            - Salt (to taste)
                            - Pepper (optional)
                            """);
        ingredients.setFont(new Font("Arial", Font.PLAIN, 13));
        ingredients.setEditable(false);
        ingredients.setOpaque(false);
        ingredients.setBounds(60, 290, 380, 120);
        background.add(ingredients);

        
        JTextArea steps = new JTextArea();
        steps.setText("""
                      Steps:
                      1. Heat the pan over medium heat.
                      2. Add oil or butter and let it melt.
                      3. Crack the egg gently into the pan.
                      4. Cook until whites are firm.
                      5. Season and serve immediately.
                      """);
        steps.setFont(new Font("Arial", Font.PLAIN, 13));
        steps.setEditable(false);
        steps.setOpaque(false);
        steps.setBounds(60, 400, 380, 160);
        background.add(steps);

        // HAMBURGER MENU BUTTON
        JButton hamburger = new JButton("☰");
        hamburger.setFont(new Font("Arial", Font.BOLD, 20));
        hamburger.setBounds(440, 10, 50, 40);
        background.add(hamburger);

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

        // show menu
        hamburger.addActionListener(e -> {
            menu.show(hamburger, 0, hamburger.getHeight());
        });

        // NAV BAR

        backItem.addActionListener(e -> {
            dispose();
            new EggFrame();
        });

        resumeItem.addActionListener(e -> {
            menu.setVisible(false);
        });

        mainMenuItem.addActionListener(e -> {
            dispose();
            new Main();
        });

        quitItem.addActionListener(e -> {
            System.exit(0);
        });

        setVisible(true);
    }
}