package freezemonster;

import spriteframework.MainFrame;
import spriteframework.AbstractBoard;
import java.awt.EventQueue;
import freezemonster.FreezeMonsterBoard;

/**
 * Classe principal que inicia o jogo Freeze Monster.
 */
public class FreezeMonster extends MainFrame {

    /**
     * Construtor da janela principal do jogo.
     */
    public FreezeMonster() {
        super("Freeze Monster"); // Define o título da janela

        add(createBoard());      // Adiciona o painel do jogo (Board)

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        setLocationRelativeTo(null); // Centraliza a janela
        setVisible(true);            // Torna visível
    }

    /**
     * Cria o painel de jogo específico do FreezeMonster.
     */
    @Override
    protected AbstractBoard createBoard() {
        return new FreezeMonsterBoard();
    }

    /**
     * Metodo principal - inicia o jogo na Event Dispatch Thread.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(() -> new FreezeMonster());
    }
}
