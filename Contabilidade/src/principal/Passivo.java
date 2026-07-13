package principal;

public interface Passivo {
    double salario = 1412; //salario mensal fixo
    double hora = 65; //valor da hora do funcionario (extra ou terceirizado)
    double percentual = 6; //valor da % de comissao de venda

    double getValorAPagar(int diapag, int mespag);
}
