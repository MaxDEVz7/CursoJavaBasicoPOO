package AbstractsClass.entities;

import java.math.BigDecimal;

public class PessoaJuridica extends Contribuinte{

    private BigDecimal numeroDeFuncionarios;

    public PessoaJuridica(String nome, BigDecimal rendaAnual, BigDecimal numeroDeFuncionarios) {
        super(nome, rendaAnual);
        this.numeroDeFuncionarios = numeroDeFuncionarios;
    }

    @Override
    public void imposto() {
        if (getNumeroDeFuncionarios().intValue() <= 10){
            setImposto(BigDecimal.valueOf(16).divide(BigDecimal.valueOf(100)).multiply(getRendaAnual()));
        }
        else {
            setImposto(getRendaAnual().multiply(BigDecimal.valueOf(14).divide(BigDecimal.valueOf(100))));
        }
    }

    public BigDecimal getNumeroDeFuncionarios() {
        return numeroDeFuncionarios;
    }

    public void setNumeroDeFuncionarios(BigDecimal numeroDeFuncionarios) {
        this.numeroDeFuncionarios = numeroDeFuncionarios;
    }
}
