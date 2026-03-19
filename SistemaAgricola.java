import java.io.*;
import java.util.ArrayList;

public class SistemaAgricola {
    private ArrayList<Producao> producoes;

    public SistemaAgricola() {
        producoes = new ArrayList<>();
    }

    public void adicionarProducao(Producao producao) {
        producoes.add(producao);
    }

    public ArrayList<Producao> getProducoes() {
        return producoes;
    }

    public void removerProducao(int indice) {
        if (indice >= 0 && indice < producoes.size()) {
            producoes.remove(indice);
        }
    }

    public int getTotalCulturas() {
        return producoes.size();
    }

    public double getAreaTotal() {
        double total = 0;
        for (Producao p : producoes) {
            total += p.getArea();
        }
        return total;
    }

    public double getProducaoTotal() {
        double total = 0;
        for (Producao p : producoes) {
            total += p.getProducao();
        }
        return total;
    }

    public double getReceitaTotal() {
        double total = 0;
        for (Producao p : producoes) {
            total += p.getReceita();
        }
        return total;
    }

    public double getLucroTotal() {
        double total = 0;
        for (Producao p : producoes) {
            total += p.getLucro();
        }
        return total;
    }

    public double getMargemMedia() {
        if (producoes.isEmpty()) {
            return 0;
        }

        double soma = 0;
        for (Producao p : producoes) {
            soma += p.getMargem();
        }
        return soma / producoes.size();
    }

    public double getProdutividadeMedia() {
        if (producoes.isEmpty()) {
            return 0;
        }

        double soma = 0;
        for (Producao p : producoes) {
            soma += p.getProdutividadePorHectare();
        }
        return soma / producoes.size();
    }

    public double getCustoMedioPorHectare() {
        if (producoes.isEmpty()) {
            return 0;
        }

        double soma = 0;
        for (Producao p : producoes) {
            soma += p.getCustoPorHectare();
        }
        return soma / producoes.size();
    }

    public double getLucroMedioPorHectare() {
        if (producoes.isEmpty()) {
            return 0;
        }

        double soma = 0;
        for (Producao p : producoes) {
            soma += p.getLucroPorHectare();
        }
        return soma / producoes.size();
    }

    public void salvarEmArquivo(String nomeArquivo) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(nomeArquivo))) {
            for (Producao p : producoes) {
                writer.write(p.toFileString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Erro ao salvar arquivo: " + e.getMessage());
        }
    }

    public void carregarDeArquivo(String nomeArquivo) {
        File arquivo = new File(nomeArquivo);

        if (!arquivo.exists()) {
            return;
        }

        producoes.clear();

        try (BufferedReader reader = new BufferedReader(new FileReader(arquivo))) {
            String linha;

            while ((linha = reader.readLine()) != null) {
                String[] partes = linha.split(";");

                if (partes.length == 6) {
                    String safra = partes[0];
                    String cultura = partes[1];
                    double area = Double.parseDouble(partes[2]);
                    double producao = Double.parseDouble(partes[3]);
                    double custo = Double.parseDouble(partes[4]);
                    double precoVenda = Double.parseDouble(partes[5]);

                    producoes.add(new Producao(safra, cultura, area, producao, custo, precoVenda));
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Erro ao carregar arquivo: " + e.getMessage());
        }
    }
}