package thiagoiulli;

public class Morador extends Usuario{
    private int apartamento;

    public Morador(String nome, String telefone, int apartamento){
        super(nome, telefone);
        this.apartamento = apartamento;
    }

    public int getApartamento() {
        return apartamento;
    }

    public void setApartamento(int apartamento) {
        this.apartamento = apartamento;
    }
}
