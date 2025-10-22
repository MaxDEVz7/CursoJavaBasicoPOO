package Interfaces.ExercContratos.model.interfaces;

public interface ServicePayment {

    double interest(Double amount, Integer months);
    double paymentFee (Double amount);
}
