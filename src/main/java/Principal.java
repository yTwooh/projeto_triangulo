import javax.swing.JOptionPane;

public class Principal {

    public static void main(String[] args) {
        //Variaveis
        double base, altura, area;
        //Entrada
        base = Double.parseDouble(JOptionPane.showInputDialog("Digite a base"));
        altura = Double.parseDouble(JOptionPane.showInputDialog("Digite a base"));
        //Processamento
        area = (base * altura)/2.0;
        //Saida
        JOptionPane.showMessageDialog(null, "A área é " + area);
    }
}
