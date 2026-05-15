package spaceinvaders.sprite;

import spriteframework.BadSprite;

public class Shot extends BadSprite {
    public Shot(int x, int y) {
        super();
        loadImage("/images/shot.png");
        setX(x);
        setY(y);
    }
}