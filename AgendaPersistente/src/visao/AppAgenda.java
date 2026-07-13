package visao;

import java.util.Scanner;
import negocio.Agenda;
import negocio.Contato;
import negocio.ContatoInexistenteException;

public class AppAgenda {
    private static Agenda agenda;
    public static void main(String[] args) {
        agenda = new Agenda();
        boolean r = true;
        while (r){
            Scanner input = new Scanner(System.in);
            System.out.println("Agenda da tia Lu, veja o menu:");
            System.out.println("Digite 1 para adicionar contato");
            System.out.println("Digite 2 para alterar contato");
            System.out.println("Digite 3 para pesquisar contato");
            System.out.println("Digite 4 para listar contato");
            System.out.println("Digite 5 para remover contato");
            System.out.println("Digite 6 para persistir agenda");
            System.out.println("Digite 7 para importar agenda");
            System.out.println("Digite 0 para sair");
            int n;
            n = input.nextInt();
            switch (n){
                case 1:
                    input.nextLine();
                    System.out.println("é favorito? S/N");
                    char ch = input.next().charAt(0);
                    boolean f = char_to_str(ch);
                    input.nextLine();
                    System.out.println("Digite o nome:");
                    String nome = input.nextLine();
                    System.out.println("Digite o endereco:");
                    String endereco = input.nextLine();
                    System.out.println("Digite o telefone:");
                    String telefone = input.nextLine();
                    System.out.println("Digite o email:");
                    String email = input.nextLine();
                    Contato c = new Contato(f, nome, endereco, telefone, email);
                    if (agenda.adicionarContato(c)){
                        System.out.println("Contato adicionado!");
                    }
                    else{
                        System.out.println("Erro adicionando contato");
                    }
                    break;
                case 2:
                    input.nextLine();
                    Contato c2;
                    System.out.println("Digite o nome do contato a ser alterado:");
                    String name = input.nextLine();
                    try{
                        if ((c2 = agenda.pesquisarContato(name)) != null){
                            System.out.println("é favorito? S/N");
                            char chr = input.next().charAt(0);
                            boolean fav = char_to_str(chr);
                            input.nextLine();
                            System.out.println("Digite o novo nome: (enter para nao alterar)");
                            String nme = input.nextLine();
                            if (nme.isEmpty()){
                                nme = c2.getNome();
                            }
                            System.out.println("Digite o novo endereco: (enter para nao alterar)");
                            String end = input.nextLine();
                            if (end.isEmpty()){
                                end = c2.getEndereco();
                            }
                            System.out.println("Digite o novo telefone: (enter para nao alterar)");
                            String tel = input.nextLine();
                            if (tel.isEmpty()){
                                tel = c2.getTelefone();
                            }
                            System.out.println("Digite o novo email: (enter para nao alterar)");
                            String mail = input.nextLine();
                            if (mail.isEmpty()){
                                mail = c2.getEmail();
                            }
                            Contato c3 = new Contato(fav, nme, end, tel, mail);
                            if (agenda.editarContato(name, c3)){
                                System.out.println("Contato alterado!");
                            }
                            else{
                                System.out.println("Erro alterando contato!");
                            }
                        }
                    }
                    catch(ContatoInexistenteException e){
                        System.err.println(e.getMessage());
                    }
                    break;
                case 3:
                    input.nextLine();
                    System.out.println("Digite o nome do contato para pesquisar:");
                    String nm = input.nextLine();
                    Contato c1;
                    try{
                        if ((c1 = agenda.pesquisarContato(nm)) != null){
                            System.out.println("favorito: " + c1.isFavorito());
                            System.out.println("Nome: " + c1.getNome());
                            System.out.println("Endereco: " + c1.getEndereco());
                            System.out.println("Telefone: " + c1.getTelefone());
                            System.out.println("Email: " + c1.getEmail());
                        }
                    }
                    catch (ContatoInexistenteException e){
                        System.err.println(e.getMessage());
                    }
                    break;
                case 4:
                    System.out.println(agenda.lerAgenda());
                    break;
                case 5:
                    input.nextLine();
                    System.out.println("Digite o nome do contato a ser removido:");
                    String nomme;
                    nomme = input.nextLine();
                    if(agenda.removerContato(nomme)){
                        System.out.println("Contato removido!");
                    }
                    else{
                        System.out.println("erro removendo contato");
                    }
                    break;
                case 6:
                    agenda.persistirAgenda();
                    System.out.println("Agenda salva no disco!");
                    break;
                case 7:
                    agenda.importarAgenda();
                    System.out.println("Agenda importada do disco!");
                    break;
                case 0:
                    r = false;
                    break;
                default:
                    System.out.println("Opcao invalida!");
                    break;
            }
        }
    }

    private static boolean char_to_str(char c){
        boolean f;
        if (c == 'S'){
            f = true;
        }
        else{
            f = false;
        }
        return f;
    }
}
