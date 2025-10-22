package HerancaEPolimorfismo.ExercProdutos.entities;

public class Produtos {
    protected String name;
    protected double price;

    public Produtos(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String tagPrice(){
        return name + " $ " + price;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
