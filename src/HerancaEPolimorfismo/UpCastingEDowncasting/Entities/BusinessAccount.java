package HerancaEPolimorfismo.UpCastingEDowncasting.Entities;

public class BusinessAccount extends Account{

    private double limiteEmprestimo;

    public BusinessAccount(Integer number, String titular, double saldo,double limiteEmprestimo) {
        super(number, titular, saldo);
        this.limiteEmprestimo = limiteEmprestimo;
    }

    public void emprestimo(double valorEmprestimo){
        if (valorEmprestimo < limiteEmprestimo) {
            saldo += valorEmprestimo;
        }
    }

    public double getLimiteEmprestimo() {
        return limiteEmprestimo;
    }

    @Override
    public void saque(double valorSacado){
        super.saque(valorSacado);
        saldo-=2;
    }
}
