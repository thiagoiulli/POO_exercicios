package principal.empregado;

public class Comissionado extends Empregado{
    private double ValorVendas;

    public Comissionado(String nome, int id, double ValorVendas){
        super(nome, id);
        this.ValorVendas = ValorVendas;
    }

    @Override
    public double getValorAPagar(int diapag, int mespag) {
        return ValorVendas*percentual/100;
    }

    public double getValorVendas(){
        return ValorVendas;
    }
}
