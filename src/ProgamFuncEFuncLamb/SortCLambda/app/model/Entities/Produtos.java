package ProgamFuncEFuncLamb.SortCLambda.app.model.Entities;

public class Produtos {

    private String nome;
    private Double price;

    public Produtos(String nome, Double price) {
        this.nome = nome;
        this.price = price;
    }

    @Override
    public String toString() {
        return "Produtos{" +
                "nome='" + nome + '\'' +
                ", price=" + price +
                '}';
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    // Este método abaixo foi criado exclusivamente para ser utilizado para implementação de Consumer

    public static void aumentaPrecoProd(Produtos p){
        p.setPrice(p.getPrice() * 1.1);
    }

}
