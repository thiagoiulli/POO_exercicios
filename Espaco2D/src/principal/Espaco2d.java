package principal;

import java.util.ArrayList;

public class Espaco2d {
    private ArrayList<Forma> formas;

    public Espaco2d(){
        formas = new ArrayList<>();
    }

    public double calcularAreaTotal(){
        double at = 0;
        for(Forma e : formas){
            at += e.calcularArea();
        }
        return at;
    }

    public double calcularPerimetroTotal(){
        double pt = 0;
        for (Forma e : formas){
            pt += e.calularPerimetro();
        }
        return pt;
    }

    public boolean adicionarForma(Forma f){
        if (formas.add(f)){
            return true;
        }
        return false;
    }
}
