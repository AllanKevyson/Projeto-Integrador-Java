public class Main {
    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {
            // Instancia e mostra a tela
            view.TelaLogin login = new view.TelaLogin();
            login.setVisible(true);
        });
    }
}