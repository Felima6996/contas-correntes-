package banco;
public class MovimentoContas {
    int CodContaM;
    double ValorMovimentoM;
    int TipoMovimentoM; 
    int StatusMovimentoM; 

    public MovimentoContas() {
        this(0, 0.0, 0, 0);
    }

    public MovimentoContas(int cod, double valor, int tipo, int status) {
        CodContaM = cod;
        ValorMovimentoM = valor;
        TipoMovimentoM = tipo;
        StatusMovimentoM = status;
    }
}
