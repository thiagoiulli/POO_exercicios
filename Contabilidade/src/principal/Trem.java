package principal;

import principal.conta.Concessionaria;
import principal.conta.Titulo;
import principal.empregado.Assalariado;
import principal.empregado.AssalariadoComissionado;
import principal.empregado.Comissionado;
import principal.empregado.Terceirizado;

public class Trem {
    public static void main(String[] args) {
        Concessionaria c1 = new Concessionaria(10, 10, 1200);
        Titulo t1 = new Titulo(10, 10, 1500);
        Assalariado a1 = new Assalariado("Joao", 2, 2);
        AssalariadoComissionado ac1 = new AssalariadoComissionado("Maria", 5, 2000, 10);
        Comissionado ec1 = new Comissionado("jose", 7, 5000);
        Terceirizado et1 = new Terceirizado("mariana", 9, 100);

        ControlePagamento.adicionarPassivo(c1);
        ControlePagamento.adicionarPassivo(t1);
        ControlePagamento.adicionarPassivo(a1);
        ControlePagamento.adicionarPassivo(ac1);
        ControlePagamento.adicionarPassivo(ec1);
        ControlePagamento.adicionarPassivo(et1);

        System.out.println("Valor total: " + ControlePagamento.getValorTotal(5, 10));
        System.out.println("Pagamento a empregados: " + ControlePagamento.getValorTotalEmpregado(5, 10));
        System.out.println("Pagamento a contas: " + ControlePagamento.getValorTotalConta(5, 10));
    }
}
