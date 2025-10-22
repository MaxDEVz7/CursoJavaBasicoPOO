package Interfaces.ExercContratos.controller;

import Interfaces.ExercContratos.model.Entities.Contratos;
import Interfaces.ExercContratos.model.Entities.Parcelas;
import Interfaces.ExercContratos.model.services.ContractService;
import Interfaces.ExercContratos.model.services.ServicePaymentPaypal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        System.out.println("ENTRE COM OS DADOS DO CONTRATO: ");

        System.out.print("Numero: ");
        Integer numeroContrato = scanner.nextInt();
        System.out.print("Data: ");
        LocalDate dataContrato = LocalDate.parse(scanner.next(), formatter);
        scanner.nextLine();
        System.out.print("Valor contrato: ");
        Double valorContrato = scanner.nextDouble();
        System.out.print("Numero de parcelas: ");
        int numeroParcelas = scanner.nextInt();

        Contratos contrato = new Contratos(dataContrato, numeroContrato, valorContrato);

        ContractService contractService = new ContractService(new ServicePaymentPaypal());
        for (int i = 1; i <= numeroParcelas; i++) {
            contractService.processContract(contrato, i);
        }

        for (Parcelas parcelas : contrato.getParcelas()){
            System.out.println("Parcela: " + parcelas.toString());
        }
    }
}
