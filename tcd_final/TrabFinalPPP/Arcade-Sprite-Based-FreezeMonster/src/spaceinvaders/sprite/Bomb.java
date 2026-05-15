package spaceinvaders.sprite;

import spriteframework.BadSprite;

public class Bomb extends BadSprite {
    public Bomb(int x, int y) {
        super();
        this.x = x;
        this.y = y;
        this.speed = 2; // Bombas caem mais rápido
        loadImage("/images/bomb.png");
        getImageDimensions();
    }

    @Override
    public void move() {
        if (!destroyed) {
            y += speed; // Movimento vertical para baixo
        }
    }
}