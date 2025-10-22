package HerancaEPolimorfismo.ExercProdutos.entities;

import java.text.SimpleDateFormat;
import java.util.Date;

public class ProdutosUsado extends Produtos{
    SimpleDateFormat dataformatada = new SimpleDateFormat("dd/MM/yyyy");

    private Date dataFabricacao;

    public ProdutosUsado(String name, double price, Date dataFabricacao) {
        super(name, price);
        this.dataFabricacao = dataFabricacao;
    }

    @Override
    public String tagPrice(){
        return name + " (used) $" + price + " (Fabricado em: " + dataformatada.format(dataFabricacao) + ")";
    }

    public Date getDataFabricacao() {
        return dataFabricacao;
    }

    public void setDataFabricacao(Date dataFabricacao) {
        this.dataFabricacao = dataFabricacao;
    }
}
