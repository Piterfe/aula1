import javax.swing.JOptionPane;

public class CalculaMedia {

    public static void main(String[] args) {

        // Leitura das notas usando interface gráfica
        double n1 = Double.parseDouble(
            JOptionPane.showInputDialog("Digite a primeira nota:")
        );

        double n2 = Double.parseDouble(
            JOptionPane.showInputDialog("Digite a segunda nota:")
        );

        double n3 = Double.parseDouble(
            JOptionPane.showInputDialog("Digite a terceira nota:")
        );

        // Cálculo da média
        double media = (n1 + n2 + n3) / 3;

        // Verificação da situação do aluno
        if (media >= 7) {
            JOptionPane.showMessageDialog(null, "Aprovado");
        } else {
            JOptionPane.showMessageDialog(null, "Exame");
        }
    }
}
