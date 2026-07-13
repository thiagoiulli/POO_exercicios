package servicos;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Formatter;
import java.util.HashMap;
import java.util.Scanner;

public class TxtArq {
    private String arquivo;
    private Formatter gravador;
    private Scanner leitor;

    public TxtArq(String arquivo){
        this.arquivo = arquivo;
    }

    public void abrirArquivoGravacao(){
        try{
            gravador = new Formatter(new File(arquivo));
        } catch (FileNotFoundException e) {
            System.err.println("Não foi possivel criar o arquivo " + arquivo);
            gravador = null;
        }
    }

    public void gravarArquivo(String frase, int chave){
        gravador.format("%s;%d\n", frase, chave);
    }

    public void fecharArquivoGravacao(){
        if (gravador != null){
            gravador.close();
        }
    }

    public void abrirArquivoLeitura(){
        try{
            leitor = new Scanner(new File(arquivo));
        } catch (FileNotFoundException e) {
            System.err.println("Nao foi possivel abrir o arquivo " + arquivo);
        }
    }

    public HashMap<String, Integer> lerFrase(){
        HashMap<String, Integer> retorno = new HashMap<>();
        while (leitor.hasNext()){
            String[] campos = leitor.nextLine().split(";");
            retorno.put(campos[0], Integer.parseInt(campos[1]));
        }
        return retorno;
    }

    public void fecharArquivoLeitura(){
        if (leitor != null){
            leitor.close();
        }
    }
}
