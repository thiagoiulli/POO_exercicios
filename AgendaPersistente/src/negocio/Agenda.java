package negocio;

import servicos.ManipularArquivoTexto;

import java.util.ArrayList;
import java.util.HashMap;

public class Agenda {
    private HashMap<String, Contato> contatos;

    public Agenda(){
        contatos = new HashMap<>();
    }

    public boolean adicionarContato(Contato contato){
        if (contatos.put(contato.getNome(), contato) != null){
            return true;
        }
        return false;
    }

    public boolean existeContato(String nome){
        for (Contato c : contatos.values()){
            if (c.getNome().equals(nome)){
                return true;
            }
        }
        return false;
    }

    public boolean removerContato(String nome){
        if (contatos.remove(nome) != null){
            return true;
        }
        return false;
    }

    public Contato pesquisarContato(String nome) throws ContatoInexistenteException{
        if(contatos.containsKey(nome)){
            return contatos.get(nome);
        }
        else{
            for (String e: contatos.keySet()){
                if(e.startsWith(nome)){
                    return contatos.get(e);
                }
            }
        }
        throw new ContatoInexistenteException("Contato inexistente!");
    }

    public boolean editarContato(String nome_antigo, Contato contato){
        if (contatos.containsKey(nome_antigo)){
            contatos.remove(nome_antigo);
            contatos.put(contato.getNome(), contato);
            return true;
        }
        else{
            return false;
        }
    }

    public void persistirAgenda(){
        ManipularArquivoTexto txt = new ManipularArquivoTexto("agenda.txt");
        txt.abrirArquivoGravacao();
        txt.gravarArquivo(contatos);
        txt.fecharArquivoGravacao();
    }

    public void importarAgenda(){
        ArrayList<Contato> ctts;
        ManipularArquivoTexto txt = new ManipularArquivoTexto("agenda.txt");
        txt.abrirArquivoLeitura();
        ctts = txt.lerArquivo();
        txt.fecharArquivoLeitura();
        for (Contato c : ctts){
            contatos.put(c.getNome(), c);//sobrescreve existente, caso possua mesmo nome
        }
    }

    public String lerAgenda(){
        String r = "";
        for (Contato c : contatos.values()){
            r = r + c.getNome() + "\n";
        }
        return r;
    }
}
