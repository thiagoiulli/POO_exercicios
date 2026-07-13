package principal.empregado;

public class AssalariadoComissionado extends Comissionado{
    private double percentualBonus;

    public AssalariadoComissionado(String nome, int id, double valorVendas,double percentualBonus){
        super(nome, id, valorVendas);
        this.percentualBonus = percentualBonus;
    }

    @Override
    public double getValorAPagar(int diapag, int mespag) {
        return (salario + this.getValorVendas()*(percentualBonus+percentual)/100);
    }
}
