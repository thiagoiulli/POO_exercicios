package thiagoiulli;

import java.time.LocalDateTime;

public class Reserva {
    private String nomeMorador;
    private LocalDateTime dataInicio;
    private LocalDateTime dataFinal; //tratar pra nao passar de 23:59
    private boolean validada;
    private boolean rejeitada;
    private int cadastroAdmin;

    public Reserva(String nomeMorador,LocalDateTime dataInicio, LocalDateTime dataFinal){
        this.nomeMorador = nomeMorador;
        this.dataInicio = dataInicio;
        this.dataFinal = dataFinal;
        this.validada = false;
        this.rejeitada = false;
        this.cadastroAdmin = 0;
    }

    public void ValidarReserva(int cadastroAdmin){
        this.cadastroAdmin = cadastroAdmin;
        this.validada = true;
    }

    public void RejeitarReserva(int cadastroAdmin){
        this.cadastroAdmin = cadastroAdmin;
        this.rejeitada = true;
    }

    public String getNomeMorador() {
        return nomeMorador;
    }


    public LocalDateTime getDataInicio() {
        return dataInicio;
    }

    public LocalDateTime getDataFinal() {
        return dataFinal;
    }

    public boolean isValidada() {
        return validada;
    }

    public boolean isRejeitada() {
        return rejeitada;
    }

    public int getCadastroAdmin() {
        return cadastroAdmin;
    }
}
