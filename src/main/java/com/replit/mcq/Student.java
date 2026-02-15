package com.replit.mcq;

public class Student {
    private String name;
    private String registrationNo;
    private String email;

    public Student(String name, String registrationNo, String email) {
        this.name = name;
        this.registrationNo = registrationNo;
        this.email = email;
    }

    public String getName() {
        return name;
    }
    
    public String getRegistrationNo() {
        return registrationNo;
    }
    
    public String getEmail() {
        return email;
    }
}
