import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class PainelAgricola extends JFrame {
    private final SistemaAgricola sistema;

    private JTable tabela;
    private DefaultTableModel modeloTabela;

    private JLabel cardCulturas;
    private JLabel cardAreaTotal;
    private JLabel cardReceitaTotal;
    private JLabel cardLucroTotal;
    private JLabel cardMargemMedia;
    private JLabel cardProdutividadeMedia;
    private JLabel cardCustoHa;
    private JLabel cardLucroHa;

    private JTextField campoBusca;

    public PainelAgricola(SistemaAgricola sistema) {
        this.sistema = sistema;

        setTitle("AgroControl Pro - Gestão Agrícola Inteligente");
        setSize(1450, 820);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(1200, 700));

        inicializarComponentes();
        atualizarTudo();
    }

    private void inicializarComponentes() {
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(245, 247, 250));

        add(criarMenuLateral(), BorderLayout.WEST);
        add(criarConteudoPrincipal(), BorderLayout.CENTER);
    }

    private JPanel criarMenuLateral() {
        JPanel menu = new JPanel(new BorderLayout());
        menu.setPreferredSize(new Dimension(230, 0));
        menu.setBackground(new Color(27, 38, 44));

        JPanel topo = new JPanel();
        topo.setOpaque(false);
        topo.setBorder(BorderFactory.createEmptyBorder(25, 20, 25, 20));
        topo.setLayout(new BoxLayout(topo, BoxLayout.Y_AXIS));

        JLabel titulo = new JLabel("AgroControl Pro");
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Arial", Font.BOLD, 24));

        JLabel subtitulo = new JLabel("Gestão inteligente para o campo");
        subtitulo.setForeground(new Color(180, 190, 196));
        subtitulo.setFont(new Font("Arial", Font.PLAIN, 13));

        topo.add(titulo);
        topo.add(Box.createVerticalStrut(8));
        topo.add(subtitulo);

        JPanel centro = new JPanel(new GridLayout(6, 1, 0, 12));
        centro.setOpaque(false);
        centro.setBorder(BorderFactory.createEmptyBorder(20, 15, 20, 15));

        JButton btnDashboard = criarBotaoMenu("Dashboard");
        JButton btnAdicionar = criarBotaoMenu("Adicionar Produção");
        JButton btnEditar = criarBotaoMenu("Editar Produção");
        JButton btnRemover = criarBotaoMenu("Remover Produção");
        JButton btnSalvar = criarBotaoMenu("Salvar Dados");
        JButton btnAtualizar = criarBotaoMenu("Atualizar Painel");

        btnDashboard.addActionListener(e -> atualizarTudo());
        btnAdicionar.addActionListener(e -> adicionarProducao());
        btnEditar.addActionListener(e -> editarProducao());
        btnRemover.addActionListener(e -> removerProducao());
        btnSalvar.addActionListener(e -> salvarDados());
        btnAtualizar.addActionListener(e -> atualizarTudo());

        centro.add(btnDashboard);
        centro.add(btnAdicionar);
        centro.add(btnEditar);
        centro.add(btnRemover);
        centro.add(btnSalvar);
        centro.add(btnAtualizar);

        JPanel rodape = new JPanel();
        rodape.setOpaque(false);
        rodape.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));
        rodape.setLayout(new BoxLayout(rodape, BoxLayout.Y_AXIS));

        JLabel info1 = new JLabel("Gestão agrícola");
        info1.setForeground(new Color(180, 190, 196));
        info1.setFont(new Font("Arial", Font.PLAIN, 12));

        JLabel info2 = new JLabel("Indicadores por hectare");
        info2.setForeground(new Color(180, 190, 196));
        info2.setFont(new Font("Arial", Font.PLAIN, 12));

        rodape.add(info1);
        rodape.add(Box.createVerticalStrut(5));
        rodape.add(info2);

        menu.add(topo, BorderLayout.NORTH);
        menu.add(centro, BorderLayout.CENTER);
        menu.add(rodape, BorderLayout.SOUTH);

        return menu;
    }

    private JPanel criarConteudoPrincipal() {
        JPanel conteudo = new JPanel(new BorderLayout());
        conteudo.setOpaque(false);

        JPanel topo = new JPanel();
        topo.setOpaque(false);
        topo.setLayout(new BoxLayout(topo, BoxLayout.Y_AXIS));
        topo.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 20));

        topo.add(criarCabecalho());
        topo.add(Box.createVerticalStrut(18));
        topo.add(criarCards());

        conteudo.add(topo, BorderLayout.NORTH);
        conteudo.add(criarCentroComAbas(), BorderLayout.CENTER);

        return conteudo;
    }

    private JPanel criarCabecalho() {
        JPanel cabecalho = new JPanel(new BorderLayout());
        cabecalho.setOpaque(false);

        JPanel textos = new JPanel();
        textos.setOpaque(false);
        textos.setLayout(new BoxLayout(textos, BoxLayout.Y_AXIS));

        JLabel titulo = new JLabel("AgroControl Pro - Gestão Agrícola Inteligente");
        titulo.setFont(new Font("Arial", Font.BOLD, 28));
        titulo.setForeground(new Color(33, 37, 41));

        JLabel descricao = new JLabel("Controle safras, margens, produtividade e custos por hectare.");
        descricao.setFont(new Font("Arial", Font.PLAIN, 14));
        descricao.setForeground(new Color(108, 117, 125));

        textos.add(titulo);
        textos.add(Box.createVerticalStrut(6));
        textos.add(descricao);

        JPanel areaBusca = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        areaBusca.setOpaque(false);

        campoBusca = new JTextField(22);
        campoBusca.setPreferredSize(new Dimension(220, 36));
        campoBusca.setFont(new Font("Arial", Font.PLAIN, 14));

        JButton btnBuscar = criarBotaoAcao("Buscar");
        JButton btnLimpar = criarBotaoAcao("Limpar");

        btnBuscar.addActionListener(e -> buscarProducao());
        btnLimpar.addActionListener(e -> {
            campoBusca.setText("");
            atualizarTudo();
        });

        areaBusca.add(new JLabel("Pesquisar cultura:"));
        areaBusca.add(campoBusca);
        areaBusca.add(btnBuscar);
        areaBusca.add(btnLimpar);

        cabecalho.add(textos, BorderLayout.WEST);
        cabecalho.add(areaBusca, BorderLayout.EAST);

        return cabecalho;
    }

    private JPanel criarCards() {
        JPanel cards = new JPanel(new GridLayout(2, 4, 15, 15));
        cards.setOpaque(false);

        cardCulturas = new JLabel("0");
        cardAreaTotal = new JLabel("0 ha");
        cardReceitaTotal = new JLabel("R$ 0,00");
        cardLucroTotal = new JLabel("R$ 0,00");
        cardMargemMedia = new JLabel("0,00%");
        cardProdutividadeMedia = new JLabel("0,00");
        cardCustoHa = new JLabel("R$ 0,00");
        cardLucroHa = new JLabel("R$ 0,00");

        cards.add(criarCard("Culturas cadastradas", cardCulturas));
        cards.add(criarCard("Área total", cardAreaTotal));
        cards.add(criarCard("Receita total", cardReceitaTotal));
        cards.add(criarCard("Lucro total", cardLucroTotal));
        cards.add(criarCard("Margem média", cardMargemMedia));
        cards.add(criarCard("Produtividade média/ha", cardProdutividadeMedia));
        cards.add(criarCard("Custo médio/ha", cardCustoHa));
        cards.add(criarCard("Lucro médio/ha", cardLucroHa));

        return cards;
    }

    private JPanel criarCard(String titulo, JLabel valorLabel) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(230, 233, 238)),
                BorderFactory.createEmptyBorder(18, 18, 18, 18)
        ));

        JLabel tituloLabel = new JLabel(titulo);
        tituloLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        tituloLabel.setForeground(new Color(108, 117, 125));

        valorLabel.setFont(new Font("Arial", Font.BOLD, 21));
        valorLabel.setForeground(new Color(33, 37, 41));

        JLabel rodape = new JLabel("Indicador atualizado");
        rodape.setFont(new Font("Arial", Font.PLAIN, 12));
        rodape.setForeground(new Color(160, 167, 175));

        card.add(tituloLabel, BorderLayout.NORTH);
        card.add(valorLabel, BorderLayout.CENTER);
        card.add(rodape, BorderLayout.SOUTH);

        return card;
    }

    private JTabbedPane criarCentroComAbas() {
        JTabbedPane abas = new JTabbedPane();
        abas.setFont(new Font("Arial", Font.BOLD, 14));
        abas.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));

        abas.addTab("Produções", criarPainelTabela());
        abas.addTab("Gráfico Produção", criarPainelGrafico("PRODUCAO"));
        abas.addTab("Gráfico Lucro", criarPainelGrafico("LUCRO"));

        return abas;
    }

    private JPanel criarPainelTabela() {
        JPanel area = new JPanel(new BorderLayout());
        area.setBackground(Color.WHITE);
        area.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(230, 233, 238)),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        JLabel titulo = new JLabel("Controle de Produções");
        titulo.setFont(new Font("Arial", Font.BOLD, 20));
        titulo.setForeground(new Color(33, 37, 41));
        titulo.setBorder(BorderFactory.createEmptyBorder(0, 0, 12, 0));

        modeloTabela = new DefaultTableModel(
                new Object[]{
                        "Safra", "Cultura", "Área (ha)", "Produção", "Custo",
                        "Preço Venda", "Receita", "Lucro", "Margem %",
                        "Prod./ha", "Custo/ha", "Lucro/ha"
                }, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabela = new JTable(modeloTabela);
        estilizarTabela(tabela);

        JScrollPane scrollPane = new JScrollPane(tabela);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());

        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        botoes.setOpaque(false);
        botoes.setBorder(BorderFactory.createEmptyBorder(15, 0, 0, 0));

        JButton btnAdicionar = criarBotaoAcao("Adicionar");
        JButton btnEditar = criarBotaoAcao("Editar");
        JButton btnRemover = criarBotaoAcao("Remover");
        JButton btnSalvar = criarBotaoAcao("Salvar");
        JButton btnAtualizar = criarBotaoAcao("Atualizar");

        btnAdicionar.addActionListener(e -> adicionarProducao());
        btnEditar.addActionListener(e -> editarProducao());
        btnRemover.addActionListener(e -> removerProducao());
        btnSalvar.addActionListener(e -> salvarDados());
        btnAtualizar.addActionListener(e -> atualizarTudo());

        botoes.add(btnAdicionar);
        botoes.add(btnEditar);
        botoes.add(btnRemover);
        botoes.add(btnSalvar);
        botoes.add(btnAtualizar);

        area.add(titulo, BorderLayout.NORTH);
        area.add(scrollPane, BorderLayout.CENTER);
        area.add(botoes, BorderLayout.SOUTH);

        return area;
    }

    private JPanel criarPainelGrafico(String tipo) {
        JPanel area = new JPanel(new BorderLayout());
        area.setBackground(Color.WHITE);
        area.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(230, 233, 238)),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        String tituloTexto = tipo.equals("PRODUCAO")
                ? "Gráfico de Produção por Cultura"
                : "Gráfico de Lucro por Cultura";

        JLabel titulo = new JLabel(tituloTexto);
        titulo.setFont(new Font("Arial", Font.BOLD, 20));
        titulo.setForeground(new Color(33, 37, 41));
        titulo.setBorder(BorderFactory.createEmptyBorder(0, 0, 12, 0));

        JPanel grafico = new GraficoAgricolaPanel(tipo);

        area.add(titulo, BorderLayout.NORTH);
        area.add(grafico, BorderLayout.CENTER);

        return area;
    }

    private void estilizarTabela(JTable tabela) {
        tabela.setRowHeight(30);
        tabela.setFont(new Font("Arial", Font.PLAIN, 12));
        tabela.setSelectionBackground(new Color(220, 235, 252));
        tabela.setSelectionForeground(Color.BLACK);
        tabela.setGridColor(new Color(235, 238, 242));
        tabela.setShowHorizontalLines(true);
        tabela.setShowVerticalLines(false);
        tabela.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        tabela.getTableHeader().setBackground(new Color(248, 249, 250));
        tabela.getTableHeader().setForeground(new Color(52, 58, 64));
        tabela.getTableHeader().setReorderingAllowed(false);
    }

    private JButton criarBotaoMenu(String texto) {
        JButton botao = new JButton(texto);
        botao.setFocusPainted(false);
        botao.setBackground(new Color(42, 54, 59));
        botao.setForeground(Color.WHITE);
        botao.setFont(new Font("Arial", Font.BOLD, 14));
        botao.setBorder(BorderFactory.createEmptyBorder(14, 18, 14, 18));
        botao.setHorizontalAlignment(SwingConstants.LEFT);
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return botao;
    }

    private JButton criarBotaoAcao(String texto) {
        JButton botao = new JButton(texto);
        botao.setFocusPainted(false);
        botao.setBackground(new Color(46, 125, 50));
        botao.setForeground(Color.WHITE);
        botao.setFont(new Font("Arial", Font.BOLD, 13));
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return botao;
    }

    private void atualizarTudo() {
        atualizarTabela();
        atualizarCards();
        repaint();
    }

    private void atualizarTabela() {
        modeloTabela.setRowCount(0);

        for (Producao p : sistema.getProducoes()) {
            modeloTabela.addRow(new Object[]{
                    p.getSafra(),
                    p.getCultura(),
                    String.format("%.2f", p.getArea()),
                    String.format("%.2f", p.getProducao()),
                    "R$ " + String.format("%.2f", p.getCusto()),
                    "R$ " + String.format("%.2f", p.getPrecoVenda()),
                    "R$ " + String.format("%.2f", p.getReceita()),
                    "R$ " + String.format("%.2f", p.getLucro()),
                    String.format("%.2f%%", p.getMargem()),
                    String.format("%.2f", p.getProdutividadePorHectare()),
                    "R$ " + String.format("%.2f", p.getCustoPorHectare()),
                    "R$ " + String.format("%.2f", p.getLucroPorHectare())
            });
        }
    }

    private void atualizarCards() {
        cardCulturas.setText(String.valueOf(sistema.getTotalCulturas()));
        cardAreaTotal.setText(String.format("%.2f ha", sistema.getAreaTotal()));
        cardReceitaTotal.setText("R$ " + String.format("%.2f", sistema.getReceitaTotal()));
        cardLucroTotal.setText("R$ " + String.format("%.2f", sistema.getLucroTotal()));
        cardMargemMedia.setText(String.format("%.2f%%", sistema.getMargemMedia()));
        cardProdutividadeMedia.setText(String.format("%.2f", sistema.getProdutividadeMedia()));
        cardCustoHa.setText("R$ " + String.format("%.2f", sistema.getCustoMedioPorHectare()));
        cardLucroHa.setText("R$ " + String.format("%.2f", sistema.getLucroMedioPorHectare()));
    }

    private void buscarProducao() {
        String termo = campoBusca.getText().trim().toLowerCase();
        modeloTabela.setRowCount(0);

        for (Producao p : sistema.getProducoes()) {
            if (p.getCultura().toLowerCase().contains(termo) ||
                p.getSafra().toLowerCase().contains(termo)) {

                modeloTabela.addRow(new Object[]{
                        p.getSafra(),
                        p.getCultura(),
                        String.format("%.2f", p.getArea()),
                        String.format("%.2f", p.getProducao()),
                        "R$ " + String.format("%.2f", p.getCusto()),
                        "R$ " + String.format("%.2f", p.getPrecoVenda()),
                        "R$ " + String.format("%.2f", p.getReceita()),
                        "R$ " + String.format("%.2f", p.getLucro()),
                        String.format("%.2f%%", p.getMargem()),
                        String.format("%.2f", p.getProdutividadePorHectare()),
                        "R$ " + String.format("%.2f", p.getCustoPorHectare()),
                        "R$ " + String.format("%.2f", p.getLucroPorHectare())
                });
            }
        }
    }

    private void adicionarProducao() {
        try {
            String safra = JOptionPane.showInputDialog(this, "Digite a safra (ex: 2025/2026):");
            if (safra == null || safra.trim().isEmpty()) return;

            String cultura = JOptionPane.showInputDialog(this, "Digite o nome da cultura:");
            if (cultura == null || cultura.trim().isEmpty()) return;

            String areaTexto = JOptionPane.showInputDialog(this, "Digite a área plantada (ha):");
            if (areaTexto == null) return;
            double area = Double.parseDouble(areaTexto.replace(",", "."));

            String producaoTexto = JOptionPane.showInputDialog(this, "Digite a produção total:");
            if (producaoTexto == null) return;
            double producao = Double.parseDouble(producaoTexto.replace(",", "."));

            String custoTexto = JOptionPane.showInputDialog(this, "Digite o custo total:");
            if (custoTexto == null) return;
            double custo = Double.parseDouble(custoTexto.replace(",", "."));

            String precoTexto = JOptionPane.showInputDialog(this, "Digite o preço de venda por unidade:");
            if (precoTexto == null) return;
            double preco = Double.parseDouble(precoTexto.replace(",", "."));

            sistema.adicionarProducao(new Producao(safra, cultura, area, producao, custo, preco));
            atualizarTudo();

            JOptionPane.showMessageDialog(this, "Produção cadastrada com sucesso.");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Digite valores numéricos válidos.");
        }
    }

    private void editarProducao() {
        int linha = tabela.getSelectedRow();

        if (linha == -1) {
            JOptionPane.showMessageDialog(this, "Selecione uma produção na tabela.");
            return;
        }

        int indice = tabela.convertRowIndexToModel(linha);
        Producao p = sistema.getProducoes().get(indice);

        try {
            String safra = JOptionPane.showInputDialog(this, "Editar safra:", p.getSafra());
            if (safra == null || safra.trim().isEmpty()) return;

            String cultura = JOptionPane.showInputDialog(this, "Editar cultura:", p.getCultura());
            if (cultura == null || cultura.trim().isEmpty()) return;

            String areaTexto = JOptionPane.showInputDialog(this, "Editar área:", p.getArea());
            if (areaTexto == null) return;
            double area = Double.parseDouble(areaTexto.replace(",", "."));

            String producaoTexto = JOptionPane.showInputDialog(this, "Editar produção:", p.getProducao());
            if (producaoTexto == null) return;
            double producao = Double.parseDouble(producaoTexto.replace(",", "."));

            String custoTexto = JOptionPane.showInputDialog(this, "Editar custo:", p.getCusto());
            if (custoTexto == null) return;
            double custo = Double.parseDouble(custoTexto.replace(",", "."));

            String precoTexto = JOptionPane.showInputDialog(this, "Editar preço de venda:", p.getPrecoVenda());
            if (precoTexto == null) return;
            double preco = Double.parseDouble(precoTexto.replace(",", "."));

            p.setSafra(safra);
            p.setCultura(cultura);
            p.setArea(area);
            p.setProducao(producao);
            p.setCusto(custo);
            p.setPrecoVenda(preco);

            atualizarTudo();
            JOptionPane.showMessageDialog(this, "Produção atualizada com sucesso.");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Digite valores válidos.");
        }
    }

    private void removerProducao() {
        int linha = tabela.getSelectedRow();

        if (linha == -1) {
            JOptionPane.showMessageDialog(this, "Selecione uma produção para remover.");
            return;
        }

        int confirmacao = JOptionPane.showConfirmDialog(
                this,
                "Deseja remover a produção selecionada?",
                "Confirmar remoção",
                JOptionPane.YES_NO_OPTION
        );

        if (confirmacao == JOptionPane.YES_OPTION) {
            int indice = tabela.convertRowIndexToModel(linha);
            sistema.removerProducao(indice);
            atualizarTudo();
            JOptionPane.showMessageDialog(this, "Produção removida com sucesso.");
        }
    }

    private void salvarDados() {
        sistema.salvarEmArquivo("producoes.txt");
        JOptionPane.showMessageDialog(this, "Dados salvos com sucesso em producoes.txt");
    }

    class GraficoAgricolaPanel extends JPanel {
        private final String tipo;

        public GraficoAgricolaPanel(String tipo) {
            this.tipo = tipo;
            setBackground(Color.WHITE);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            if (sistema.getProducoes().isEmpty()) {
                g2.setColor(new Color(90, 96, 105));
                g2.setFont(new Font("Arial", Font.PLAIN, 14));
                g2.drawString("Nenhum dado cadastrado para exibir no gráfico.", 30, 40);
                return;
            }

            int largura = getWidth();
            int altura = getHeight();

            int margemEsquerda = 60;
            int margemInferior = 60;
            int margemSuperior = 30;
            int margemDireita = 30;

            int areaLargura = largura - margemEsquerda - margemDireita;
            int areaAltura = altura - margemSuperior - margemInferior;

            double maxValor = 1;

            for (Producao p : sistema.getProducoes()) {
                double valor = tipo.equals("PRODUCAO") ? p.getProducao() : p.getLucro();
                if (valor > maxValor) {
                    maxValor = valor;
                }
            }

            g2.setColor(new Color(210, 214, 220));
            g2.drawLine(margemEsquerda, margemSuperior, margemEsquerda, margemSuperior + areaAltura);
            g2.drawLine(margemEsquerda, margemSuperior + areaAltura, margemEsquerda + areaLargura, margemSuperior + areaAltura);

            int quantidade = sistema.getProducoes().size();
            int larguraBarra = Math.max(45, areaLargura / Math.max(quantidade * 2, 1));
            int espacamento = larguraBarra / 2;
            int x = margemEsquerda + 20;

            for (Producao p : sistema.getProducoes()) {
                double valor = tipo.equals("PRODUCAO") ? p.getProducao() : p.getLucro();
                int alturaBarra = (int) ((valor / maxValor) * (areaAltura - 20));
                int y = margemSuperior + areaAltura - alturaBarra;

                if (tipo.equals("PRODUCAO")) {
                    g2.setColor(new Color(76, 175, 80));
                } else {
                    g2.setColor(new Color(255, 152, 0));
                }

                g2.fillRoundRect(x, y, larguraBarra, alturaBarra, 14, 14);

                g2.setColor(new Color(60, 60, 60));
                g2.setFont(new Font("Arial", Font.BOLD, 12));
                g2.drawString(String.format("%.0f", valor), x + 6, y - 8);

                g2.setFont(new Font("Arial", Font.PLAIN, 12));
                String nome = p.getCultura();
                if (nome.length() > 10) {
                    nome = nome.substring(0, 10) + "...";
                }
                g2.drawString(nome, x, margemSuperior + areaAltura + 20);

                x += larguraBarra + espacamento;
            }
        }
    }
}