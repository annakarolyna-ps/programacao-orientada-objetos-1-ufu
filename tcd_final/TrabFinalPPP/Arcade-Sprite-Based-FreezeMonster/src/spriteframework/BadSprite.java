package spriteframework;

public class BadSprite extends Sprite {
    protected int speed;
    protected boolean destroyed;

    public BadSprite() {
        super();
        this.destroyed = false;
        this.speed = 1;
    }

    public void move() {
        // Implementação base para ser sobrescrita
        x += speed;
    }

    public boolean isDestroyed() {
        return destroyed;
    }

    public void setDestroyed(boolean destroyed) {
        this.destroyed = destroyed;
    }

    public void act() {
        // Comportamento padrão do inimigo
        if (!destroyed) {
            move();
        }
    }
}