package banco;
public class ContasAtualizadas {
    int CodContaA;
    String NomeClienteA;
    double SaldoContaA;
    double LimiteContaA;
    int TipoContaA;

    public ContasAtualizadas() {
        this(0, "", 0.0, 0.0, 0);
    }

    public ContasAtualizadas(int cod, String nome, double saldo, double limite, int tipo) {
        CodContaA = cod;
        NomeClienteA = nome;
        SaldoContaA = saldo;
        LimiteContaA = limite;
        TipoContaA = tipo;
    }
}
