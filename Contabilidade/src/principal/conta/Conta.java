package principal.conta;

import principal.Passivo;

public abstract class Conta implements Passivo {
    protected int diaVencimento;
    protected int mesVencimento;
    protected double valor;

    public Conta(int dia, int mes, double valor){
        this.diaVencimento = dia;
        this.mesVencimento = mes;
        this.valor = valor;
    }
}
