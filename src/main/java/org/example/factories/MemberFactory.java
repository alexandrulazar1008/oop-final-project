package org.example.factories;

import org.example.operators.Admin;
import org.example.operators.Operator;
import org.example.operators.User;

public class MemberFactory {
    public User create(String name, String role, String email, String department, int clearanceLevel) {
        return switch(role) {
            case "Admin" -> new Admin(name, role, email, department, clearanceLevel);
            case "Operator" -> new Operator(name, role, email, department);
            default -> new User(name, role, email);
        };
    }
}
