package animated;

import javax.swing.*;
import java.awt.*;

public class AnimatedSquare extends JPanel {

    private static final int SQUARE_SIZE = 50;
    private static final int SPEED = 3;

    private int x = 0;
    private int y = 0;

    private int dx = SPEED;
    private int dy = SPEED;

    private final Color[] colors = {
            Color.RED,
            Color.BLUE,
            Color.GREEN,
            Color.ORANGE,
            Color.MAGENTA,
            Color.CYAN,
            Color.YELLOW
    };
    private int colorIndex = 0;
    private Color currentColor = colors[0];

    private Timer timer;
    private boolean isRunning = false;

    public AnimatedSquare() {
        setBackground(Color.WHITE);

        timer = new Timer(16, e -> {
            updatePosition();
            repaint();
        });
    }

    private void updatePosition() {
        x += dx;
        y += dy;

        boolean directionChanged = false;

        if (x + SQUARE_SIZE >= getWidth()) {
            x = getWidth() - SQUARE_SIZE;
            dx = -SPEED;
            directionChanged = true;
        }

        if (x <= 0) {
            x = 0;
            dx = SPEED;
            directionChanged = true;
        }

        if (y + SQUARE_SIZE >= getHeight()) {
            y = getHeight() - SQUARE_SIZE;
            dy = -SPEED;
            directionChanged = true;
        }

        if (y <= 0) {
            y = 0;
            dy = SPEED;
            directionChanged = true;
        }

        if (directionChanged) {
            changeColor();
        }
    }

    private void changeColor() {
        colorIndex = (colorIndex + 1) % colors.length;
        currentColor = colors[colorIndex];
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setColor(currentColor);
        g.fillRect(x, y, SQUARE_SIZE, SQUARE_SIZE);

        g.setColor(Color.BLACK);
        g.drawRect(x, y, SQUARE_SIZE, SQUARE_SIZE);
    }

    public void toggleAnimation() {
        if (isRunning) {
            timer.stop();
            isRunning = false;
        } else {
            timer.start();
            isRunning = true;
        }
    }

    public boolean isRunning() {
        return isRunning;
    }

    public void reset() {
        x = 0;
        y = 0;
        dx = SPEED;
        dy = SPEED;
        colorIndex = 0;
        currentColor = colors[0];
        repaint();
    }
}
