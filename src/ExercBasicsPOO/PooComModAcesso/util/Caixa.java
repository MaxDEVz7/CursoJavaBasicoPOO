package ExercBasicsPOO.PooComModAcesso.util;

import ExercBasicsPOO.PooComModAcesso.entity.ContaBancaria;

public class Caixa {

    private static final double taxaSaque = 5.00;

    ContaBancaria contaBancaria;

    public static double saque(ContaBancaria contaBancaria, double valorSacado) {
        contaBancaria.setSaldo(contaBancaria.getSaldo() - valorSacado - taxaSaque);
        return contaBancaria.getSaldo();
    }

    public static double deposito(ContaBancaria contaBancaria, double valorDepositado) {
        contaBancaria.setSaldo(contaBancaria.getSaldo() + valorDepositado);
        return contaBancaria.getSaldo();
    }
}