package spaceinvaders;

import spriteframework.AbstractBoard;
import spriteframework.Commons;
import spriteframework.Player; // Importa o Player do framework
import spaceinvaders.sprite.Alien;
import spaceinvaders.sprite.Bomb;
import spaceinvaders.sprite.Shot;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter; // Importa KeyAdapter para o listener de teclado
import java.awt.event.KeyEvent;   // Importa KeyEvent
import java.util.LinkedList;
// import java.util.Random; // Descomente se for usar bombas aleatórias

public class SpaceInvadersBoard extends AbstractBoard {

    private Player player; // Usa o Player do framework
    private Shot shot;
    private LinkedList<Alien> aliens;
    private LinkedList<Bomb> bombs; // Mantido para uso futuro (bombas)
    private int direction = -1; // Direção inicial dos aliens
    private int deaths = 0;     // Contador de aliens destruídos

    // Constantes específicas do jogo
    private static final int ALIEN_INIT_X = 150;
    private static final int ALIEN_INIT_Y = 5;
    private static final int GO_DOWN = 15; // Quantos pixels os aliens descem
    private static final int NUMBER_OF_ALIENS = 24;
    private static final int SHOT_SPEED = 4; // Velocidade do tiro do jogador

    // Construtor: Inicializa o tabuleiro do jogo
    public SpaceInvadersBoard() {
        super(); // Chama o construtor de AbstractBoard (que chama initBoard)
        initGame(); // Chama o método para configurar os elementos específicos deste jogo
    }

    // Método para inicializar os componentes do jogo Space Invaders
    private void initGame() {
        addKeyListener(new TAdapter()); // Adiciona o listener para eventos de teclado
        setFocusable(true);             // Permite que o painel receba foco para capturar teclas
        setBackground(Color.BLACK);     // Define a cor de fundo

        // Cria os sprites do jogo
        createPlayer();
        createBadSprites(); // Cria os aliens
        createOtherSprites(); // Cria o tiro (inicialmente invisível)

        // O timer já é iniciado no método initBoard() da classe AbstractBoard
    }

    // --- Métodos de Criação de Sprites (Sem @Override) ---

    // Cria o jogador
    // Não precisa de @Override pois não existe na classe pai
    protected void createPlayer() {
        player = new Player(); // Usa o construtor do Player do framework
        // O construtor do Player já carrega a imagem padrão e define a posição inicial
        // Se precisar de uma imagem ou posição diferente, ajuste aqui:
        // player.loadImage("/images/player_custom.png");
        // player.setX(posiçãoX);
        // player.setY(posiçãoY);
    }

    // Cria os aliens (BadSprites)
    // Não precisa de @Override
    protected void createBadSprites() {
        aliens = new LinkedList<>();
        bombs = new LinkedList<>(); // Inicializa a lista de bombas (mesmo que não usada ainda)

        // Cria a grade de aliens
        for (int i = 0; i < 4; i++) { // 4 linhas
            for (int j = 0; j < 6; j++) { // 6 colunas
                Alien alien = new Alien(ALIEN_INIT_X + 18 * j, ALIEN_INIT_Y + 18 * i);
                aliens.add(alien); // Adiciona à lista local 'aliens'
                // getBadSprites().add(alien); // Removido - Não existe no framework
            }
        }
    }

    // Cria outros sprites (neste caso, o tiro inicial)
    // Não precisa de @Override
    protected void createOtherSprites() {
        // Inicializa o tiro fora da tela e invisível
        shot = new Shot(-1, -1);
        shot.setVisible(false);
    }

    // --- Método Principal de Desenho ---

    @Override // Este método SOBRESCREVE o método abstrato de AbstractBoard
    public void doDrawing(Graphics g) {
        // Converte para Graphics2D para melhor controle (opcional, mas recomendado)
        Graphics2D g2d = (Graphics2D) g;
        // Melhora a qualidade da renderização (opcional)
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);

        // Desenha o fundo (preenche com a cor preta)
        g2d.setColor(Color.BLACK);
        g2d.fillRect(0, 0, Commons.BOARD_WIDTH, Commons.BOARD_HEIGHT);

        // Desenha a linha do chão
        g2d.setColor(Color.GREEN);
        g2d.drawLine(0, Commons.GROUND, Commons.BOARD_WIDTH, Commons.GROUND);

        // Desenha o Jogador (substitui a chamada inexistente drawSprites)
        if (player != null && player.isVisible()) {
            g2d.drawImage(player.getImage(), player.getX(), player.getY(), this);
        }

        // Desenha os Aliens (substitui a chamada inexistente drawSprites)
        for (Alien alien : aliens) {
            if (alien != null && alien.isVisible()) {
                g2d.drawImage(alien.getImage(), alien.getX(), alien.getY(), this);
            }
        }

        // Desenha o Tiro (substitui a chamada inexistente drawOtherSprites dentro de doDrawing)
        if (shot != null && shot.isVisible()) {
            g2d.drawImage(shot.getImage(), shot.getX(), shot.getY(), this);
        }

        // Desenha as Bombas (se/quando forem implementadas)
        /*
        if (bombs != null) {
            for (Bomb bomb : bombs) {
                if (bomb != null && bomb.isVisible()) {
                    g2d.drawImage(bomb.getImage(), bomb.getX(), bomb.getY(), this);
                }
            }
        }
        */

        // Desenha a Mensagem de Fim de Jogo (substitui a chamada inexistente drawMessage)
        if (!inGame) {
            drawGameOver(g); // Chama um método auxiliar para desenhar a mensagem
        }

        // Sincroniza o buffer gráfico (importante para animações suaves)
        Toolkit.getDefaultToolkit().sync();
    }

    // Método auxiliar para desenhar a mensagem de fim de jogo
    private void drawGameOver(Graphics g) {
        String msg = message; // Usa a mensagem definida em AbstractBoard ou modificada aqui
        Font smallFont = new Font("Helvetica", Font.BOLD, 14);
        FontMetrics fontMetrics = getFontMetrics(smallFont);

        g.setColor(Color.white);
        g.setFont(smallFont);
        // Centraliza a mensagem na tela
        g.drawString(msg, (Commons.BOARD_WIDTH - fontMetrics.stringWidth(msg)) / 2,
                Commons.BOARD_HEIGHT / 2);
    }

    // --- Método Principal de Atualização do Jogo ---

    @Override // Este método SOBRESCREVE o método abstrato de AbstractBoard
    protected void updateGame() {
        // Se o jogo acabou, não faz nada
        if (!inGame) {
            timer.stop(); // Para o timer explicitamente (embora inGame() já faça isso)
            return;
        }

        // Atualiza a posição do jogador com base nas teclas pressionadas
        player.move();

        // Atualiza a posição do tiro (se visível)
        if (shot.isVisible()) {
            shot.setY(shot.getY() - SHOT_SPEED); // Move o tiro para cima
            // Se o tiro saiu da tela, torna-o invisível
            if (shot.getY() < 0) {
                shot.setVisible(false);
            }
        }

        // Atualiza a posição dos aliens
        boolean changeDirection = false;
        for (Alien alien : aliens) {
            if (alien.isVisible()) {
                // Move o alien horizontalmente
                alien.setX(alien.getX() + direction);

                // Verifica se algum alien atingiu a borda
                if ((direction == -1 && alien.getX() <= Commons.BORDER_LEFT) ||
                        (direction == 1 && alien.getX() + alien.getWidth() >= Commons.BOARD_WIDTH - Commons.BORDER_RIGHT)) {
                    changeDirection = true; // Marca que a direção precisa mudar
                }

                // Verifica se algum alien alcançou o chão (fim de jogo - derrota)
                if (alien.getY() + alien.getHeight() >= Commons.GROUND) {
                    inGame = false;
                    message = "Invasion!"; // Mensagem de derrota
                }
            }
        }

        // Se a direção precisa mudar, inverte a direção e move todos os aliens para baixo
        if (changeDirection) {
            direction *= -1; // Inverte a direção horizontal
            for (Alien alien : aliens) {
                if (alien.isVisible()) {
                    alien.setY(alien.getY() + GO_DOWN); // Move para baixo
                }
            }
        }

        // Atualiza a posição das bombas (se/quando implementado)
        /*
        if (bombs != null) {
             // Lógica para criar bombas aleatoriamente a partir dos aliens
             // Lógica para mover as bombas para baixo
        }
        */


        // Verifica colisões
        checkCollisions();

        // Verifica condição de vitória
        if (deaths >= NUMBER_OF_ALIENS) {
            inGame = false;
            message = "Game Won!"; // Mensagem de vitória
        }
    }

    // Verifica as colisões entre os sprites
    private void checkCollisions() {
        // Colisão: Tiro do jogador vs Aliens
        if (shot.isVisible()) {
            Rectangle shotBounds = shot.getBounds(); // Retângulo de colisão do tiro

            for (Alien alien : aliens) {
                if (alien.isVisible()) {
                    Rectangle alienBounds = alien.getBounds(); // Retângulo de colisão do alien

                    // Se os retângulos se interceptam
                    if (shotBounds.intersects(alienBounds)) {
                        //ImageIcon ii = new ImageIcon(getClass().getResource("/images/explosion.png"));
                        //alien.setImage(ii.getImage()); // Opcional: Mostrar explosão
                        //alien.setDying(true); // Opcional: Animação de morte
                        alien.setVisible(false); // Esconde o alien atingido
                        shot.setVisible(false);  // Esconde o tiro
                        deaths++;                // Incrementa o contador de mortos
                        break; // Sai do loop, pois o tiro só atinge um alien por vez
                    }
                }
            }
        }

        // Colisão: Aliens vs Jogador (fim de jogo - derrota)
        for (Alien alien : aliens) {
            if (alien.isVisible() && player.isVisible()) {
                Rectangle alienBounds = alien.getBounds();
                Rectangle playerBounds = player.getBounds();
                if (alienBounds.intersects(playerBounds)) {
                    //ImageIcon ii = new ImageIcon(getClass().getResource("/images/explosion.png"));
                    //player.setImage(ii.getImage()); // Opcional: Mostrar explosão
                    player.setVisible(false); // Esconde o jogador
                    inGame = false;
                    message = "Game Over"; // Mensagem de derrota
                    break; // Sai do loop
                }
            }
        }


        // Colisão: Bombas vs Jogador (se/quando implementado)
        /*
        if (bombs != null) {
            Rectangle playerBounds = player.getBounds();
            for (Bomb bomb : bombs) {
                if (bomb.isVisible() && player.isVisible()) {
                    Rectangle bombBounds = bomb.getBounds();
                    if (bombBounds.intersects(playerBounds)) {
                        // Lógica de fim de jogo ou perda de vida
                        player.setVisible(false);
                        bomb.setVisible(false);
                        inGame = false;
                        message = "Game Over";
                        break;
                    }
                }
            }
        }
        */
    }

    // --- Listener Interno para Teclado ---
    private class TAdapter extends KeyAdapter {

        @Override
        public void keyReleased(KeyEvent e) {
            // Passa o evento para o método do jogador
            player.keyReleased(e);
        }

        @Override
        public void keyPressed(KeyEvent e) {
            // Passa o evento para o método do jogador (movimento)
            player.keyPressed(e);

            // Lógica específica do jogo (atirar)
            int key = e.getKeyCode();
            if (key == KeyEvent.VK_SPACE) {
                // Só permite atirar se o tiro anterior não estiver visível
                if (inGame && !shot.isVisible()) {
                    // Cria um novo tiro na posição atual do jogador
                    // Centraliza o tiro horizontalmente em relação ao jogador
                    int shotX = player.getX() + player.getWidth() / 2 - shot.getWidth() / 2;
                    int shotY = player.getY();
                    shot = new Shot(shotX, shotY); // Reutiliza o objeto shot
                    shot.setVisible(true);
                }
            }
            // Reiniciar o jogo (opcional)
            if (!inGame && key == KeyEvent.VK_R) {
                // TODO: Adicionar lógica para reiniciar o jogo (resetar posições, score, etc.)
                // Por exemplo:
                // inGame = true;
                // message = "";
                // deaths = 0;
                // initGame(); // Pode precisar recriar tudo
                // timer.start();
            }
        }
    }
}