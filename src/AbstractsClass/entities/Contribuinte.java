package AbstractsClass.entities;

import java.math.BigDecimal;

public abstract class Contribuinte {

    private String nome;
    private BigDecimal rendaAnual;
    private BigDecimal Imposto;

    public Contribuinte(String nome, BigDecimal rendaAnual) {
        this.nome = nome;
        this.rendaAnual = rendaAnual;
    }

    public abstract void imposto();

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public BigDecimal getRendaAnual() {
        return rendaAnual;
    }

    public void setRendaAnual(BigDecimal rendaAnual) {
        this.rendaAnual = rendaAnual;
    }

    public BigDecimal getImposto() {
        return Imposto;
    }

    public void setImposto(BigDecimal imposto) {
        Imposto = imposto;
    }
}
