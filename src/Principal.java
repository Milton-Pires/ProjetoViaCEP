import java.io.IOException;
import java.util.Scanner;

public class Principal {
    static void main() throws IOException, InterruptedException {
        Scanner grava = new Scanner(System.in);
        ConsultaCEP consultaCEP = new ConsultaCEP();
        System.out.println("Digite o CEP  a ser pesquisado: ");
        var cep = grava.nextLine();

        try{
            Endereco novoEndereco = consultaCEP.buscaEndereco(cep);
            System.out.println(novoEndereco);
            GeradorDeArquivo geradorDeArquivo = new GeradorDeArquivo();
            geradorDeArquivo.salvaJson(novoEndereco);

        }
        catch (RuntimeException | IOException e){
            System.out.println(e.getMessage());
            System.out.println("Finalizando programa...");
        }


    }
}
