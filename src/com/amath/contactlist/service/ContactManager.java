package com.amath.contactlist.service;
import com.amath.contactlist.model.Contact;
import java.util.Objects;

public class ContactManager {
    private static final String[][] contactList = new String[10][3];

    public static int addContact(Contact contact){
        String[] userInfo= {
                                contact.getName().toLowerCase(),
                                contact.getEmail().toLowerCase(),
                                contact.getNumber().replaceAll("[^0-9]", "")};
        int row = 0;
        for (String[] user : contactList) {
            if (user[0] == null && user[1] == null && user[2] == null){
                int column = 0;
                while(column < user.length){
                    contactList[row][column] = userInfo[column];
                    column++;
                }
                return 1;
            }
            else {
                row++;
            }
        }
        return 2;
    }

    public static String[][] getContactList() {
        if (isContactListEmpty()) {
            return new String[0][0];
        }
        else {
            return contactList;
        }
    }

    public static String[][] findContact(String info) {
        info = info.toLowerCase();
        String[][] contactsFound = new String[10][3];
        if(isContactListEmpty()){
            return new String[0][0];
        }
        else {
            int row = 0;
            for (String[] user : contactList){
                if (Objects.equals(user[0], info) || Objects.equals(user[2], info)) {
                    for (int column = 0; column < contactsFound[row].length; column++) {
                        contactsFound[row][column] = user[column];
                    }
                    row++;
                }
            }
            if (contactsFound[0][0] == null){
                return new String[1][1];
            }
            return contactsFound;
        }
    }

    public static int removeContact(String number) {
        number = number.replaceAll("[^0-9]", "");
        if(isContactListEmpty()){
            return 0;
        }
        else if (!number.matches("\\d+")){
            return 1;
        }
        else {
            int column = 0;
            for (String[] user : contactList){
                if (Objects.equals(user[2], number)) {
                    while(column < 3){
                        user[column] = null;
                        column++;
                    }
                    return 2;
                }
            }
            return 3;
        }
    }

    //                 CONFIG VALIDATION
    public static boolean isEmailValid(String email){
        return  email.contains("@") &&
                email.indexOf("@") > 0 &&
                email.indexOf("@") < email.length() - 1 &&
                email.contains(".com");
    }
    private static boolean isContactListEmpty(){
        for (String[] user : contactList){
            if (user[0] != null){
                return false;
            }
        }
        return true;
    }

}

