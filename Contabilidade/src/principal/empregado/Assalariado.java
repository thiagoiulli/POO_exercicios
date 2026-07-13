package principal.empregado;

public class Assalariado extends Empregado{
    private double horasExtras;

    public Assalariado(String nome, int id, double horasExtras){
        super(nome, id);
        this.horasExtras = horasExtras;
    }

    @Override
    public double getValorAPagar(int diapag, int mespag) {
        return (salario + horasExtras*hora);
    }
}
