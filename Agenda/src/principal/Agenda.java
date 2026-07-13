package principal;

import java.util.HashMap;

public class Agenda {
    private final HashMap<String, Contato> contatos;

    public Agenda(){
        contatos = new HashMap<>();
    }

    public boolean adicionarContato (Contato contato){
        if (contatos.putIfAbsent(contato.getNome(), contato) == null){
            return true;
        }
        else{
            return false;
        }
    }

    public boolean removerContato(String nome){
        if (contatos.remove(nome) != null){
            return true;
        }
        else{
            return false;
        }
    }

    public String listarContatos(){
        String r = "";
        for (String e: contatos.keySet()){
            r = r + e + "\n";
        }
        return r;
    }

    public Contato pesquisarContato(String nome){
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
        return null;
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
}
