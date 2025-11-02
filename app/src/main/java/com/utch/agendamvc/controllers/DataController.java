package com.utch.agendamvc.controllers;

import android.content.Context;

import com.utch.agendamvc.models.Contact;
import com.utch.agendamvc.models.ContactRepository;

import java.util.List;

public class DataController {
    private final ContactRepository repo;

    public DataController(Context ctx) {
        this.repo = new ContactRepository(ctx);
    }

    public long create(Contact c) {
        return repo.create(c);
    }

    public List<Contact> all() {
        return repo.findAll();
    }

    public Contact byId(long id) {
        return repo.findById(id);
    }

    public boolean update(Contact c) {
        return repo.update(c);
    }

    public boolean delete(long id) {
        return repo.delete(id);
    }
}
