package spaceinvaders;

import spriteframework.MainFrame;
import spriteframework.AbstractBoard;

public class SpaceInvadersGame extends MainFrame {
    public SpaceInvadersGame() {
        super("Space Invaders");
        add(createBoard());
        setVisible(true);
    }

    @Override
    protected AbstractBoard createBoard() {
        return new SpaceInvadersBoard();
    }

    public static void main(String[] args) {
        new SpaceInvadersGame();
    }
}