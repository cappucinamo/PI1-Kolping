import javax.swing.JOptionPane;
import java.util.Scanner;

public class Tela01Home {
    public static void main(String[] args){
        Home();
    }

    private static void telaInstitucional() {
        JOptionPane.showMessageDialog(null, "Tela Institucional");
    }

    private static void telaSobre() {
        JOptionPane.showMessageDialog(null, "Tela Sobre a Kolping");
    }

    private static void telaCursos() {
        JOptionPane.showMessageDialog(null, "Tela Cursos e Programas");
}
    private static void telaUnidades() {
        JOptionPane.showMessageDialog(null, "Tela Unidades e Contato");
    }

    private static void telaBlog() {
        JOptionPane.showMessageDialog(null, "Tela Blog Institucional");
    }

    private static void telaTrabalhe() {
        JOptionPane.showMessageDialog(null, "Tela Trabalhe Conosco");
    }

    private static void telaFale() {
        JOptionPane.showMessageDialog(null, "Tela Fale Conosco");
    }

    private static void telaLogin() {
        JOptionPane.showMessageDialog(null, "Tela Login");
    }

    private static void telaDigite() {
        JOptionPane.showMessageDialog(null, "Tela Doação");
    }

    private static void Home() {

        String opcao = "";

        while (!opcao.equals("0")){
            String texto = "KOLPING - Aldeia de Carapicuíba\n";

            String endereco = "Rua Exemplo, 123";
            String cidade = "Carapicuíba";

                String texto = "KOLPING - Aldeia de Carapicuíba\n"

                    + endereco + ", " + cidade + "\n\n"
                    + "\n\n"

                    + "2 - Institucional\n"
                    + "3 - Sobre a Kolping\n"
                    + "4 - Cursos e Programas\n"
                    + "5 - Unidades e Contato\n"
                    + "6 - Blog Institucional\n"
                    + "7 - Trabalhe Conosco\n"
                    + "8 - Fale Conosco\n"
                    + "9 - Login\n"
                    + "10 - Doação\n"
                    + "0 - Sair\n"

                    + "Digite o número da opção:";

            opcao = JOptionPane.showInputDialog(texto);

            if (opcao == null) {

                opcao = "0";
            }

            opcao = opcao.trim();

            switch (opcao){

                case "2":
                  telaInstitucional();
                  break;

                case "3":
                  telaSobre();
                  break;

                case "4":
                  telaCursos();
                  break;

                case "5":
                  telaUnidades();
                  break;

                case "6":
                  telaBlog();
                  break;

                case "7":
                  telaTrabalhe();
                  break;

                case "8":
                  telaFale();
                  break;

                case "9":
                  telaLogin();
                  break;

                case "10":
                  telaDigite();
                  break;

                case "0":
                break;

                default:
                    JOptionPane.showMessageDialog(null, "Opção inválida.");
            }

        }

    JOptionPane.showMessageDialog(null, "Aguardamos sua visita.");

    }

}
