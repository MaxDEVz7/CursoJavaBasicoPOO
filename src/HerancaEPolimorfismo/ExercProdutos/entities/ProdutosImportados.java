package HerancaEPolimorfismo.ExercProdutos.entities;

public class ProdutosImportados extends Produtos{
    private double valorTaxaImportacao;

    public ProdutosImportados(String name, double price, double valorTaxaImportacao) {
        super(name, price);
        this.valorTaxaImportacao = valorTaxaImportacao;
    }

    public double totalPreço(){
        price += valorTaxaImportacao;
        return price;
    }

    @Override
    public String tagPrice(){
        return name + " $ " + totalPreço() + " (taxa de importação: $ " + valorTaxaImportacao + ")";
    }

    public double getValorTaxaImportacao() {
        return valorTaxaImportacao;
    }

    public void setValorTaxaImportacao(double valorTaxaImportacao) {
        this.valorTaxaImportacao = valorTaxaImportacao;
    }
}
