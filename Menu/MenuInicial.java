package Menu;
import Contatos.Contato;

import java.util.Scanner;

public class MenuInicial {
    Contato contato = new Contato();
    public void menuInicial(){
        Scanner scanner = new Scanner(System.in);
        int user;
        do {
            System.out.println("Opções: ");
            System.out.print(
                    """
                            (1) ADICIONAR CONTATO
                            (2) LISTA DE CONTATO
                            (3) PROCURAR CONTATO
                            (4) REMOVER CONTATO
                            (5) SAIR
                            Escolha uma opção:\s""");
            user = scanner.nextInt();
            scanner.nextLine();
            while (user < 1 || user > 5) {
                System.out.println("(" + user + ")" + " Não é um valor válido.");
                System.out.print("Digite uma opção válida: ");
                user = scanner.nextInt();
            }
            if (user == 1) {
                contato.addContact();
            }
            if (user == 2) {
                contato.contactList();
            }
            if (user == 3) {
                contato.searchContact();
            }
            if (user == 4){
                contato.removeContact();
            }

        } while (user != 5);
        System.out.println("Obrigado pela preferência, até logo!");
        scanner.close();
    }

}
