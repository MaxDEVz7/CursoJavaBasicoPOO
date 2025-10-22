package AbstractsClass.entities;

import java.math.BigDecimal;

public class PessoaFisica extends Contribuinte{

    private BigDecimal gastosComSaude;

    public PessoaFisica(String nome, BigDecimal rendaAtual ,BigDecimal gastosComSaude) {
        super(nome, rendaAtual);
        this.gastosComSaude = gastosComSaude;
    }

    @Override
    public void imposto(){
        if (getRendaAnual().longValue() < 20000){
            setImposto((BigDecimal.valueOf(25).divide(BigDecimal.valueOf(100))).multiply(getRendaAnual()).subtract(getGastosComSaude().multiply(BigDecimal.valueOf(50).divide(BigDecimal.valueOf(100)))));;
        }
        else {
            setImposto(getRendaAnual().multiply((BigDecimal.valueOf(25).divide(BigDecimal.valueOf(100)))).subtract(getGastosComSaude().multiply(BigDecimal.valueOf(50).divide(BigDecimal.valueOf(100)))));
//            BigDecimal metadeDoGastoComSaude = getGastosComSaude().multiply(new BigDecimal(0.5));
//            setImposto(getRendaAnual().multiply(BigDecimal.valueOf(25).divide(BigDecimal.valueOf(100))).subtract(metadeDoGastoComSaude));
        }
    }

    public BigDecimal getGastosComSaude() {
        return gastosComSaude;
    }

    public void setGastosComSaude(BigDecimal gastosComSaude) {
        this.gastosComSaude = gastosComSaude;
    }
}
