package cinema;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Sessao {

    private int id;
    private LocalDateTime horario;

    private Filme filme;
    private Sala sala;
    private List<Ingresso> ingressos;

    public Sessao() {
        this.ingressos = new ArrayList<>();
    }

    public Sessao(
            int id,
            LocalDateTime horario,
            Filme filme,
            Sala sala) {

        this.id = id;
        this.horario = horario;
        this.filme = filme;
        this.sala = sala;
        this.ingressos = new ArrayList<>();
    }

    public int getIngressosDisponiveis() {
        return sala.getCapacidade() - ingressos.size();
    }

    public boolean estaEncerrada() {
        return LocalDateTime.now().isAfter(horario);
    }

    public boolean adicionarIngresso(Ingresso ingresso) {

        if (estaEncerrada()) {
            return false;
        }

        if (getIngressosDisponiveis() <= 0) {
            return false;
        }

        ingressos.add(ingresso);
        return true;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDateTime getHorario() {
        return horario;
    }

    public void setHorario(LocalDateTime horario) {
        this.horario = horario;
    }

    public Filme getFilme() {
        return filme;
    }

    public void setFilme(Filme filme) {
        this.filme = filme;
    }

    public Sala getSala() {
        return sala;
    }

    public void setSala(Sala sala) {
        this.sala = sala;
    }

    public List<Ingresso> getIngressos() {
        return ingressos;
    }

    public void setIngressos(List<Ingresso> ingressos) {
        this.ingressos = ingressos;
    }
}