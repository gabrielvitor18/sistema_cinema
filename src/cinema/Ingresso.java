package cinema;

public class Ingresso {

    private int id;
    private TipoIngresso tipo;
    private double valor;

    private Sessao sessao;
    private Cliente cliente;
    private Funcionario funcionario;

    public Ingresso() {
    }

    public Ingresso(
            int id,
            TipoIngresso tipo,
            double valor,
            Sessao sessao,
            Cliente cliente,
            Funcionario funcionario) {

        this.id = id;
        this.tipo = tipo;
        this.valor = valor;
        this.sessao = sessao;
        this.cliente = cliente;
        this.funcionario = funcionario;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public TipoIngresso getTipo() {
        return tipo;
    }

    public void setTipo(TipoIngresso tipo) {
        this.tipo = tipo;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public Sessao getSessao() {
        return sessao;
    }

    public void setSessao(Sessao sessao) {
        this.sessao = sessao;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Funcionario getFuncionario() {
        return funcionario;
    }

    public void setFuncionario(Funcionario funcionario) {
        this.funcionario = funcionario;
    }
}