package principal;

import java.util.HashMap;

public class Sala {
    private int numero;
    private int capacidade;
    private HashMap<String, Bilhete> assentos;

    public Sala(int numero, int capacidade){
        this.numero = numero;
        this.capacidade = capacidade;
        this.assentos = new HashMap<>();
    }

    public boolean adicionarPessoa(String nome, Bilhete bilhete){
        if (capacidade > assentos.size()){
            assentos.put(nome, bilhete);
            return true;
        }
        return false;
    }

    public int lugaresDisponiveis(){
        return capacidade - assentos.size();
    }
}
