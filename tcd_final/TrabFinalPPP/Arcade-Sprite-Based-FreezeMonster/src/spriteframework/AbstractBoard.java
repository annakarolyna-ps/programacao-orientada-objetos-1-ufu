package spriteframework;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public abstract class AbstractBoard extends JPanel implements ActionListener {
    protected Timer timer;
    protected boolean inGame = true;
    protected String message = "Game Over";

    public AbstractBoard() {
        initBoard();
    }

    private void initBoard() {
        setFocusable(true);
        setBackground(Color.BLACK);
        setDoubleBuffered(true);

        timer = new Timer(Commons.DELAY, this);
        timer.start();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        doDrawing(g);
    }

    protected abstract void doDrawing(Graphics g);

    @Override
    public void actionPerformed(ActionEvent e) {
        inGame();
        updateGame();
        repaint();
    }

    private void inGame() {
        if (!inGame) {
            timer.stop();
        }
    }

    protected abstract void updateGame();
}