package servicos;

import negocio.Contato;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Formatter;
import java.util.HashMap;
import java.util.Scanner;

public class ManipularArquivoTexto {
    private String arquivo;
    private Formatter gravador;
    private Scanner leitor;

    public ManipularArquivoTexto(String arquivo){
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

    public void gravarArquivo(HashMap<String, Contato> contatos){
        for (Contato c : contatos.values()){
            gravador.format("%s;%s;%s;%s;%s\n", c.isFavorito(), c.getNome(), c.getTelefone(), c.getEndereco(), c.getEmail());
        }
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

    public ArrayList<Contato> lerArquivo(){
        ArrayList<Contato> retorno = new ArrayList<>();
        while (leitor.hasNext()){
            String[] campos = leitor.nextLine().split(";");
            Contato novo = new Contato(Boolean.parseBoolean(campos[0]), campos[1], campos[2], campos[3], campos[4]);
            retorno.add(novo);
        }
        return retorno;
    }

    public void fecharArquivoLeitura(){
        if (leitor != null){
            leitor.close();
        }
    }
}
