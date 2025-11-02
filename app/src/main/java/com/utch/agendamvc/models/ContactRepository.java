package com.utch.agendamvc.models;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

public class ContactRepository {
    private final DatabaseHelper helper;
    public ContactRepository(Context ctx){ this.helper = new DatabaseHelper(ctx); }

    public List<Contact> findAll(){
        List<Contact> out = new ArrayList<>();
        SQLiteDatabase db = helper.getReadableDatabase();
        Cursor c = db.query(DatabaseHelper.TBL, null, null, null, null, null,
                DatabaseHelper.C_NAME + " COLLATE NOCASE ASC");
        if (c.moveToFirst()){
            do {
                out.add(new Contact(
                        c.getLong(c.getColumnIndexOrThrow(DatabaseHelper.C_ID)),
                        c.getString(c.getColumnIndexOrThrow(DatabaseHelper.C_NAME)),
                        c.getString(c.getColumnIndexOrThrow(DatabaseHelper.C_PHONE)),
                        c.getString(c.getColumnIndexOrThrow(DatabaseHelper.C_EMAIL)),
                        c.getString(c.getColumnIndexOrThrow(DatabaseHelper.C_NOTES))
                ));
            } while (c.moveToNext());
        }
        c.close(); db.close();
        return out;
    }

    public long create(Contact ct){
        SQLiteDatabase db = helper.getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put(DatabaseHelper.C_NAME, ct.getName());
        v.put(DatabaseHelper.C_PHONE, ct.getPhone());
        v.put(DatabaseHelper.C_EMAIL, ct.getEmail());
        v.put(DatabaseHelper.C_NOTES, ct.getNotes());
        long id = db.insert(DatabaseHelper.TBL, null, v);
        db.close();
        return id;
    }
    // --------------------------------------------------------------------
// Métodos CRUD adicionales
// --------------------------------------------------------------------
    public Contact findById(long id) {
        SQLiteDatabase db = helper.getReadableDatabase();
        Cursor c = db.query(DatabaseHelper.TBL, null,
                DatabaseHelper.C_ID + "=?",
                new String[]{String.valueOf(id)},
                null, null, null);
        Contact ct = null;
        if (c.moveToFirst()) {
            ct = new Contact(
                    c.getLong(c.getColumnIndexOrThrow(DatabaseHelper.C_ID)),
                    c.getString(c.getColumnIndexOrThrow(DatabaseHelper.C_NAME)),
                    c.getString(c.getColumnIndexOrThrow(DatabaseHelper.C_PHONE)),
                    c.getString(c.getColumnIndexOrThrow(DatabaseHelper.C_EMAIL)),
                    c.getString(c.getColumnIndexOrThrow(DatabaseHelper.C_NOTES))
            );
        }
        c.close();
        db.close();
        return ct;
    }

    public boolean update(Contact c) {
        SQLiteDatabase db = helper.getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put(DatabaseHelper.C_NAME, c.getName());
        v.put(DatabaseHelper.C_PHONE, c.getPhone());
        v.put(DatabaseHelper.C_EMAIL, c.getEmail());
        v.put(DatabaseHelper.C_NOTES, c.getNotes());
        int rows = db.update(DatabaseHelper.TBL, v,
                DatabaseHelper.C_ID + "=?",
                new String[]{String.valueOf(c.getId())});
        db.close();
        return rows > 0;
    }

    public boolean delete(long id) {
        SQLiteDatabase db = helper.getWritableDatabase();
        int rows = db.delete(DatabaseHelper.TBL,
                DatabaseHelper.C_ID + "=?",
                new String[]{String.valueOf(id)});
        db.close();
        return rows > 0;
    }

}
