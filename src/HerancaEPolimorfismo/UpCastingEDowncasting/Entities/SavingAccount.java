package HerancaEPolimorfismo.UpCastingEDowncasting.Entities;

public class SavingAccount extends Account{

    private double taxaDeJuros;

    public SavingAccount(Integer number, String titular, double saldo, double taxaDeJuros) {
        super(number, titular, saldo);
        this.taxaDeJuros = taxaDeJuros;
    }

    public void atualizaSaldo(){
        saldo *= taxaDeJuros;
    }

    @Override
    public void saque(double valorSacado){
        saldo-=valorSacado;
    }
}
