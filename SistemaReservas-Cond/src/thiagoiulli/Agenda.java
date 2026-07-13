package thiagoiulli;

import java.time.LocalDate;
import java.util.ArrayList;

public class Agenda {
    private ArrayList<Reserva> reservas;

    public Agenda(){
        reservas = new ArrayList<>();
    }

    public ArrayList<Reserva> pesquisarReservas(){
        return reservas;
    }

    public ArrayList<Reserva> pesquisarReservas(LocalDate data){
        ArrayList<Reserva> rs = new ArrayList<>();
        for (Reserva e : reservas){
            if (e.getDataInicio().getYear() == data.getYear() && e.getDataInicio().getMonth() == data.getMonth() && e.getDataInicio().getDayOfMonth() == data.getDayOfMonth()){
                rs.add(e);
            }
        }
        if (rs.isEmpty()){
            return null;
        }
        return rs;
    }

    public ArrayList<Reserva> pesquisarReservas(boolean validada){
        ArrayList<Reserva> rs = new ArrayList<>();
        for (Reserva e : reservas){
            if (e.isValidada() == validada && !e.isRejeitada()){
                rs.add(e);
            }
        }
        if (rs.isEmpty()){
            return null;
        }
        return rs;
    }

    public ArrayList<Reserva> pesquisarReservas(String nomeMorador){
        ArrayList<Reserva> rs = new ArrayList<>();
        for (Reserva e : reservas){
            if (e.getNomeMorador().equals(nomeMorador)){
                rs.add(e);
            }
        }
        if (rs.isEmpty()){
            return null;
        }
        return rs;
    }

    public boolean adicionarReserva(Reserva r){
        for (Reserva e : reservas){
            if (!(r.getDataInicio().isBefore(e.getDataInicio()) && r.getDataFinal().isBefore(e.getDataInicio()))){
                return false;
            }
            if(!(r.getDataInicio().isAfter(e.getDataInicio()) && r.getDataInicio().isAfter(e.getDataFinal()))){
                return false;
            }
        }
        reservas.add(r);
        return true;
    }
}
