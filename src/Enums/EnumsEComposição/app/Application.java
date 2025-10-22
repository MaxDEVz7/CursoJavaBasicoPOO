package Enums.EnumsEComposição.app;

import Enums.EnumsEComposição.entities.Contratos;
import Enums.EnumsEComposição.entities.Departamento;
import Enums.EnumsEComposição.entities.Funcionario;
import Enums.EnumsEComposição.entities.enums.NivelSenioridade;

import java.text.*;
import java.util.Calendar;
import java.util.Date;
import java.util.Scanner;

public class Application {

    public static void main(String[] args) throws ParseException {
        Scanner sc = new Scanner(System.in);
        System.out.print("departamento: ");
        String pDepartamento = sc.nextLine();
        Departamento departamento = new Departamento(pDepartamento);
        SimpleDateFormat formatterData = new SimpleDateFormat("dd/MM/yyyy");
        SimpleDateFormat formatDataFiltro = new SimpleDateFormat("MM/yyyy");


        System.out.print("nome: ");
        String pNome = sc.nextLine();
        System.out.print("Nivel de senioridade: ");
        String pNivel = sc.nextLine();
        System.out.print("Salario base: ");
        double pSalario = sc.nextDouble();
        Funcionario funcionario = new Funcionario(pNome, NivelSenioridade.valueOf(pNivel), pSalario, departamento);
        System.out.print("Quantos contratos esse funcionario tem: ");
        int quantidadeContratos = sc.nextInt();

        for (int i = 0; i < quantidadeContratos; i++) {
            sc.nextLine();
            System.out.print("data do contrato " + i+1 + ": ");
            Date dataContrato = formatterData.parse(sc.next());
            System.out.println("valor por hora: ");
            double valorPorHora = sc.nextDouble();
            System.out.println("quantidade de hora: ");
            Integer quantidadeHoras = sc.nextInt();
            funcionario.addContrato(new Contratos(dataContrato, valorPorHora, quantidadeHoras));
        }

        System.out.print("Qual mês você deseja calcular o salario: (MM/YYYY)");
        String datafiltro = sc.next();
        Integer ano = Integer.parseInt(datafiltro.substring(0, 2));
        Integer mes = Integer.parseInt(datafiltro.substring(3, 7));

        System.out.println(funcionario.getNome());
        System.out.println(funcionario.getDepartamento().getNameDepartment());
        System.out.println(funcionario.salarioTotal(ano, mes));
    }

}
