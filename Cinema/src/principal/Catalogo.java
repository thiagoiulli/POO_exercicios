package principal;

import java.util.ArrayList;

public class Catalogo {
    private ArrayList<Filme> catalogo;

    public Catalogo(){
        catalogo = new ArrayList<>();
    }

    public void addCatalogo(Filme filme){
        catalogo.add(filme);
    }

    public String ListarCatalogo(){
        String s = "";
        for (int i = 0; i < catalogo.size(); i++){
            s = s + (i+1) + " - "+ catalogo.get(i).getTitulo() + "\n";
        }
        return s;
    }

    public Filme ListarCatalogo(int i){
        return catalogo.get(i);
    }
}
