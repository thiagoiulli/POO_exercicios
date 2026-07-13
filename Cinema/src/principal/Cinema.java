package principal;

import java.util.ArrayList;
import java.util.Scanner;

public class Cinema {
    private static ArrayList<Sala> salas = new ArrayList<>();
    private static Catalogo catalogo = new Catalogo();
    private static Scanner input = new Scanner(System.in);
    public static void main(String[] args) {
        Sala s1 = new Sala(1, 1);
        Sala s2 = new Sala(2, 2);
        salas.add(s1);
        salas.add(s2);

        Filme f1 = new Filme("Como programar em java em 2h", "ficcao", "Oracle", 2025, 30, s1);
        Filme f2 = new Filme("Como programar em C# em 2h", "terror", "Microsoft", 2025, 50, s2);
        catalogo.addCatalogo(f1);
        catalogo.addCatalogo(f2);

        boolean running = true;

        while (running){
            System.out.println("Digite 1 para consultar catalogo");
            System.out.println("Digite 2 para comprar ingresso");
            System.out.println("Digite 0 para sair");
            int n = input.nextInt();
            switch (n){
                case 1:
                    System.out.println(catalogo.ListarCatalogo());
                    break;
                case 2:
                    double total = 0;
                    System.out.println("Digite o número do filme:");
                    int filme = input.nextInt();
                    filme -= 1;
                    System.out.println("Digite o numero de ingressos:");
                    int m = input.nextInt();
                    if (catalogo.ListarCatalogo(filme).getSala().lugaresDisponiveis() < m){
                        System.out.println("Erro! Quantidade de assentos nao disponiveis!");
                        break;
                    }
                    input.nextLine();
                    for (int i = 0; i < m; i++){
                        Bilhete b = new Bilhete(catalogo.ListarCatalogo(filme).getValor());
                        System.out.println("Digite seu nome:");
                        String nome = input.nextLine();
                        if (catalogo.ListarCatalogo(filme).getSala().adicionarPessoa(nome, b)){
                            total += b.getValor();
                        }
                        else{
                            System.out.println("Erro! Sala cheia!");
                        }
                    }
                    System.out.println("Valor total: " + total);
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Opcao invalida");
                    break;
            }
        }
    }
}
