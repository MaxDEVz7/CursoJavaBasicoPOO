package Interfaces.ExercContratos.model.Entities;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

public class Contratos {

    private LocalDate dataContrato;
    private Integer numeroContrato;
    private Double valor;
    private Collection<Parcelas> parcelas = new ArrayList<>();

    public Contratos(LocalDate dataContrato, Integer numeroContrato, Double valor) {
        this.dataContrato = dataContrato;
        this.numeroContrato = numeroContrato;
        this.valor = valor;
    }

    public LocalDate getDataContrato() {
        return dataContrato;
    }

    public void setDataContrato(LocalDate dataContrato) {
        this.dataContrato = dataContrato;
    }

    public Integer getNumeroContrato() {
        return numeroContrato;
    }

    public void setNumeroContrato(Integer numeroContrato) {
        this.numeroContrato = numeroContrato;
    }

    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }

    public Collection<Parcelas> getParcelas() {
        return parcelas;
    }

    public void setParcelas(Collection<Parcelas> parcelas) {
        this.parcelas = parcelas;
    }
}
