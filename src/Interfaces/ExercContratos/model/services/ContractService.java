package Interfaces.ExercContratos.model.services;

import Interfaces.ExercContratos.model.Entities.Contratos;
import Interfaces.ExercContratos.model.Entities.Parcelas;
import Interfaces.ExercContratos.model.interfaces.ServicePayment;

public class ContractService {

    private ServicePayment servicePayment;

    public ContractService(ServicePayment servicePayment) {
        this.servicePayment = servicePayment;
    }

    public void processContract(Contratos contrato, Integer mesParcela){

        double valorParcela = (contrato.getValor() + servicePayment.interest(contrato.getValor(), mesParcela));
        valorParcela += servicePayment.paymentFee(valorParcela);
        contrato.getParcelas().add(new Parcelas(contrato.getDataContrato().plusMonths(mesParcela), valorParcela));

    }

}
