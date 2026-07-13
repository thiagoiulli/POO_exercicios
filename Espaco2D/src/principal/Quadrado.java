package principal;

public class Quadrado extends Forma{
    private double lado;
    private double diagonal;

    public Quadrado(int n, Ponto2D[] pontos){
        super(n, pontos);
        this.lado = descobrirLado();
        this.diagonal = Math.sqrt(2)*lado;
    }

    @Override
    public double calcularArea() {
        return lado*lado;
    }

    @Override
    public double calularPerimetro() {
        return lado*4;
    }

    public double getLado() {
        return lado;
    }

    public double getDiagonal(){
        return diagonal;
    }

    private double descobrirLado(){
        double l1 = this.getPontos()[0].calcularDistancia(this.getPontos()[1]);
        double l2 = this.getPontos()[0].calcularDistancia(this.getPontos()[2]);
        double l3 = this.getPontos()[0].calcularDistancia(this.getPontos()[3]);
        if (l1 == l2){
            return l1;
        }
        if (l1 == l3){
            return l1;
        }
        return l2;
    }
}
