package thiagoiulli;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Scanner;

public class Trem {
    private static Scanner input = new Scanner(System.in);
    private static ArrayList<Morador> moradores = new ArrayList<>();
    private static ArrayList<Admin> administradores = new ArrayList<>();
    private static Agenda agenda = new Agenda();
    public static void main(String[] args) {
        Admin a1 = new Admin("thiago", "12313", 123);
        Admin a2 = new Admin("luciana", "821318", 456);
        administradores.add(a1);
        administradores.add(a2);

        Morador m1 = new Morador("jose", "123456", 123);
        Morador m2 = new Morador("maria", "987319", 456);
        Morador m3 = new Morador("marcio", "237193", 789);
        moradores.add(m1);
        moradores.add(m2);
        moradores.add(m3);

        boolean running = true;
        while(running){
            System.out.println("Digite 1 se for administrador");
            System.out.println("Digite 2 se for morador");
            System.out.println("DIgite 0 para sair");
            int n = input.nextInt();
            switch (n){
                case 1:
                    MenuAdmin();
                    break;
                case 2:
                    MenuMorador();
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

    private static void MenuAdmin(){
        System.out.println("Digite seu cadastro");
        int n = input.nextInt();
        boolean autenticado = false;
        for (Admin a : administradores){
            if (a.getCadastro() == n){
                System.out.println("Bem vindo, " + a.getNome());
                autenticado = true;
                break;
            }
        }
        if(autenticado){
            System.out.println("Reservas com status pendente:");
            ArrayList<Reserva> r = agenda.pesquisarReservas(false);
            if (r != null){
                for (Reserva t : r){
                    System.out.println("Nome: " + t.getNomeMorador());
                    System.out.println("Data: " + t.getDataInicio().getDayOfMonth() + "/" + t.getDataInicio().getMonth() + "/" + t.getDataInicio().getYear());
                    //fazer sistema de aceitar e rejeitar
                }
            }
            else{
                System.out.println("Sem reservas pendetes!");
            }
        }
        else{
            System.out.println("cadastro incorreto");
        }
    }

    private static void MenuMorador(){
        System.out.println("Digite seu apartamento");
        int n = input.nextInt();
        boolean autenticado = false;
        for (Morador m : moradores){
            if (m.getApartamento() == n){
                System.out.println("Bem vindo, " + m.getNome());
                autenticado = true;
                break;
            }
        }
        if(autenticado){
            System.out.println("Digite 1 para adicionar reserva");
            System.out.println("Digite 2 para buscar reservas aprovadas");
            System.out.println("Digite 3 para buscar suas reservas");
            System.out.println("Digite 4 para buscar reservas em uma data");
            int b = input.nextInt();
            LocalDateTime l;
            switch (b){
                case 1:
                    System.out.println("Digite a data de inicio: DD/MM/YYY");
            }
        }
        else{
            System.out.println("apartamento incorreto");
        }
    }
}
