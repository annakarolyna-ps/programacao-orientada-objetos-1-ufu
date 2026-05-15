package freezemonster;

import spriteframework.Commons;
import spriteframework.BadSprite;
import java.util.Random;

public class Monster extends BadSprite {
    private Random random = new Random();
    private int speedX;
    private int speedY;

    public Monster(int x, int y) {
        // Chama super() (construtor de BadSprite -> Sprite)
        super();

        // Carrega a imagem específica do monstro.
        // loadImage agora define width e height corretamente.
        loadImage("/images/monster1.png"); // Ou outra imagem de monstro

        // Define posição inicial
        setX(x);
        setY(y);

        // Define velocidade inicial
        do {
            speedX = random.nextInt(3) - 1;
            speedY = random.nextInt(3) - 1;
        } while (speedX == 0 && speedY == 0);
    }

    @Override
    public void move() {
        x += speedX;
        y += speedY;

        // Ricochete (usa getWidth() e getHeight() que agora devem estar corretos)
        boolean hitWall = false;
        if (x <= 0) {
            x = 0; speedX = Math.abs(speedX); if (speedX == 0) speedX = 1; hitWall = true;
        } else if (x >= Commons.BOARD_WIDTH - getWidth()) {
            x = Commons.BOARD_WIDTH - getWidth(); speedX = -Math.abs(speedX); if (speedX == 0) speedX = -1; hitWall = true;
        }
        if (y <= 0) {
            y = 0; speedY = Math.abs(speedY); if (speedY == 0) speedY = 1; hitWall = true;
        } else if (y >= Commons.GROUND - getHeight()) {
            y = Commons.GROUND - getHeight(); speedY = -Math.abs(speedY); if (speedY == 0) speedY = -1; hitWall = true;
        }

        // Mudança aleatória de direção
        if (hitWall || random.nextInt(150) < 1) {
            int oldSpeedX = speedX; int oldSpeedY = speedY;
            do { speedX = random.nextInt(3) - 1; speedY = random.nextInt(3) - 1; } while (speedX == 0 && speedY == 0);
            if (!hitWall && speedX == -oldSpeedX && speedY == -oldSpeedY && random.nextInt(3) > 0) {
                do { speedX = random.nextInt(3) - 1; speedY = random.nextInt(3) - 1; } while (speedX == 0 && speedY == 0);
            }
        }
    }
}