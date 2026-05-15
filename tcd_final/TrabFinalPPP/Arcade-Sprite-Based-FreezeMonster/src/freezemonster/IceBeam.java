package freezemonster;

import spriteframework.Sprite;

public class IceBeam extends Sprite {
    private int speed = 6; // Aumentei um pouco a velocidade

    public IceBeam(int x, int y) {
        // *** CORRIGIDO para usar ray.png e pasta /images/ ***
        loadImage("/images/ray.png");
        if (getImage() == null) {
            System.err.println("Falha ao carregar imagem do raio: /images/ray.png");
            width = 5; // Exemplo
            height = 15; // Exemplo
        }
        // Posição inicial é definida externamente (no método fire de Woody)
        setX(x);
        setY(y);
    }

    // Move o raio para cima
    public void move() {
        y -= speed;
        // Marca como invisível se saiu da tela pelo topo
        if (y + getHeight() < 0) { // Verifica se saiu completamente
            setVisible(false);
        }
    }
}
