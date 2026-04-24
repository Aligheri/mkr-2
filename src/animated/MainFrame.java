package animated;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    private static final int WINDOW_WIDTH = 600;
    private static final int WINDOW_HEIGHT = 500;

    private AnimatedSquare animatedSquare;
    private JButton toggleButton;

    public MainFrame() {
        setTitle("Анімований квадрат");
        setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        initComponents();
    }

    private void initComponents() {
        JPanel mainPanel = new JPanel(new BorderLayout());

        animatedSquare = new AnimatedSquare();
        animatedSquare.setPreferredSize(new Dimension(WINDOW_WIDTH, WINDOW_HEIGHT - 50));

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.setBackground(new Color(240, 240, 240));

        toggleButton = new JButton("Старт");
        toggleButton.setPreferredSize(new Dimension(120, 35));
        toggleButton.setFont(new Font("Arial", Font.BOLD, 14));
        toggleButton.setFocusPainted(false);

        toggleButton.addActionListener(e -> {
            animatedSquare.toggleAnimation();
            updateButtonText();
        });

        buttonPanel.add(toggleButton);

        mainPanel.add(animatedSquare, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private void updateButtonText() {
        if (animatedSquare.isRunning()) {
            toggleButton.setText("Стоп");
        } else {
            toggleButton.setText("Старт");
        }
    }
}
