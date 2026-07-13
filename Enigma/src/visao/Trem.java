package visao;

import erros.DecifragemInvalidaException;
import modelo.Chave;
import modelo.Cifra;
import servicos.TxtArq;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Trem {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        boolean running = true;
        ArrayList<Cifra> cifras = new ArrayList<>();

        while (running){
            System.out.println("Digite 1 para adicionar cifra");
            System.out.println("Digite 2 para decifrar");
            System.out.println("Digite 3 para tentar resolver cifra");
            System.out.println("Digite 4 para cifrar frase");
            System.out.println("Digite 5 para listar cifras");
            System.out.println("Digite 6 para salvar cifras");
            System.out.println("Digite 7 para importar cifras");
            System.out.println("Digite 0 para sair");

            int n;
            try{
                n = input.nextInt();
            }
            catch (InputMismatchException e){
                input.nextLine();
                n = 9;
                System.err.println("Esperado valor INTEIRO");
            }
            String mensagem = "";
            int c;
            Chave chave;
            Cifra cifra;
            TxtArq txt;
            switch (n){
                case 1:
                    input.nextLine();
                    System.out.println("Digite a mensagem cifrada:");
                    mensagem = input.nextLine();
                    System.out.println("Digite a chave:");
                    try {
                        c = input.nextInt();
                        chave = new Chave(c);
                        cifra = new Cifra(chave, mensagem);
                        cifras.add(cifra);
                    }
                    catch (InputMismatchException e){
                        input.nextLine();
                        System.err.println("Esperado valor INTEIRO");
                    }
                    break;
                case 2:
                    System.out.println("Digite o indice da cifra:");
                    try {
                        c = input.nextInt();
                        try {
                            System.out.println(cifras.get(c).decifrarMensagem());
                        }
                        catch (IndexOutOfBoundsException e){
                            System.err.println(e.getMessage());
                        }
                    }
                    catch (InputMismatchException e){
                        input.nextLine();
                        System.err.println("Esperado valor INTEIRO");
                    }
                    break;
                case 3:
                    System.out.println("Digite o indice da cifra:");
                    try {
                        c = input.nextInt();
                        input.nextLine();
                        System.out.println("Digite a tentativa de decifragem:");
                        mensagem = input.nextLine();
                        try {
                            cifras.get(c).verificarMensagem(mensagem);
                            System.out.println("Decifragem correta!");
                        } catch (DecifragemInvalidaException | IndexOutOfBoundsException e) {
                            System.err.println(e.getMessage());
                        }
                    }
                    catch (InputMismatchException e){
                        input.nextLine();
                        System.err.println("Esperado valor INTEIRO");
                    }
                    break;
                case 4:
                    input.nextLine();
                    System.out.println("Digite a mensagem a ser cifrada:");
                    mensagem = input.nextLine();
                    System.out.println("Digite a chave:");
                    try {
                        c = input.nextInt();
                        chave = new Chave(c);
                        cifra = new Cifra(chave, "");
                        System.out.println(cifra.cifrarMensagem(mensagem));
                    }
                    catch (InputMismatchException e){
                        input.nextLine();
                        System.err.println("Esperado valor INTEIRO");
                    }
                    break;
                case 5:
                    for (int i = 0; i < cifras.size(); i++){
                        System.out.println(i + " - " + cifras.get(i).getFraseCodificada());
                    }
                    break;
                case 6:
                    txt = new TxtArq("Cifras.txt");
                    txt.abrirArquivoGravacao();
                    for (Cifra e : cifras){
                        txt.gravarArquivo(e.getFraseCodificada(), e.getChave());
                    }
                    txt.fecharArquivoGravacao();
                    break;
                case 7:
                    txt = new TxtArq("Cifras.txt");
                    txt.abrirArquivoLeitura();
                    HashMap<String, Integer> retorno = txt.lerFrase();
                    txt.fecharArquivoLeitura();
                    retorno.forEach((key, value) -> {
                        Chave ch = new Chave(value);
                        Cifra cf = new Cifra(ch, key);
                        cifras.add(cf);
                    });
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Opcao invalida!");
                    break;
            }
        }
    }
}
