package freezemonster;

import freezemonster.IceBeam; // Ajuste o pacote conforme necessário
import spriteframework.Sprite;
import spriteframework.Commons;
import java.awt.event.KeyEvent;
import java.util.LinkedList;
import java.util.List;

public class Woody extends Sprite {

    private int dx;
    private int dy;
    private List<IceBeam> iceBeams;
    private boolean visible;

    // --- Construtor da classe Woody ---
    public Woody(int x, int y) {
        super(); // Chama o construtor sem parâmetros da classe Sprite
        this.x = x;  // Define a posição x
        this.y = y;  // Define a posição y
        iceBeams = new LinkedList<>();
        visible = true;
        dx = 0;
        dy = 0; // Inicializando movimento vertical
        loadImage("/images/woody.png"); // Carrega imagem do Woody
    }

    // --- Método para movimentação do Woody ---
    public void move() {
        x += dx;
        y += dy;

        // Limitar Woody dentro da tela (bordas)
        if (x < Commons.BORDER_LEFT) {
            x = Commons.BORDER_LEFT;
        }
        if (x > Commons.BOARD_WIDTH - 60) {
            x = Commons.BOARD_WIDTH - 60;
        }
        if (y < Commons.BORDER_TOP) {
            y = Commons.BORDER_TOP; // Limite superior
        }
        if (y > Commons.GROUND - 40) {
            y = Commons.GROUND - 40; // Limite inferior (superfície de "terra")
        }
    }

    // --- Métodos de movimento ---
    public void moveLeft() {
        dx = -1; // Move para a esquerda
    }

    public void moveRight() {
        dx = 1; // Move para a direita
    }

    public void moveUp() {
        dy = -1; // Move para cima
    }

    public void moveDown() {
        dy = 1; // Move para baixo
    }

    public void stopMoving() {
        dx = 0; // Para movimento horizontal
        dy = 0; // Para movimento vertical
    }

    // --- Método para disparar raio de gelo ---
    public void shootIceBeam() {
        iceBeams.add(new IceBeam(x + 15, y)); // Posiciona o raio de gelo à frente de Woody
    }

    // --- Getter e Setter para a lista de IceBeams ---
    public List<IceBeam> getIceBeams() {
        return iceBeams;
    }

    public void setIceBeams(List<IceBeam> iceBeams) {
        this.iceBeams = iceBeams;
    }

    // --- Verifica se o Woody está visível ---
    public boolean isVisible() {
        return visible;
    }

    public void setVisible(boolean visible) {
        this.visible = visible;
    }

    // --- Desenha Woody ---
    public void draw(java.awt.Graphics2D g2d) {
        g2d.drawImage(getImage(), getX(), getY(), null);
    }
}
