package Contatos;
import Menu.MenuInicial;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Contato implements InterfaceContact {
    HashMap<String, String> contatosAgenda = new HashMap<>();
    Scanner scanner = new Scanner(System.in);
    String userName;
    String userNumber;
    @Override
    public void contactList() {
        if (contatosAgenda.isEmpty()) {
            System.out.println("DEBUG - Contatos atuais: " + contatosAgenda);
            System.out.println("Agenda vazia.");
        } else {
            System.out.println("Contatos salvos:");
            for (Map.Entry<String, String> entry : contatosAgenda.entrySet()) {
                System.out.println("NOME: " + entry.getKey() + " TELEFONE: " + entry.getValue());
            }
        }
        System.out.println();

    }
    @Override
    public void addContact(){
        System.out.print("Digite o nome: ");
        userName = scanner.nextLine();
        System.out.print("Digite o número: ");
        userNumber = scanner.nextLine();
        contatosAgenda.put(userName, userNumber);
        System.out.println("Contado adicionado com sucesso!");
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public void searchContact() {
        if(contatosAgenda.isEmpty()){
            System.out.println("Lista de contatos vazia. Por favor, adicione um contato primeiro.");
            return;
        }
        System.out.print("Digite o nome da pessoa que deseja procurar: ");
        String userSearched = scanner.nextLine().trim().toLowerCase();
        for (String nome : contatosAgenda.keySet()) {
            String firstname = userSearched.split(" ")[0];
            if(nome.contains(firstname)){
                System.out.println("NOME: " + nome + " TELEFONE: " + contatosAgenda.get(nome));
                return;
            }
            if (userSearched.equals(nome.toLowerCase().trim())) {
                System.out.println("NOME: " + nome + " " + "TELEFONE: " + contatosAgenda.get(userSearched));
                MenuInicial menu = new MenuInicial();
                menu.menuInicial();
                return;
            }
        }
        System.out.println("nome inválido ou inexistente! ");
        int user = 0;
        while (user < 1 || user > 2) {
            System.out.println("""
                        (1) TENTAR NOVAMENTE
                        (2) MENU\s""");
            System.out.print("Escolha uma opção: ");
            user = scanner.nextInt();
            scanner.nextLine();
        }
        if (user == 1) {
            searchContact();
        }
        else {
            MenuInicial menu = new MenuInicial();
            menu.menuInicial();
        }
    }

    @Override
    public void removeContact() {
        if(contatosAgenda.isEmpty()){
            System.out.println("Lista de contatos vazia. Por favor, adicione um contato primeiro.");
            return;
        }
        System.out.print("Digite o nome da pessoa que deseja remover: ");
        String userSearched = scanner.nextLine().trim().toLowerCase();
        for (String nome : contatosAgenda.keySet()) {
            String firstname = userSearched.split(" ")[0];
            if(nome.contains(firstname)){
                System.out.println("NOME: " + nome + " TELEFONE: " + contatosAgenda.remove(nome, contatosAgenda.get(nome)));
                System.out.println("Contato removido com sucesso!");
                System.out.println(contatosAgenda);
                MenuInicial menu = new MenuInicial();
                menu.menuInicial();
                return;
            }
            if (userSearched.equals(nome.toLowerCase().trim())) {
                System.out.println("NOME: " + nome + " " + "TELEFONE: " + contatosAgenda.remove(userSearched));
                System.out.println("Contato removido com sucesso!");
                MenuInicial menu = new MenuInicial();
                menu.menuInicial();
                return;
            }
        }
        System.out.println("nome inválido ou inexistente! ");
        int user = 0;
        while (user < 1 || user > 2) {
            System.out.println("""
                        (1) TENTAR NOVAMENTE
                        (2) MENU\s""");
            System.out.print("Escolha uma opção: ");
            user = scanner.nextInt();
            scanner.nextLine();
        }
        if (user == 1) {
            removeContact();
        }
        else {
            MenuInicial menu = new MenuInicial();
            menu.menuInicial();
        }


    }

    @Override
    public void sair() {
        System.out.println("Até mais!");
    }
}

