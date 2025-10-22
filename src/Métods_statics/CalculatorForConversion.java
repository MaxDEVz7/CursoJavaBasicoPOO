package Métods_statics;

public class CalculatorForConversion {

    private static double taxacao (double value){
        double taxa = (double) 6/100;
        value = value * taxa;
        return value;
    }

    public static double converteBRL(double BRL, double USDT){
        double conversion = BRL*USDT;
        conversion+=taxacao(conversion);
        return conversion;
    }
}
