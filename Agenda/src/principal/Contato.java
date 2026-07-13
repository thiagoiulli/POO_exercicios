package principal;

public class Contato {
    private boolean favorito;
    private String nome;
    private String endereco;
    private String telefone;
    private String email;

    public Contato(boolean favorito, String nome, String endereco, String telefone, String email){
        this.favorito = favorito;
        this.nome = nome;
        this.endereco = endereco;
        this.telefone = telefone;
        this.email = email;
    }

    public Contato(){
        this.favorito = false;
        this.nome = "";
        this.endereco = "";
        this.telefone = "";
        this.email = "";
    }

    public boolean isFavorito() {
        return favorito;
    }

    public void setFavorito(boolean favorito) {
        this.favorito = favorito;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
