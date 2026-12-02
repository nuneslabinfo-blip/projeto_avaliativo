package apoio;

import javax.swing.JOptionPane;

/** Caixas de diálogo padronizadas do sistema. */
public class Mensagem {

    private Mensagem() {
    }

    public static void info(String texto) {
        JOptionPane.showMessageDialog(null, texto, "Informação", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void aviso(String texto) {
        JOptionPane.showMessageDialog(null, texto, "Atenção", JOptionPane.WARNING_MESSAGE);
    }

    public static void erro(String texto) {
        JOptionPane.showMessageDialog(null, texto, "Erro", JOptionPane.ERROR_MESSAGE);
    }

    /** @return true se o usuário clicou em "Sim". */
    public static boolean confirmar(String texto) {
        return JOptionPane.showConfirmDialog(null, texto, "Confirmação",
                JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
    }
}