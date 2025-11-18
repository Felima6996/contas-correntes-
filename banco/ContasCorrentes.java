package banco;
public class ContasCorrentes {
    int CodContaC;
    String NomeClienteC;
    double SaldoContaC;
    double LimiteContaC;
    int TipoContaC;

    public ContasCorrentes() {
        this(0, "", 0.0, 0.0, 0);
    }

    public ContasCorrentes(int cod, String nome, double saldo, double limite, int tipo) {
        CodContaC = cod;
        NomeClienteC = nome;
        SaldoContaC = saldo;
        LimiteContaC = limite;
        TipoContaC = tipo;
    }
}
