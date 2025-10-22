package Interfaces.ExercContratos.model.Entities;

import java.time.LocalDate;

public class Parcelas {

    private LocalDate vencimento;
    private Double valor;

    public Parcelas(LocalDate vencimento, Double valor) {
        this.vencimento = vencimento;
        this.valor = valor;
    }

    @Override
    public String toString(){
        return "Vencimento: " + this.vencimento + " Valor: " + this.valor;
    }

    public LocalDate getVencimento() {
        return vencimento;
    }

    public void setVencimento(LocalDate vencimento) {
        this.vencimento = vencimento;
    }

    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }
}
