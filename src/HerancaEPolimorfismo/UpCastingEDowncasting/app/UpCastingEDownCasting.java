package HerancaEPolimorfismo.UpCastingEDowncasting.app;

import HerancaEPolimorfismo.UpCastingEDowncasting.Entities.Account;
import HerancaEPolimorfismo.UpCastingEDowncasting.Entities.BusinessAccount;
import HerancaEPolimorfismo.UpCastingEDowncasting.Entities.SavingAccount;

public class UpCastingEDownCasting {
    public static void main(String[] args) {
        Account acc1 = new Account(1000, "MAXX", 900000);
        Account acc2 = new Account(1001, "MAX", 500000);
        BusinessAccount bAcc = new BusinessAccount(70000, "DIST MAX", 1000000, 100000);
        Account acc3 = new SavingAccount(1006, "Teo", 50000, 0.5);

        //UpCasting

        Account acc4 = new BusinessAccount(80000, "MF", 500000, 90000);

        // Conceito de "É uma".
        //Como vemos acima, conseguimos fazer uma instância de uma conta a partir de uma instância de uma conta de empresa, pois a conta de empresa é uma conta!

        //DownCasting

        //BusinessAccount bAcc2 = (BusinessAccount) acc3; ERRADO, pois acc3 foi instanciada a partir de uma classe que não é a BusinessAccount

        if (acc3 instanceof BusinessAccount){ // CORRETO
            BusinessAccount bAcc2 = (BusinessAccount) acc3;
            bAcc2.emprestimo(1000);
            System.out.println("Emprestimo!");
        }
        if (acc3 instanceof SavingAccount){ // CORRETO
            SavingAccount bAcc2 = (SavingAccount) acc3;
            bAcc2.atualizaSaldo();
            System.out.println("Saldo atualizado!");
        }

        // Nesse caso vemos a aplicação correta do DownCasting, sempre com uma verificação antes para não termos uma thread.

    }
}
