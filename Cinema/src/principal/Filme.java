package principal;

public class Filme {
    private String titulo;
    private String genero;
    private String diretor;
    private int ano;
    private double valor;
    private Sala sala;

    public Filme(String titulo, String genero, String diretor, int ano, double valor, Sala sala){
        this.titulo = titulo;
        this.genero = genero;
        this.diretor = diretor;
        this.ano = ano;
        this.valor = valor;
        this.sala = sala;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getGenero() {
        return genero;
    }

    public String getDiretor() {
        return diretor;
    }

    public int getAno() {
        return ano;
    }

    public double getValor(){
        return valor;
    }

    public Sala getSala() {
        return sala;
    }
}
