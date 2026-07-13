package modelo;

public class Chave {
    private int deslocamento;

    public Chave(int deslocamento){
        this.deslocamento = deslocamento;
    }

    //converter tudo pra minusculo antes de usar isso
    public int buscarIndice(Character letra){
        return letra - 'a';
    }

    public char getLetra(int indice, boolean deslocamento){ //se verdadeiro, desloca pra frente se falso, desloca pra tras
        if (deslocamento == true){
            Character retorno = (char)('a' + indice + this.deslocamento);
            while(retorno > 'z'){
                retorno = (char) ('a'+(retorno - 'z')-1);
            }
            return retorno;
        }
        else{
            Character retorno = (char)('a' + indice - this.deslocamento);
            while(retorno > 'z'){
                retorno = (char) ('a'+(retorno - 'z')-1);
            }
            while (retorno < 'a'){
                retorno = (char) ('z' + retorno - 'a' + 1);
            }
            return retorno;
        }
    }

    public int getDeslocamento(){
        return deslocamento;
    }
}
