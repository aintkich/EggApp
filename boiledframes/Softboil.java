package boiledframes;

import FramesForEggs.*;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;
import main.BackgroundPanel;
import main.Main;

public class Softboil extends JFrame {

    private JLabel hourglassLabel;
    private JLabel timerLabel;

    private Timer countdownTimer;
    private Timer animationTimer;

    private int secondsRemaining = 300; // 5 minutes

    private ImageIcon[] hourglassFrames;
    private int currentFrame = 0;

    public Softboil() {

        setTitle("Soft Boiled Egg Timer");
        setSize(500, 700);
        this.setResizable(false);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        BackgroundPanel background =
                new BackgroundPanel("images/background.jpg");

        setContentPane(background);
        background.setLayout(null);

        hourglassFrames = new ImageIcon[16];

        for (int i = 0; i < 16; i++) {

            ImageIcon raw =
                    new ImageIcon(
                            "images/hourglass" + (i + 1) + ".png"
                    );

            Image scaled =
                    raw.getImage().getScaledInstance(
                            300,
                            200,
                            Image.SCALE_SMOOTH
                    );

            hourglassFrames[i] =
                    new ImageIcon(scaled);
        }

        // HOURGLASS DISPLAY

        hourglassLabel =
                new JLabel(hourglassFrames[0]);

        hourglassLabel.setBounds(
                100,
                80,
                300,
                200
        );

        background.add(hourglassLabel);

        // TIMER DISPLAY

        timerLabel = new JLabel("05:00");

        timerLabel.setFont(
                new Font("Arial", Font.BOLD, 42)
        );

        timerLabel.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        timerLabel.setBounds(
                125,
                300,
                250,
                50
        );

        background.add(timerLabel);

        // ANIMATION TIMER

        animationTimer = new Timer(100, e -> {

            currentFrame++;

            if (currentFrame >= 16) {
                currentFrame = 0;
            }

            hourglassLabel.setIcon(
                    hourglassFrames[currentFrame]
            );

        });

        // COUNTDOWN TIMER

        countdownTimer = new Timer(1000, e -> {

            secondsRemaining--;

            int minutes =
                    secondsRemaining / 60;

            int seconds =
                    secondsRemaining % 60;

            timerLabel.setText(
                    String.format(
                            "%02d:%02d",
                            minutes,
                            seconds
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
                        "Your soft-boiled egg is ready!"
                );
            }

        });

        // START BUTTON

        JButton startButton =
                new JButton("START");

        startButton.setBounds(
                190,
                380,
                120,
                40
        );

        startButton.addActionListener(e -> {

            if (!countdownTimer.isRunning()) {

                countdownTimer.start();
                animationTimer.start();
            }

        });

        background.add(startButton);

        // PAUSE BUTTON

        ImageIcon pauseRaw =
                new ImageIcon("images/pause.png");

        Image pauseScaled =
                pauseRaw.getImage().getScaledInstance(
                        150,
                        150,
                        Image.SCALE_SMOOTH
                );

        JLabel pauseButton =
                new JLabel(
                        new ImageIcon(pauseScaled)
                );

        pauseButton.setBounds(
                50,470,150,150);

        pauseButton.setCursor(
                new java.awt.Cursor(
                        java.awt.Cursor.HAND_CURSOR
                )
        );

        pauseButton.addMouseListener(
                new MouseAdapter() {

                    @Override
                    public void mouseClicked(
                            MouseEvent e
                    ) {

                        if (countdownTimer.isRunning()) {

                            countdownTimer.stop();
                            animationTimer.stop();

                        } else {

                            countdownTimer.start();
                            animationTimer.start();
                        }
                    }
                });

        background.add(pauseButton);

        // RESET BUTTON

        ImageIcon resetRaw =
                new ImageIcon("images/reset.png");

        Image resetScaled =
                resetRaw.getImage().getScaledInstance(
                        150,
                        150,
                        Image.SCALE_SMOOTH
                );

        JLabel resetButton =
                new JLabel(
                        new ImageIcon(resetScaled)
                );

        resetButton.setBounds(290,470,150,150);

        resetButton.setCursor(
                new java.awt.Cursor(
                        java.awt.Cursor.HAND_CURSOR
                )
        );

        resetButton.addMouseListener(
                new MouseAdapter() {

                    @Override
                    public void mouseClicked(
                            MouseEvent e
                    ) {

                        countdownTimer.stop();
                        animationTimer.stop();

                        secondsRemaining = 300;

                        timerLabel.setText(
                                "05:00"
                        );

                        currentFrame = 0;

                        hourglassLabel.setIcon(
                                hourglassFrames[0]
                        );
                    }
                });

        background.add(resetButton);

        // HAMBURGER BUTTON

        JButton hamburger =
                new JButton("☰");

        hamburger.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        20
                )
        );

        hamburger.setBounds(
                440,
                10,
                50,
                40
        );

        add(hamburger);

        JPopupMenu menu =
                new JPopupMenu();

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
            new BoiledEgg();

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

        setVisible(true);
    }
}