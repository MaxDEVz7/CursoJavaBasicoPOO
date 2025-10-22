package HerancaEPolimorfismo.UpCastingEDowncasting.Polimorfismo;

import HerancaEPolimorfismo.UpCastingEDowncasting.Entities.Account;
import HerancaEPolimorfismo.UpCastingEDowncasting.Entities.BusinessAccount;
import HerancaEPolimorfismo.UpCastingEDowncasting.Entities.SavingAccount;

public class Polimorfismo {

    public static void main(String[] args) {

        // Conceito 2 objetos do mesmo tipo com comportamentos diferentes.

        Account conta1 = new SavingAccount(777, "Teo", 900000, 0.2);
        Account conta2 = new Account(7777, "Max", 900000);

        conta1.saque(50000);
        conta2.saque(50000);
        System.out.println(conta1.getSaldo());
        System.out.println(conta2.getSaldo());
    }
}
