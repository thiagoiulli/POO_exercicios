package principal;

public class Circulo extends Forma{
    private double raio;

    public Circulo(int n, Ponto2D[] pontos){
        super(n, pontos);
        this.raio = this.getPontos()[0].calcularDistancia(this.getPontos()[1]);
    }

    @Override
    public double calcularArea() {
        return Math.PI*raio*raio;
    }

    @Override
    public double calularPerimetro() {
        return 2*Math.PI*raio;
    }

    public double getRaio() {
        return raio;
    }
}
