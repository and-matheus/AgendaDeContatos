package com.amath.contactlist.model;

public class Contact {
    private final String name;
    private final String email;
    private final String number;

    public Contact(String name, String email, String number) {
        this.name = name;
        this.email = email;
        this.number = number;
    }
    public String getName() {return name;}

    public String getEmail() {return email;}

    public String getNumber() {return number;}

}
