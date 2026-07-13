package principal;

import principal.conta.Conta;
import principal.empregado.Empregado;

import java.util.ArrayList;

public class ControlePagamento {
    private static ArrayList<Passivo> pagamentos = new ArrayList<>();

    public static void adicionarPassivo(Passivo p){
        pagamentos.add(p);
    }

    public static double getValorTotalEmpregado(int diapgto, int mespgto){
        double total = 0;
        for (Passivo p : pagamentos){
            if (p instanceof Empregado){
                total += p.getValorAPagar(diapgto, mespgto);
            }
        }
        return total;
    }

    public static double getValorTotalConta(int diapgto, int mespgto){
        double total = 0;
        for (Passivo p : pagamentos){
            if (p instanceof Conta){
                total += p.getValorAPagar(diapgto, mespgto);
            }
        }
        return total;
    }

    public static double getValorTotal(int diapgto, int mespgto){
        return getValorTotalConta(diapgto, mespgto) + getValorTotalEmpregado(diapgto, mespgto);
    }
}
