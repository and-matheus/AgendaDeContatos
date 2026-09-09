package com.amath.contactlist;
import com.amath.contactlist.service.ContactManager;
import com.amath.contactlist.model.Contact;

import java.util.Scanner;

public class Main {
    public static void main() {
        Scanner scanner = new Scanner(System.in);
        byte choice = 0;
        while(choice != 5) {
            System.out.println("\n " + " ".repeat(5) + "Lista de Contatos");
            System.out.println("-".repeat(27));
            System.out.print(
                    """
                            (1) ADICIONAR CONTATO
                            (2) LISTA DE CONTATO
                            (3) PROCURAR CONTATO
                            (4) REMOVER CONTATO
                            (5) SAIR\s""");
            System.out.println("\n" + "-".repeat(27));
            System.out.print("Escolha uma opção: ");
            choice = scanner.nextByte();
            while (choice < 1 || choice > 5) {
                System.out.println("'" + choice + "'" + " Não é uma opção válida.");
                System.out.print("Por favor, digite uma opção válida: ");
                choice = scanner.nextByte();
            }
            switch (choice) {
                case 1 -> {
                    scanner.nextLine();
                    System.out.print("Nome: ");
                    String name = scanner.nextLine();
                    System.out.print("Email: ");
                    String email = scanner.nextLine();
                    if (ContactManager.isEmailValid(email)){
                        System.out.print("Número: ");
                        String number = scanner.nextLine();
                        Contact contact = new Contact(name, email, number);
                        int response = ContactManager.addContact(contact);
                        if (response == 1) {
                            System.out.println("\nContato adicionado com sucesso! ");
                        }
                        else {
                            System.out.println("\nLista de contatos cheia, remova um contato primeiro! ");
                        }
                    }
                    else {
                        System.out.println("\nEmail inválido, por favor, cheque o email e tente novamente.");
                    }
                }
                case 2 -> {
                    String[][] contactList = ContactManager.getContactList();
                    if (contactList.length == 0) {
                        System.out.println("\nLista de contatos está vazia!\nAdicione um novo contato primeiro.");
                    }
                    else {
                        int contactsNum = 1;
                        for (String[] user : contactList) {
                            if (user[0] != null) {
                                System.out.println("\nContatos " + contactsNum);
                                System.out.println("-".repeat(27));
                                System.out.println("Name: " + user[0] + "\nEmail: " + user[1] + "\nNumber: " + user[2]);
                                contactsNum++;
                                System.out.println("-".repeat(27));
                            }
                        }
                    }
                }
                case 3 -> {
                    scanner.nextLine();
                    System.out.print("Nome ou Número: ");
                    String info = scanner.nextLine();
                    String[][] users = ContactManager.findContact(info);
                    if (users.length == 0) {
                        System.out.println("\nLista de contatos está vazia!\nAdicione um novo contato primeiro.");
                    } else if (users.length == 1) {
                        System.out.println("\nNenhum contato encontrado! ");
                    } else {
                        int contactsNum = 1;
                        System.out.println("\n" + " ".repeat(5) + "Contatos encontrados:");
                        for (String[] user : users) {
                            if (user[0] != null) {
                                System.out.println("\nContato " + contactsNum);
                                System.out.println("-".repeat(27));
                                System.out.println("Name: " + user[0] + "\nEmail: " + user[1] + "\nNumber: " + user[2]);
                                System.out.println("-".repeat(27));
                                contactsNum++;
                            }
                        }

                    }
                }
                case 4 -> {
                    scanner.nextLine();
                    System.out.print("Número que deseja remover: ");
                    String user = scanner.nextLine();
                    int response = ContactManager.removeContact(user);
                    if (response == 0) {
                        System.out.println("\nLista de contatos está vazia!\nAdicione um novo contato primeiro.");
                    }
                    else if (response == 1) {
                        System.out.println("\nNúmero inválido, por favor, tente novamente! ");
                    }
                    else if (response == 2) {
                        System.out.println("\nContato removido com sucesso! ");
                    }
                    else{
                        System.out.println("\nContato não encontrato, por favor, tente novamente! ");
                    }
                }
                default -> System.out.println("\nPrograma encerrado! ");
            }
        }
        scanner.close();
    }
}