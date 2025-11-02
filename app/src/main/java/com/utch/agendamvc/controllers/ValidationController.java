package com.utch.agendamvc.controllers;

import com.utch.agendamvc.models.Validators;

public class ValidationController {
    public String validate(String name, String phone, String email) {
        if (name == null || name.trim().isEmpty())  return "El nombre es obligatorio.";
        if (phone == null || !phone.matches("[0-9+()\\-\\s]{8,}")) return "Teléfono inválido.";
        if (email != null && !email.trim().isEmpty() &&
                !email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) return "Correo inválido.";
        return null;
    }
}
