package principal.empregado;

public class Terceirizado extends Empregado{
    private double horasTrabalhadas;

    public Terceirizado(String nome, int id, double horasTrabalhadas){
        super(nome, id);
        this.horasTrabalhadas = horasTrabalhadas;
    }

    @Override
    public double getValorAPagar(int diapag, int mespag) {
        return horasTrabalhadas*hora;
    }
}
