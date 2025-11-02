package com.utch.agendamvc.models;

public class Validators {
    public static boolean notEmpty(String s) {
        return s != null && s.trim().length() > 0;
    }
    public static boolean phoneBasic(String s) {
        // Acepta dígitos, espacios, +, -, paréntesis (mínimo 8 chars)
        return s != null && s.matches("[0-9+()\\-\\s]{8,}");
    }
    public static boolean emailOptional(String s) {
        return s == null || s.trim().isEmpty() || s.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");
    }
}
