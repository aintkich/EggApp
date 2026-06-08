package FramesForEggs;

import frames.EggFrame;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;
import main.BackgroundPanel;
import main.Main;

public class ScrambledEgg extends JFrame {

    private JLabel hourglassLabel;
    private JLabel timerLabel;
    private JLabel recipeImageLabel;

    private JTextArea recipeArea;

    private Timer countdownTimer;
    private Timer animationTimer;

    private ImageIcon[] hourglassFrames;
    private int currentFrame = 0;

    private int secondsRemaining = 120;
    private String currentStyle = "Runny";

    public ScrambledEgg() {

        setTitle("Scrambled Eggs");
        setSize(500, 700);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        BackgroundPanel contentPanel =
                new BackgroundPanel("images/background.jpg");

        contentPanel.setLayout(null);
        contentPanel.setPreferredSize(
                new Dimension(480, 1400)
        );

        JScrollPane scrollPane =
                new JScrollPane(contentPanel);

        setContentPane(scrollPane);

        ImageIcon chooseRaw =
                new ImageIcon("images/choose.png");

        Image chooseScaled =
                chooseRaw.getImage().getScaledInstance(
                        300,
                        120,
                        Image.SCALE_SMOOTH
                );

        JLabel choose =
                new JLabel(new ImageIcon(chooseScaled));

        choose.setBounds(90, 20, 300, 120);
        contentPanel.add(choose);

        hourglassFrames = new ImageIcon[16];

        for (int i = 0; i < 16; i++) {

            ImageIcon raw =
                    new ImageIcon(
                            "images/hourglass" + (i + 1) + ".png"
                    );

            Image scaled =
                    raw.getImage().getScaledInstance(
                            250,
                            170,
                            Image.SCALE_SMOOTH
                    );

            hourglassFrames[i] =
                    new ImageIcon(scaled);
        }

        hourglassLabel =
                new JLabel(hourglassFrames[0]);

        hourglassLabel.setBounds(
                120,
                140,
                250,
                170
        );

        contentPanel.add(hourglassLabel);

        timerLabel = new JLabel("02:00");

        timerLabel.setFont(
                new Font("Arial", Font.BOLD, 40)
        );

        timerLabel.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        timerLabel.setBounds(
                120,
                320,
                250,
                50
        );

        contentPanel.add(timerLabel);

        JButton startButton =
                new JButton("START");

        startButton.setBounds(
                180,
                380,
                120,
                40
        );

        contentPanel.add(startButton);

        ImageIcon pauseRaw =
                new ImageIcon("images/pause.png");

        Image pauseScaled =
                pauseRaw.getImage().getScaledInstance(
                        100,
                        100,
                        Image.SCALE_SMOOTH
                );

        JLabel pauseButton =
                new JLabel(new ImageIcon(pauseScaled));

        pauseButton.setBounds(
                80,
                430,
                100,
                100
        );

        contentPanel.add(pauseButton);

        ImageIcon resetRaw =
                new ImageIcon("images/reset.png");

        Image resetScaled =
                resetRaw.getImage().getScaledInstance(
                        100,
                        100,
                        Image.SCALE_SMOOTH
                );

        JLabel resetButton =
                new JLabel(new ImageIcon(resetScaled));

        resetButton.setBounds(
                300,
                430,
                100,
                100
        );

        contentPanel.add(resetButton);

        JButton runnyButton = new JButton("Runny");
        JButton creamyButton = new JButton("Creamy");
        JButton classicButton = new JButton("Classic");
        JButton dryButton = new JButton("Dry");

        runnyButton.setBounds(40, 560, 180, 40);
        creamyButton.setBounds(260, 560, 180, 40);

        classicButton.setBounds(40, 620, 180, 40);
        dryButton.setBounds(260, 620, 180, 40);

        contentPanel.add(runnyButton);
        contentPanel.add(creamyButton);
        contentPanel.add(classicButton);
        contentPanel.add(dryButton);

        recipeImageLabel = new JLabel();
        recipeImageLabel.setBounds(
                90,
                700,
                300,
                200
        );

        contentPanel.add(recipeImageLabel);

        recipeArea = new JTextArea();

        recipeArea.setEditable(false);
        recipeArea.setLineWrap(true);
        recipeArea.setWrapStyleWord(true);

        recipeArea.setFont(
                new Font("Arial", Font.PLAIN, 14)
        );

        JScrollPane recipeScroll =
                new JScrollPane(recipeArea);

        recipeScroll.setBounds(
                30,
                930,
                420,
                350
        );

        contentPanel.add(recipeScroll);

        animationTimer = new Timer(100, e -> {

            currentFrame++;

            if (currentFrame >= 16)
                currentFrame = 0;

            hourglassLabel.setIcon(
                    hourglassFrames[currentFrame]
            );
        });

        countdownTimer = new Timer(1000, e -> {

            secondsRemaining--;

            int mins = secondsRemaining / 60;
            int secs = secondsRemaining % 60;

            timerLabel.setText(
                    String.format(
                            "%02d:%02d",
                            mins,
                            secs
                    )
            );

            if (secondsRemaining <= 0) {

                countdownTimer.stop();
                animationTimer.stop();

                currentFrame = 0;

                hourglassLabel.setIcon(
                        hourglassFrames[0]
                );

                JOptionPane.showMessageDialog(
                        null,
                        currentStyle +
                        " scrambled eggs are ready!"
                );
            }
        });

        startButton.addActionListener(e -> {

            if (!countdownTimer.isRunning()) {

                countdownTimer.start();
                animationTimer.start();
            }
        });

        pauseButton.addMouseListener(
                new MouseAdapter() {
                    public void mouseClicked(MouseEvent e) {

                        if (countdownTimer.isRunning()) {

                            countdownTimer.stop();
                            animationTimer.stop();

                        } else {

                            countdownTimer.start();
                            animationTimer.start();
                        }
                    }
                }
        );

        resetButton.addMouseListener(
                new MouseAdapter() {
                    public void mouseClicked(MouseEvent e) {

                        countdownTimer.stop();
                        animationTimer.stop();

                        currentFrame = 0;

                        hourglassLabel.setIcon(
                                hourglassFrames[0]
                        );

                        setRecipe(
                                currentStyle
                        );
                    }
                }
        );

        runnyButton.addActionListener(
                e -> setRecipe("Runny")
        );

        creamyButton.addActionListener(
                e -> setRecipe("Creamy")
        );

        classicButton.addActionListener(
                e -> setRecipe("Classic")
        );

        dryButton.addActionListener(
                e -> setRecipe("Dry")
        );

        JButton hamburger =
                new JButton("☰");

        hamburger.setFont(
                new Font("Arial", Font.BOLD, 20)
        );

        hamburger.setBounds(
                430,
                10,
                50,
                40
        );

        contentPanel.add(hamburger);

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

        hamburger.addActionListener(
                e -> menu.show(
                        hamburger,
                        0,
                        hamburger.getHeight()
                )
        );

        backItem.addActionListener(e -> {
            dispose();
            new EggFrame();
        });

        resumeItem.addActionListener(
                e -> menu.setVisible(false)
        );

        mainMenuItem.addActionListener(e -> {
            dispose();
            new Main();
        });

        quitItem.addActionListener(
                e -> System.exit(0)
        );

        setRecipe("transparent");

        setVisible(true);
    }

    private void setRecipe(String style) {

        currentStyle = style;

        countdownTimer.stop();
        animationTimer.stop();

        currentFrame = 0;
        hourglassLabel.setIcon(hourglassFrames[0]);

        String image = "";
        String recipe = "";

        switch (style) {

            case "Runny" -> {
                secondsRemaining = 120;
                timerLabel.setText("02:00");

                image = "images/runny.png";

                recipe =
                        """
                                                RUNNY SCRAMBLED EGGS
                                                                         Ingredients:
                                                - 2 eggs
                                                - 1 tsp butter
                                                - Pinch of salt
                                                                         Steps:
                                                1. Beat eggs lightly.
                                                2. Melt butter on low heat.
                                                3. Add eggs.
                                                4. Stir gently.
                                                5. Remove while still glossy and wet.""";
            }

            case "Creamy" -> {
                secondsRemaining = 240;
                timerLabel.setText("04:00");

                image = "images/creamy.png";

                recipe =
                        """
                                                CREAMY SCRAMBLED EGGS
                                                                         Ingredients:
                                                - 2 eggs
                                                - 2 tbsp milk
                                                - 1 tbsp butter
                                                - Salt
                                                                         Steps:
                                                1. Whisk eggs and milk.
                                                2. Cook over low heat.
                                                3. Stir continuously.
                                                4. Remove when silky and creamy.""";
            }

            case "Classic" -> {
                secondsRemaining = 360;
                timerLabel.setText("06:00");

                image = "images/classic.png";

                recipe =
                        """
                                                CLASSIC SCRAMBLED EGGS
                                                                         Ingredients:
                                                - 2 eggs
                                                - 1 tbsp butter
                                                - Salt and pepper
                                                                         Steps:
                                                1. Beat eggs thoroughly.
                                                2. Heat butter.
                                                3. Cook over medium-low heat.
                                                4. Fold until fluffy.""";
            }

            case "Dry" -> {
                secondsRemaining = 480;
                timerLabel.setText("08:00");

                image = "images/dry.png";
//WAHHHH SINIRA NI VS
                recipe =
                        """
                                                DRY SCRAMBLED EGGS
                                                                         Ingredients:
                                                - 2 eggs
                                                - Salt
                                                                         Steps:
                                                1. Beat eggs thoroughly.
                                                2. Cook longer than usual.
                                                3. Continue stirring.
                                                4. Cook until no moisture remains.""";
            }
        }

        ImageIcon raw =
                new ImageIcon(image);

        Image scaled =
                raw.getImage().getScaledInstance(
                        300,
                        200,
                        Image.SCALE_SMOOTH
                );

        recipeImageLabel.setIcon(
                new ImageIcon(scaled)
        );

        recipeArea.setText(recipe);
    }
}
