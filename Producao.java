public class Producao {
    private String safra;
    private String cultura;
    private double area;
    private double producao;
    private double custo;
    private double precoVenda;

    public Producao(String safra, String cultura, double area, double producao, double custo, double precoVenda) {
        this.safra = safra;
        this.cultura = cultura;
        this.area = area;
        this.producao = producao;
        this.custo = custo;
        this.precoVenda = precoVenda;
    }

    public String getSafra() {
        return safra;
    }

    public void setSafra(String safra) {
        this.safra = safra;
    }

    public String getCultura() {
        return cultura;
    }

    public void setCultura(String cultura) {
        this.cultura = cultura;
    }

    public double getArea() {
        return area;
    }

    public void setArea(double area) {
        this.area = area;
    }

    public double getProducao() {
        return producao;
    }

    public void setProducao(double producao) {
        this.producao = producao;
    }

    public double getCusto() {
        return custo;
    }

    public void setCusto(double custo) {
        this.custo = custo;
    }

    public double getPrecoVenda() {
        return precoVenda;
    }

    public void setPrecoVenda(double precoVenda) {
        this.precoVenda = precoVenda;
    }

    public double getReceita() {
        return producao * precoVenda;
    }

    public double getLucro() {
        return getReceita() - custo;
    }

    public double getMargem() {
        if (getReceita() == 0) {
            return 0;
        }
        return (getLucro() / getReceita()) * 100.0;
    }

    public double getProdutividadePorHectare() {
        if (area == 0) {
            return 0;
        }
        return producao / area;
    }

    public double getCustoPorHectare() {
        if (area == 0) {
            return 0;
        }
        return custo / area;
    }

    public double getLucroPorHectare() {
        if (area == 0) {
            return 0;
        }
        return getLucro() / area;
    }

    public String toFileString() {
        return safra + ";" + cultura + ";" + area + ";" + producao + ";" + custo + ";" + precoVenda;
    }
}