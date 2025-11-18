package banco;
import java.io.*;
import javax.swing.*;
import java.util.*;
public class Principal {
    ContasCorrentes[] contas = new ContasCorrentes[50];
    MovimentoContas[] movimentos = new MovimentoContas[100];
    ContasAtualizadas[] atualizadas = new ContasAtualizadas[50];

    int qtdContas = 0;
    int qtdMovimentos = 0;
    int qtdAtualizadas = 0;

    public void cadastraContas() {
        Random random = new Random();
        int qtd = Integer.parseInt(JOptionPane.showInputDialog("Quantas contas deseja cadastrar?"));
        for (int i = 0; i < qtd; i++) {
            contas[qtdContas] = new ContasCorrentes();
            contas[qtdContas].CodContaC = Integer.parseInt(JOptionPane.showInputDialog("Codigo da conta:"));
            contas[qtdContas].NomeClienteC = JOptionPane.showInputDialog("Nome do cliente:");
            contas[qtdContas].SaldoContaC = random.nextInt(5600);
            contas[qtdContas].LimiteContaC = random.nextInt(9000);
            contas[qtdContas].TipoContaC = Integer.parseInt(JOptionPane.showInputDialog("Tipo da conta:\n1 - Física\n2 - Conjunta\n3 - Jurídica\n4 - Especial"));
            qtdContas++;
        }
        JOptionPane.showMessageDialog(null, "Contas cadastradas com sucesso!");
    }

    public void cadastraMovimentos() {
        int qtd = Integer.parseInt(JOptionPane.showInputDialog("Quantos movimentos deseja cadastrar?"));
        for (int i = 0; i < qtd; i++) {
            movimentos[qtdMovimentos] = new MovimentoContas();
            movimentos[qtdMovimentos].CodContaM = Integer.parseInt(JOptionPane.showInputDialog("Codigo da conta:"));
            movimentos[qtdMovimentos].ValorMovimentoM = Double.parseDouble(JOptionPane.showInputDialog("Valor do movimento:"));
            movimentos[qtdMovimentos].TipoMovimentoM = Integer.parseInt(JOptionPane.showInputDialog("Tipo do movimento:\n1 - Credito\n2 - Debito"));
            movimentos[qtdMovimentos].StatusMovimentoM = Integer.parseInt(JOptionPane.showInputDialog("Status do movimento:\n1 - Ativo\n2 - Inativo"));
            qtdMovimentos++;
        }
        JOptionPane.showMessageDialog(null, "Movimentos cadastrados com sucesso!");
    }

    public void geraContasAtualizadas() {
    qtdAtualizadas = 0;
    for (int i = 0; i < qtdContas; i++) {
        double saldoFinal = contas[i].SaldoContaC;
        
        for (int j = 0; j < qtdMovimentos; j++) {
            if (movimentos[j].CodContaM == contas[i].CodContaC && movimentos[j].StatusMovimentoM == 1) {

                if (movimentos[j].TipoMovimentoM == 2 && movimentos[j].ValorMovimentoM > contas[i].LimiteContaC) {
                    JOptionPane.showMessageDialog(null, "Erro: valor do movimento é maior do que o limite");
                     movimentos[j].StatusMovimentoM = 0;
                    continue; 
                }

                if (movimentos[j].TipoMovimentoM == 1) {
                    saldoFinal += movimentos[j].ValorMovimentoM; // crédito
                } else if (movimentos[j].TipoMovimentoM == 2) {
                    saldoFinal -= movimentos[j].ValorMovimentoM; // débito
                }
            }
        }
        atualizadas[qtdAtualizadas] = new ContasAtualizadas(
                contas[i].CodContaC,
                contas[i].NomeClienteC,
                saldoFinal,
                contas[i].LimiteContaC,
                contas[i].TipoContaC
        );
        qtdAtualizadas++;
    }

    try (BufferedWriter writer = new BufferedWriter(new FileWriter("ContasAtualizadas.txt"))) {
        for (int i = 0; i < qtdAtualizadas; i++) {
            writer.write("Código da Conta: " + atualizadas[i].CodContaA + "\n");
            writer.write("Nome do Cliente: " + atualizadas[i].NomeClienteA + "\n");
            writer.write("Saldo Atualizado: R$ " + atualizadas[i].SaldoContaA + "\n");
            writer.write("Limite da Conta: R$ " + atualizadas[i].LimiteContaA + "\n");
            writer.write("Tipo da Conta: " + atualizadas[i].TipoContaA + "\n");
            writer.write("-------------------------------------------\n");
        }

        writer.flush();
        JOptionPane.showMessageDialog(null, "Arquivo 'ContasAtualizadas.txt' gerado com sucesso!");
    } catch (IOException e) {
        JOptionPane.showMessageDialog(null, "Erro ao gravar arquivo: " + e.getMessage());
    }

    JOptionPane.showMessageDialog(null, "Contas atualizadas com sucesso!");
}
    public void consultaContas() {
        System.out.println("\n===== CONTAS CORRENTES =====");
        for (int i = 0; i < qtdContas; i++) {
            System.out.println("Codigo: " + contas[i].CodContaC);
            System.out.println("Nome: " + contas[i].NomeClienteC);
            System.out.println("Saldo: " + contas[i].SaldoContaC);
            System.out.println("Limite: " + contas[i].LimiteContaC);
            System.out.println("Tipo: " + contas[i].TipoContaC);
            System.out.println("------------------------------------");
        }
    }

    public void consultaMovimentos() {
        System.out.println("\n===== MOVIMENTOS =====");
        for (int i = 0; i < qtdMovimentos; i++) {
            System.out.println("Codigo da conta: " + movimentos[i].CodContaM);
            System.out.println("Valor: " + movimentos[i].ValorMovimentoM);
            System.out.println("Tipo: " + (movimentos[i].TipoMovimentoM == 1 ? "Credito" : "Debito"));
            System.out.println("Status: " + (movimentos[i].StatusMovimentoM == 1 ? "Ativo" : "Inativo"));
            System.out.println("------------------------------------");
        }
    }

    public void consultaAtualizadas() {
        System.out.println("\n===== CONTAS ATUALIZADAS =====");
        for (int i = 0; i < qtdAtualizadas; i++) {
            System.out.println("Codigo: " + atualizadas[i].CodContaA);
            System.out.println("Nome: " + atualizadas[i].NomeClienteA);
            System.out.println("Saldo Atualizado: " + atualizadas[i].SaldoContaA);
            System.out.println("Limite: " + atualizadas[i].LimiteContaA);
            System.out.println("Tipo: " + atualizadas[i].TipoContaA);
            System.out.println("------------------------------------");
        }
    }
}
