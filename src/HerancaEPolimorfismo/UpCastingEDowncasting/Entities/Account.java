package HerancaEPolimorfismo.UpCastingEDowncasting.Entities;

public class Account {

    private Integer number;
    private String titular;
    protected double saldo;

    private final double TAXA = 5;

    public Account(Integer number, String titular, double saldo) {
        this.number = number;
        this.titular = titular;
        this.saldo = saldo;
    }

    public void saque(double valorSacado){
        this.saldo -=(valorSacado + TAXA);
    }

    public void deposito(double valorDepositado){
        this.saldo += valorDepositado;
    }

    public Integer getNumber() {
        return number;
    }

    public void setNumber(Integer number) {
        this.number = number;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }
}
