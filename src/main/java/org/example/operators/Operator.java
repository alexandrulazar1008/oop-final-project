package org.example.operators;

public class Operator extends User{
    protected final String department;

    public Operator(String name, String role, String email, String department) {
        super(name, role, email);
        this.department = department;
    }
}
