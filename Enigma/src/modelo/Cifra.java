package modelo;

import erros.DecifragemInvalidaException;

public class Cifra {
    private Chave chave;
    private String fraseCodificada;

    public Cifra(Chave chave, String frase){
        this.chave = chave;
        this.fraseCodificada = frase.toLowerCase();
    }

    public String cifrarMensagem(String mensagem){
        String retorno = "";
        for (char e : mensagem.toCharArray()){
            retorno = retorno + (chave.getLetra(Character.toLowerCase(chave.buscarIndice(e)), false));
        }
        return retorno;
    }

    public String decifrarMensagem(){
        String retorno = "";
        for (char e : fraseCodificada.toCharArray()){
            retorno = retorno + (chave.getLetra(chave.buscarIndice(e), true));
        }
        return retorno;
    }

    public boolean verificarMensagem(String mensagem) throws DecifragemInvalidaException {
        if (mensagem.equals(decifrarMensagem())){
            return true;
        }
        else{
            throw new DecifragemInvalidaException("Cifragem Inválida!");
        }
    }

    public String getFraseCodificada(){
        return fraseCodificada;
    }

    public int getChave(){
        return chave.getDeslocamento();
    }
}
