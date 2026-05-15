package freezemonster;

import freezemonster.Woody;
import freezemonster.Monster;
import freezemonster.IceBeam;
import spriteframework.Sprite;

import spriteframework.AbstractBoard;
import spriteframework.Commons;
import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;

public class FreezeMonsterBoard extends AbstractBoard {

    // --- Constantes do Jogo ---
    private static final int WOODY_START_X = Commons.BOARD_WIDTH / 2 - 15; // Ajuste conforme largura de Woody
    private static final int WOODY_START_Y = Commons.GROUND - 40; // Ajuste conforme altura de Woody
    private static final int NUMBER_OF_MONSTERS = 5; // Número inicial de monstros

    // --- Variáveis de Instância / Campos ---
    private Image background;
    private Woody woody;
    private LinkedList<Monster> monsters;
    private Random random = new Random();

    // --- Construtor ---
    public FreezeMonsterBoard() {
        super(); // Chama construtor de AbstractBoard
        initGame(); // Inicializa os elementos do jogo
    }

    // --- Inicialização do Jogo ---
    private void initGame() {
        addKeyListener(new TAdapter()); // Adiciona listener de teclado
        setFocusable(true);             // Permite receber foco para teclas
        setBackground(Color.CYAN);      // Fundo padrão se imagem falhar

        loadBackgroundImage(); // Carrega imagem de fundo

        woody = new Woody(WOODY_START_X, WOODY_START_Y); // Cria jogador
        monsters = new LinkedList<>(); // Cria lista de monstros
        createMonsters(); // Adiciona monstros à lista

        // timer é iniciado na classe AbstractBoard
    }

    // --- Carregamento da Imagem de Fundo ---
    private void loadBackgroundImage() {
        String imagePath = "/images/background.png"; // Caminho da imagem de fundo
        try {
            java.net.URL imgUrl = getClass().getResource(imagePath);
            if (imgUrl == null) {
                System.err.println("Erro Crítico: Recurso de imagem não encontrado no classpath: " + imagePath);
                background = null;
                return;
            }
            ImageIcon ii = new ImageIcon(imgUrl);
            background = ii.getImage();
            if (background == null || background.getWidth(null) <= 0) {
                System.err.println("Erro: Imagem carregada como null ou inválida a partir de: " + imagePath);
                background = null;
            } else {
                System.out.println("Imagem de fundo carregada com sucesso: " + imagePath); // Confirmação
            }
        } catch (Exception e) {
            System.err.println("Exceção durante o carregamento da imagem de fundo: " + imagePath);
            e.printStackTrace();
            background = null;
        }
    }

    // --- Criação dos Monstros ---
    private void createMonsters() {
        monsters.clear(); // Limpa lista antiga se estiver reiniciando
        System.out.println("Criando " + NUMBER_OF_MONSTERS + " monstros..."); // Log
        for (int i = 0; i < NUMBER_OF_MONSTERS; i++) {
            // Gera posição inicial aleatória (tentar mais para o topo)
            int startX = random.nextInt(Commons.BOARD_WIDTH - 60) + 20;
            int startY = random.nextInt(Commons.BOARD_HEIGHT / 4) + 10; // *** Tenta gerar mais alto ***

            System.out.println("  - Monstro " + (i+1) + " em (" + startX + ", " + startY + ")"); // Log posição
            monsters.add(new Monster(startX, startY));
        }
    }

    // --- Desenho Principal ---
    @Override
    protected void doDrawing(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;

        // Desenha fundo
        if (background != null) {
            g2d.drawImage(background, 0, 0, Commons.BOARD_WIDTH, Commons.BOARD_HEIGHT, this);
        } else {
            g2d.setColor(Color.LIGHT_GRAY);
            g2d.fillRect(0, 0, Commons.BOARD_WIDTH, Commons.BOARD_HEIGHT);
            g2d.setColor(Color.RED);
            g2d.setFont(new Font("SansSerif", Font.BOLD, 16));
            g2d.drawString("Erro ao carregar background.png!", 50, 50);
        }

        // Desenha jogador
        if (woody != null && woody.isVisible()) {
            g2d.drawImage(woody.getImage(), woody.getX(), woody.getY(), this);
        } else if (woody == null) {
            g2d.setColor(Color.RED);
            g2d.drawString("Woody não inicializado!", 50, 70);
        }

        // Desenha monstros
        if (monsters != null) {
            for (Monster monster : monsters) {
                if (monster.isVisible()) {
                    g2d.drawImage(monster.getImage(), monster.getX(), monster.getY(), this);
                }
            }
        }

        // Desenha raios de gelo
        if (woody != null && woody.getIceBeams() != null) {
            for (IceBeam beam : woody.getIceBeams()) {
                if (beam.isVisible()) {
                    g2d.drawImage(beam.getImage(), beam.getX(), beam.getY(), this);
                }
            }
        }

        // Desenha mensagem de fim de jogo
        if (!inGame) {
            drawGameOver(g2d);
        }

        Toolkit.getDefaultToolkit().sync(); // Sincroniza buffer gráfico
    }

    // --- Desenha Mensagem Fim de Jogo ---
    private void drawGameOver(Graphics g) {
        Font smallFont = new Font("Helvetica", Font.BOLD, 16);
        FontMetrics fontMetrics = getFontMetrics(smallFont);
        g.setColor(Color.WHITE);
        g.setFont(smallFont);
        String msg = message;
        int x = (Commons.BOARD_WIDTH - fontMetrics.stringWidth(msg)) / 2;
        int y = Commons.BOARD_HEIGHT / 2;
        g.setColor(Color.BLACK);
        g.drawString(msg, x + 1, y + 1); // Sombra
        g.setColor(Color.WHITE);
        g.drawString(msg, x, y); // Texto
    }

    // --- Atualização do Estado do Jogo ---
    @Override
    protected void updateGame() {
        if (!inGame) {
            // Se o jogo já terminou, apenas para o timer (se ainda estiver rodando)
            if (timer.isRunning()) { // Evita chamar stop() repetidamente
                timer.stop();
                System.out.println("DEBUG: Timer parado porque inGame é false."); // Log
            }
            return; // Não atualiza mais nada
        }

        // Atualiza jogador
        if (woody != null) {
            woody.move(); // Chama o método move() de Woody
        }

        // Atualiza monstros
        if (monsters != null) {
            for (Monster monster : monsters) {
                if (monster.isVisible()){
                    monster.move();
                }
            }
        }

        // Atualiza raios de gelo
        if (woody != null && woody.getIceBeams() != null) {
            List<IceBeam> beams = woody.getIceBeams();
            for(IceBeam beam : beams){
                if (beam.isVisible()) {
                    beam.move();
                }
            }
            beams.removeIf(beam -> !beam.isVisible());
        }

        // Verifica colisões (onde o Game Over pode ser acionado)
        checkCollisions();

        // Opcional: Verificar outras condições de fim de jogo
    }

    // --- Verificação de Colisões ---
    private void checkCollisions() {
        // Não faz nada se os elementos essenciais não foram inicializados
        if (woody == null || monsters == null || woody.getIceBeams() == null) {
            return;
        }

        // 1. Colisão: Raio de Gelo vs Monstro
        List<IceBeam> beams = woody.getIceBeams();
        for (IceBeam beam : beams) {
            if (!beam.isVisible()) continue; // Pula raios já invisíveis

            Rectangle beamBounds = beam.getBounds();

            for (Monster monster : monsters) {
                if (!monster.isVisible()) continue; // Pula monstros já congelados/invisíveis

                Rectangle monsterBounds = monster.getBounds();

                if (beamBounds.intersects(monsterBounds)) {
                    beam.setVisible(false);     // Raio some ao colidir
                    monster.setVisible(false);  // Monstro some (representa congelamento)
                    break; // Raio atinge apenas um monstro
                }
            }
        }

        // 2. Colisão: Monstro vs Woody
        if (woody.isVisible() && inGame) { // Adiciona checagem de inGame aqui também
            Rectangle woodyBounds = woody.getBounds();

            for (Monster monster : monsters) {
                if (!monster.isVisible() || !inGame) continue;

                Rectangle monsterBounds = monster.getBounds();

                if (monsterBounds.intersects(woodyBounds)) {
                    // Define o estado de fim de jogo
                    woody.setVisible(false); // Woody desaparece
                    inGame = false;         // Define o estado do jogo como terminado
                    message = "Game Over!"; // Define a mensagem final
                    break;
                }
            }
        }
    }

    // --- Listener de Teclado Interno ---
// --- Listener de Teclado Interno ---
    private class TAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            if (woody == null || !inGame) return;

            int key = e.getKeyCode();
            if (key == KeyEvent.VK_LEFT) {
                woody.moveLeft(); // Movimento para a esquerda
            } else if (key == KeyEvent.VK_RIGHT) {
                woody.moveRight(); // Movimento para a direita
            } else if (key == KeyEvent.VK_UP) {
                woody.moveUp(); // Movimento para cima
            } else if (key == KeyEvent.VK_DOWN) {
                woody.moveDown(); // Movimento para baixo
            } else if (key == KeyEvent.VK_SPACE) {
                woody.shootIceBeam(); // Dispara raio de gelo
            }
        }

        @Override
        public void keyReleased(KeyEvent e) {
            int key = e.getKeyCode();
            if (key == KeyEvent.VK_LEFT || key == KeyEvent.VK_RIGHT) {
                woody.stopMoving(); // Para o movimento horizontal
            } else if (key == KeyEvent.VK_UP || key == KeyEvent.VK_DOWN) {
                woody.stopMoving(); // Para o movimento vertical
            }
        }
    }

}
