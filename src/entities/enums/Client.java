package entities.enums;


import java.text.SimpleDateFormat;

import java.util.Date;


public class Client {


    private String name;

    private String email;

    private Date birthDate;


    public Client() {

    }


    public Client(String name, String email, Date birthDate) {

        this.name = name;

        this.email = email;

        this.birthDate = birthDate;

    }


    public Client setName(String name) {

        this.name = name;

        return this;

    }


    @Override

    public String toString() {

// Formata a data de nascimento para não ficar feia

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        return name + " (" + sdf.format(birthDate) + ") - " + email;

    }

} 