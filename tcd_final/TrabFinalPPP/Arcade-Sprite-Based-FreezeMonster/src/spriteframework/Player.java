package spriteframework;

import java.awt.event.KeyEvent;

public class Player extends Sprite {
    private int dx; // Deslocamento horizontal
    private int dy; // Deslocamento vertical
    private final int SPEED = 4; // Velocidade do jogador

    public Player() {
        initPlayer();
    }

    // Inicializa o jogador
    private void initPlayer() {
        // *** Assumindo que player.png existe na pasta /images/ ***
        loadImage("/images/player.png");
        if (getImage() == null) {
            System.err.println("Falha ao carregar imagem padrão do Player: /images/player.png");
            width = 30; height=30; // Fallback
        }
        // Define posição inicial (centro horizontal, no chão)
        setX(Commons.BOARD_WIDTH / 2 - getWidth() / 2); // Centraliza baseado na largura
        setY(Commons.GROUND - getHeight()); // Posiciona acima do chão
    }

    // Atualiza a posição do jogador com base em dx e dy
    public void move() {
        x += dx;
        y += dy;

        // Impede o jogador de sair das bordas da tela
        if (x < 0) {
            x = 0;
        }
        if (x > Commons.BOARD_WIDTH - getWidth()) { // Usa getWidth()
            x = Commons.BOARD_WIDTH - getWidth();
        }
        if (y < 0) {
            y = 0;
        }
        if (y > Commons.GROUND - getHeight()) { // Usa getHeight() para não passar do chão
            y = Commons.GROUND - getHeight();
        }
    }

    // Chamado quando uma tecla é pressionada
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();

        // Define o deslocamento com base na tecla
        if (key == KeyEvent.VK_LEFT) {
            dx = -SPEED;
        }
        if (key == KeyEvent.VK_RIGHT) {
            dx = SPEED;
        }
        if (key == KeyEvent.VK_UP) {
            dy = -SPEED;
        }
        if (key == KeyEvent.VK_DOWN) {
            dy = SPEED;
        }
    }

    // Chamado quando uma tecla é solta
    public void keyReleased(KeyEvent e) {
        int key = e.getKeyCode();

        // Para o movimento horizontal se a tecla correspondente for solta
        if (key == KeyEvent.VK_LEFT || key == KeyEvent.VK_RIGHT) {
            dx = 0;
        }
        // Para o movimento vertical se a tecla correspondente for solta
        if (key == KeyEvent.VK_UP || key == KeyEvent.VK_DOWN) {
            dy = 0;
        }
    }
}