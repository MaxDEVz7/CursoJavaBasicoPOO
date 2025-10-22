package Files.ExercCsv.model;

public class Produto {

    private String nomeProduto;
    private Double valorTotProd;

    public Produto(String nomeProduto, Double valorTotProd) {
        this.nomeProduto = nomeProduto;
        this.valorTotProd = valorTotProd;
    }

    public String getNomeProduto() {
        return nomeProduto;
    }

    public void setNomeProduto(String nomeProduto) {
        this.nomeProduto = nomeProduto;
    }

    public Double getValorTotProd() {
        return valorTotProd;
    }

    public void setValorTotProd(Double valorTotProd) {
        this.valorTotProd = valorTotProd;
    }
}
