package principal;

import java.util.Arrays;

public abstract class Forma {
    private Ponto2D[] pontos;

    public Forma(int n, Ponto2D[] pontos){
        this.pontos = new Ponto2D[n];
        for (int i = 0; i< n; i++){
            this.pontos[i] = new Ponto2D(pontos[i].getX(), pontos[i].getY());
        }
    }

    public abstract double calcularArea();
    public abstract double calularPerimetro();

    public static Forma gerarForma(int n, Ponto2D[] pontos){
        if (n == 2){
            Circulo c = new Circulo(n, pontos);
            if (c.getPontos()[0].calcularDistancia(c.getPontos()[1]) != 0){
                return c;
            }
        }
        else if (n == 3){
            Triangulo t = new Triangulo(n, pontos);
            if(t.getLadoA() + t.getLadoB() > t.getLadoC() && t.getLadoA() + t.getLadoC() > t.getLadoB() && t.getLadoC() + t.getLadoB() > t.getLadoA()){
                return t;
            }
        }
        else if (n == 4){
            Quadrado q = new Quadrado(n, pontos);
            double[] d = new double[6];
            d[0] = q.getPontos()[0].calcularDistancia(q.getPontos()[1]);
            d[1] = q.getPontos()[0].calcularDistancia(q.getPontos()[2]);
            d[2] = q.getPontos()[0].calcularDistancia(q.getPontos()[3]);
            d[3] = q.getPontos()[1].calcularDistancia(q.getPontos()[2]);
            d[4] = q.getPontos()[1].calcularDistancia(q.getPontos()[3]);
            d[5] = q.getPontos()[2].calcularDistancia(q.getPontos()[3]);
            Arrays.sort(d);
            if (d[0] != 0 && d[0] == d[1] && d[0] == d[2] && d[0] == d[3] && d[4] == d[5] && d[4] == Math.sqrt(2)*d[0]){
                return q;
            }
        }
        return null;
    }

    public Ponto2D[] getPontos() {
        return pontos;
    }
}
