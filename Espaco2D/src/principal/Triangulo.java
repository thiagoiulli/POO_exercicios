package principal;

public class Triangulo extends Forma{
    private double ladoA;
    private double ladoB;
    private double ladoC;

    public Triangulo(int n, Ponto2D[] pontos){
        super(n, pontos);
        ladoA = this.getPontos()[0].calcularDistancia(this.getPontos()[1]);
        ladoB = this.getPontos()[1].calcularDistancia(this.getPontos()[2]);
        ladoC = this.getPontos()[2].calcularDistancia(this.getPontos()[0]);
    }
    @Override
    public double calcularArea() {
        double sp = this.calularPerimetro()/2;
        double area = Math.sqrt(sp*(sp-ladoA)*(sp-ladoB)*(sp-ladoC));
        return area;
    }
    @Override
    public double calularPerimetro() {
        double perimetro = ladoA + ladoB + ladoC;
        return perimetro;
    }

    public String tipoTriangulo(){
        if (ladoA == ladoB && ladoB == ladoC){
            return "Equilatero";
        }
        else if (ladoA == ladoB || ladoB == ladoC || ladoA == ladoC){
            return "Isoceles";
        }
        return "Escaleno"; //talvez tentar calcular tipo por angulo utilizando seno e coseno
    }

    public double getLadoA() {
        return ladoA;
    }

    public double getLadoB() {
        return ladoB;
    }

    public double getLadoC() {
        return ladoC;
    }
}
