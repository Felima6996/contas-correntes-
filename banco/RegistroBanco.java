package banco;
import javax.swing.*;
import java.io.IOException;
public class RegistroBanco {
    public static void main(String[] args) throws IOException {
        Principal p = new Principal(); 
        int opc = 0;

        while (opc != 9) {
            opc = Integer.parseInt(JOptionPane.showInputDialog(
                "          MENU PRINCIPAL\n" +
                "1 - Cadastra Contas Correntes\n" +
                "2 - Cadastra Movimento\n" +
                "3 - Gera Contas Atualizadas\n" +
                "4 - Consulta Cadastros\n" +
                "9 - FIM"));

            switch (opc) {
                case 1:
                p.cadastraContas();
                break;
                case 2:
                p.cadastraMovimentos();
                break;
                case 3:
                p.geraContasAtualizadas();
                break;
                case 4:
                    int opConsulta = 0;
                    while (opConsulta != 9) {
                        opConsulta = Integer.parseInt(JOptionPane.showInputDialog(
                            "        CONSULTA CADASTROS\n" +
                            "1 - Contas Correntes\n" +
                            "2 - Movimento\n" +
                            "3 - Atualizado\n" +
                            "9 - FIM"));

                        switch (opConsulta) {
                            case 1:
                            p.consultaContas();
                            break;
                            case 2:
                            p.consultaMovimentos();
                            break;
                            case 3:
                            p.consultaAtualizadas();
                            break;
                            case 9:
                            JOptionPane.showMessageDialog(null, "Voltando ao menu principal...");
                            break;
                            default:
                            JOptionPane.showMessageDialog(null, "Opcao invalida!");
                        }
                    }
                    break;

                case 9:
                JOptionPane.showMessageDialog(null, "Programa finalizado!");
                System.exit(0);
                break;
                default:
                JOptionPane.showMessageDialog(null, "Opcao invalida!");
            }
        }
    }
}
