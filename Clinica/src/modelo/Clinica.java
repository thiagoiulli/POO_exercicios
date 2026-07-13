package modelo;

import java.util.ArrayList;
import java.util.Comparator;

public class Clinica {
    private ArrayList<Paciente> lista;
    
    public Clinica(){
        this.lista = new ArrayList<>();
    }
    
    public void adicionarPaciente(Paciente paciente){
        this.lista.add(paciente);
    }

    private int getQntPacientes(){
        return lista.size();
    }

    private float getMediaIdadeH(){
        float total = 0;
        int itens = 0;
        for (int i = 0; i < lista.size(); i++){
            if (lista.get(i).getGenero().equals("Masculino")){
                total += lista.get(i).getIdade();
                itens += 1;
            }
        }
        return total/itens;
    }

    private int getMALturPeso(){
        int quantidade = 0;
        for (int i = 0; i < lista.size(); i++){
            if (lista.get(i).getAltura() <= 1.7 && lista.get(i).getAltura() >= 1.6 && lista.get(i).getPeso() > 70 && lista.get(i).getGenero().equals("Feminino")){
                quantidade += 1;
            }
        }
        return quantidade;
    }

    private int getQntPessoasIdade(){
        int quantidade = 0;
        for (int i = 0; i < lista.size(); i++){
            if (lista.get(i).getIdade() <= 25 && lista.get(i).getIdade() >= 18){
                quantidade += 1;
            }
        }
        return quantidade;
    }

    private String maisVelho(){
        int maior = 0;
        int indice = -1;
        for (int i = 0; i < lista.size(); i++){
            if(lista.get(i).getIdade() > maior){
                maior = lista.get(i).getIdade();
                indice = i;
            }
        }
        if (indice == -1){
            return null;
        }
        return lista.get(indice).getNome();
    }

    private String mulherBaixa(){
        double altura = 999999999;
        int indice = -1;
        for (int i = 0; i < lista.size(); i++){
            if(lista.get(i).getAltura() < altura){
                altura = lista.get(i).getAltura();
                indice = i;
            }
        }
        if (indice == -1){
            return null;
        }
        return lista.get(indice).getNome();
    }

    private String listsorted(){
        lista.sort(Comparator.comparingInt(Paciente::getIdade));
        String retorno = "";
        for (int i = 0; i < lista.size(); i++){
            retorno += (i+1) + "- " + lista.get(i).getNome() + "\n";
        }
        return retorno;
    }
    
    public String gerarRelatorio(){
        return "(a) a quantidade de pacientes: " + getQntPacientes() + "\n"
                + "(b) a média de idade dos homens: " + getMediaIdadeH() + "\n"
                + "(c) a quantidade de mulheres com altura entre 1,60 e 1,70 e peso acima de 70k: " + getMALturPeso() + "\n"
                + "(d) a quantidade de pessoas com idade entre 18 e 25: " + getQntPessoasIdade() + "\n"
                + "(e) o nome do paciente mais velho: " + maisVelho() + "\n"
                + "(f) o nome da mulher mais baixa: " + mulherBaixa() + "\n"
                + "(g) a lista de todos os pacientes ordenados por idade:\n" + listsorted();
    }
    
}
