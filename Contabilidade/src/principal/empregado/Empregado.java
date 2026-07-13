package principal.empregado;

import principal.Passivo;

public abstract class Empregado implements Passivo {
    protected String nomeCompleto;
    protected int id;

    public Empregado(String nome, int id){
        this.nomeCompleto = nome;
        this.id = id;
    }
}
