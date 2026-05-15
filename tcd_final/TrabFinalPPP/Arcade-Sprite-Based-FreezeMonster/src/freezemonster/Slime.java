package freezemonster;

import spriteframework.Commons;
import spriteframework.BadSprite;

public class Slime extends BadSprite {

    private static final int SLIME_SPEED = 2; // Velocidade de queda do slime

    public Slime(int x, int y) {
        // *** Assumindo que slime.png existe na pasta /images/ ***
        loadImage("/images/slime.png");
        if (getImage() == null) {
            System.err.println("Falha ao carregar imagem do Slime: /images/slime.png");
            width = 20; height = 20; // Fallback
        }
        setX(x);
        setY(y);
    }

    @Override
    public void move() {
        // Move o slime para baixo
        y += SLIME_SPEED;
        // Se passou do chão (ou saiu da tela por baixo), marca como invisível
        if (y > Commons.BOARD_HEIGHT) { // Ou Commons.GROUND se você quer que desapareçam no chão
            setVisible(false);
        }
    }
}