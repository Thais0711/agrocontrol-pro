import javax.swing.*;

public class MainAgricola {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SistemaAgricola sistema = new SistemaAgricola();
            sistema.carregarDeArquivo("producoes.txt");

            if (sistema.getProducoes().isEmpty()) {
                sistema.adicionarProducao(new Producao("2025/2026", "Soja", 120, 3500, 180000, 95));
                sistema.adicionarProducao(new Producao("2025/2026", "Milho", 80, 2200, 110000, 70));
                sistema.adicionarProducao(new Producao("2025/2026", "Algodão", 60, 900, 95000, 210));
            }

            PainelAgricola painel = new PainelAgricola(sistema);
            painel.setVisible(true);
        });
    }
}