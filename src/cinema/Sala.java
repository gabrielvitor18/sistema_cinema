package cinema;

import java.util.ArrayList;
import java.util.List;

public class Sala {

    private int id;
    private int numero;
    private int capacidade;

    private Cinema cinema;
    private List<Sessao> sessoes;

    public Sala() {
        this.sessoes = new ArrayList<>();
    }

    public Sala(int id, int numero, int capacidade, Cinema cinema) {
        this.id = id;
        this.numero = numero;
        this.capacidade = capacidade;
        this.cinema = cinema;
        this.sessoes = new ArrayList<>();
    }

    public void adicionarSessao(Sessao sessao) {
        sessoes.add(sessao);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public int getCapacidade() {
        return capacidade;
    }

    public void setCapacidade(int capacidade) {
        this.capacidade = capacidade;
    }

    public Cinema getCinema() {
        return cinema;
    }

    public void setCinema(Cinema cinema) {
        this.cinema = cinema;
    }

    public List<Sessao> getSessoes() {
        return sessoes;
    }

    public void setSessoes(List<Sessao> sessoes) {
        this.sessoes = sessoes;
    }
}