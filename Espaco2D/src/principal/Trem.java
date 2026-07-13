package principal;

import java.util.Scanner;

public class Trem {
    private static Scanner input = new Scanner(System.in);
    private static Espaco2d espaco = new Espaco2d();
    public static void main(String[] args) {
        boolean running = true;
        while (running){
            System.out.println("Digite 1 para adicionar formas");
            System.out.println("Digite 2 para calcular perimetro total");
            System.out.println("Digite 3 para calcular area total");
            System.out.println("Digite 0 para sair");
            int m = input.nextInt();
            switch (m){
                case 0:
                    running = false;
                    break;
                case 1:
                    if(addforma() == false){
                        System.out.println("Nao foi possivel adicionar forma!");
                    }
                    System.out.println("Forma adicionada!");
                    break;
                case 2:
                    System.out.println("Perimetro total: " + espaco.calcularPerimetroTotal());
                    break;
                case 3:
                    System.out.println("Area total: " + espaco.calcularAreaTotal());
                    break;
                default:
                    System.out.println("Opcao invalida");
                    break;
            }
        }
    }

    private static boolean addforma(){
        System.out.println("Digite quantos pontos sao:");
        int n = input.nextInt();
        Ponto2D[] p = new Ponto2D[n];
        for (int i = 0; i < n; i++){
            System.out.println("Digite o X do " + i + " ponto:");
            double x = input.nextDouble();
            System.out.println("Digite o Y do " + i + " ponto:");
            double y = input.nextDouble();
            p[i] = new Ponto2D(x, y);
        }
        Forma forma;
        if ((forma = Forma.gerarForma(n, p)) != null){
            if (espaco.adicionarForma(forma)){
                return true;
            }
        }
        return false;
    }
}
