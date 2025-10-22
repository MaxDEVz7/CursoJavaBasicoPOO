package Generics.GenericsMethods.entities;

public class Product implements Comparable<Product> {

    private String nome;
    private Double valorProduto;

    public Product(String nome, Double valorProduto) {
        this.nome = nome;
        this.valorProduto = valorProduto;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Double getValorProduto() {
        return valorProduto;
    }

    public void setValorProduto(Double valorProduto) {
        this.valorProduto = valorProduto;
    }


    @Override
    public int compareTo(Product outro) {
        return valorProduto.compareTo(outro.getValorProduto());
    }

    @Override
    public String toString() {
        return nome + " Preço: " + valorProduto;
    }
}
