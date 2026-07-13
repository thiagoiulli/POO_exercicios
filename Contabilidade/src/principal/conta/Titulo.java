package principal.conta;

public class Titulo extends Conta{
    public Titulo(int dia, int mes, double valor){
        super(dia, mes, valor);
    }

    @Override
    public double getValorAPagar(int diapag, int mespag){
        if (mespag > mesVencimento || diapag > diaVencimento){
            return valor*1.1;
        }
        return valor;
    }
}
