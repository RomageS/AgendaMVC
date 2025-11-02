package com.utch.agendamvc.models;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {
    public static final String DB_NAME = "agenda.db";
    public static final int DB_VERSION = 2;

    public static final String TBL = "contacts";
    public static final String C_ID = "id";
    public static final String C_NAME = "name";
    public static final String C_PHONE = "phone";
    public static final String C_EMAIL = "email";
    public static final String C_NOTES = "notes";

    public DatabaseHelper(Context c){ super(c, DB_NAME, null, DB_VERSION); }

    @Override public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TBL + " (" +
                C_ID + " INTEGER PRIMARY KEY AUTOINCREMENT," +
                C_NAME + " TEXT NOT NULL," +
                C_PHONE + " TEXT NOT NULL," +
                C_EMAIL + " TEXT," +
                C_NOTES + " TEXT)");
            }

    @Override public void onUpgrade(SQLiteDatabase db, int ov, int nv) {
        db.execSQL("DROP TABLE IF EXISTS " + TBL);
        onCreate(db);
    }
}
