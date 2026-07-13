package thiagoiulli;

public class Admin extends Usuario{
    private int cadastro;

    public Admin(String nome, String telefone, int cadastro){
        super(nome, telefone);
        this.cadastro = cadastro;
    }

    public int getCadastro() {
        return cadastro;
    }

    public void setCadastro(int cadastro) {
        this.cadastro = cadastro;
    }
}
