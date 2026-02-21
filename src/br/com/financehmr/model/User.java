package br.com.financehmr.model;

public class User {
    private String username, email, password, company, phone;

    public User(String username, String password, String company) {
        this.username = username;
        this.password = password;
        this.company = company;
        //this.email = email; V2
        //this.phone = phone; V2
    }

}
