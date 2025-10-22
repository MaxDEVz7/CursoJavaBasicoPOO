package Enums.EnumsEComposição.entities;

import Enums.EnumsEComposição.entities.enums.NivelSenioridade;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

public class Funcionario {

    private String nome;
    private NivelSenioridade nivelSenioridade;
    private double baseSalary;
    private Departamento departamento;
    private List<Contratos> contratos = new ArrayList<>();

    public Funcionario(String nome, NivelSenioridade nivelSenioridade, double baseSalary, Departamento departamento) {
        this.nome = nome;
        this.nivelSenioridade = nivelSenioridade;
        this.baseSalary = baseSalary;
        this.departamento = departamento;
    }

    public void addContrato(Contratos contrato) {
        contratos.add(contrato);
    }

    public void removeContrato(Contratos contrato) {
        contratos.remove(contrato);
    }

    public double salarioTotal(Integer mes, Integer ano) {
        double sum = getBaseSalary();
        Calendar calendar = Calendar.getInstance();
        for (Contratos c : contratos) {
            calendar.setTime(c.getData());
            int cYear = calendar.get(Calendar.YEAR);
            int cMonth = 1 + calendar.get(Calendar.MONTH);
            if (cYear == ano && cMonth == mes) {
                sum += c.valorTotal(c.getValorHora(), c.getHoras());
            }
        }
        return sum;
    }

    public Departamento getDepartamento() {
        return departamento;
    }

    public void setDepartamento(Departamento departamento) {
        this.departamento = departamento;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public NivelSenioridade getNivelSenioridade() {
        return nivelSenioridade;
    }

    public void setNivelSenioridade(NivelSenioridade nivelSenioridade) {
        this.nivelSenioridade = nivelSenioridade;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    public void setBaseSalary(double baseSalary) {
        this.baseSalary = baseSalary;
    }

    public List<Contratos> getContratos() {
        return contratos;
    }
}
