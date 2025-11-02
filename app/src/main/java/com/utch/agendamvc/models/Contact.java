package com.utch.agendamvc.models;

public class Contact {
    private long id;
    private String name;
    private String phone;
    private String email;
    private String notes;

    public Contact() {}
    public Contact(long id, String name, String phone, String email, String notes) {
        this.id=id; this.name=name; this.phone=phone; this.email=email; this.notes=notes;
    }
    public long getId(){ return id; }            public void setId(long id){ this.id=id; }
    public String getName(){ return name; }      public void setName(String n){ this.name=n; }
    public String getPhone(){ return phone; }    public void setPhone(String p){ this.phone=p; }
    public String getEmail(){ return email; }    public void setEmail(String e){ this.email=e; }
    public String getNotes(){ return notes; }    public void setNotes(String n){ this.notes=n; }
}
