package cinema;

import java.time.LocalDateTime;

public class Main {

    public static void main(String[] args) {

        Cinema cinema = new Cinema(
                1,
                "Cinema Central"
        );

        Sala sala = new Sala(
                1,
                1,
                100,
                cinema
        );

        cinema.adicionarSala(sala);

        Filme filme = new Filme(
                1,
                "Interestelar",
                169
        );

        Sessao sessao = new Sessao(
                1,
                LocalDateTime.now().plusHours(2),
                filme,
                sala
        );

        sala.adicionarSessao(sessao);

        Cliente cliente = new Cliente(
                1,
                "Gabriel"
        );

        Funcionario funcionario = new Funcionario(
                1,
                "Carlos"
        );

        Ingresso ingresso = new Ingresso(
                1,
                TipoIngresso.INTEIRA,
                30.00,
                sessao,
                cliente,
                funcionario
        );

        if (sessao.adicionarIngresso(ingresso)) {

            cliente.adicionarIngresso(ingresso);
            funcionario.adicionarIngresso(ingresso);

            System.out.println("Ingresso vendido com sucesso.");

        } else {
            System.out.println("Não foi possível vender o ingresso.");
        }

        System.out.println(
                "Filme: " + sessao.getFilme().getTitulo()
        );

        System.out.println(
                "Sala: " + sessao.getSala().getNumero()
        );

        System.out.println(
                "Ingressos disponíveis: "
                        + sessao.getIngressosDisponiveis()
        );
    }
}