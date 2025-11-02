package com.utch.agendamvc.controllers;

import android.content.Context;
import com.utch.agendamvc.models.Contact;

import java.util.List;

public class MainController {
    private final DataController data;
    private final ValidationController validator = new ValidationController();

    public MainController(Context ctx) { this.data = new DataController(ctx); }

    public String validate(String name, String phone, String email) {
        return validator.validate(name, phone, email);
    }

    public long add(String name, String phone, String email, String notes) {
        return data.create(new Contact(0, name, phone, email, notes));
    }

    public List<Contact> list() { return data.all(); }
    public Contact detail(long id) { return data.byId(id); }
    public boolean edit(Contact c) { return data.update(c); }
    public boolean remove(long id) { return data.delete(id); }
}
