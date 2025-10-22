package Interfaces.ExercContratos.model.services;

import Interfaces.ExercContratos.model.interfaces.ServicePayment;

public class ServicePaymentPaypal implements ServicePayment {

    @Override
    public double interest(Double amount, Integer months) {
        return amount * 0.01 * months;
    }

    @Override
    public double paymentFee(Double amount) {
        return amount * 0.02;
    }
}
