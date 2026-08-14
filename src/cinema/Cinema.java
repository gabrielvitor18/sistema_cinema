package cinema;

import java.util.ArrayList;
import java.util.List;

public class Cinema {

    private int id;
    private String nome;
    private List<Sala> salas;

    public Cinema() {
        this.salas = new ArrayList<>();
    }

    public Cinema(int id, String nome) {
        this.id = id;
        this.nome = nome;
        this.salas = new ArrayList<>();
    }

    public void adicionarSala(Sala sala) {
        salas.add(sala);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<Sala> getSalas() {
        return salas;
    }

    public void setSalas(List<Sala> salas) {
        this.salas = salas;
    }
}