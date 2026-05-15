package spaceinvaders.sprite;

import spriteframework.BadSprite;

public class Alien extends BadSprite {
    public Alien(int x, int y) {
        super();
        this.x = x;
        this.y = y;
        loadImage("/images/alien.png");
        getImageDimensions();
    }

    @Override
    public void move() {
        if (!destroyed) {
            x += speed;
        }
    }

    @Override
    public void act() {
        super.act();
        // Comportamento específico do Alien
    }
}