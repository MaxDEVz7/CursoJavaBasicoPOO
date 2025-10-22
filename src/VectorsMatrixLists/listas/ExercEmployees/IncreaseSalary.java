package VectorsMatrixLists.listas.ExercEmployees;

import VectorsMatrixLists.listas.ExercEmployees.Entity.Employees;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class IncreaseSalary {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Quantos funcionarios serao registrados");
        int n = sc.nextInt();
        int idFunc;
        int buscaId;
        String name;
        double Salary;
        List<Employees>  employees = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            System.out.print("ID:");
            idFunc= sc.nextInt();
            sc.nextLine();
            System.out.print("Name: ");
            name = sc.nextLine();
            System.out.print("Salary: ");
            Salary = sc.nextDouble();
            employees.add(new Employees(idFunc, name, Salary));
        }

        System.out.print("Qual funcionario recebera aumento? ");
        buscaId = sc.nextInt();
        Employees func = employees.stream().filter(x -> x.getIdEmployee() == buscaId).findAny().get();

        if (func == null){
            System.out.println("Este id não existe! ");
            return;
        }else {
            System.out.println("Percentual de aumento? ");
            func.setSalar((double) func.getSalar() + func.getSalar()* (sc.nextDouble()/100));
        }
        System.out.println(employees);
    }
}
