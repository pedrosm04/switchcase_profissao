



import javax.swing.JOptionPane;

public class main {

    public static void main(String[] args) {
        String profissao;
        String controle;

        controle = JOptionPane.showInputDialog("Qual a profissão de Tiburcio?"
                + " \ne - engenheiro "
                + "\nm - médico \np - programador"
                + "\nd - designer \na - advogado ");

        switch (controle) {
            case "e":
                profissao = "engenheiro";
                break;
            case "m":
                profissao = "médico";
                break;
            case "p":
                profissao = "programador";
                break;
            case "d":
                profissao = "designer";
                break;
            case "a":
                profissao = "advogado";
                break;
            default:
                profissao = "desempregado";

        }
        JOptionPane.showMessageDialog(null, "Tiburcio é " + profissao);

    }
}
