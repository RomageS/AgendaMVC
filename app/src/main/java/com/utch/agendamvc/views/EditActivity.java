package com.utch.agendamvc.views;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.utch.agendamvc.R;
import com.utch.agendamvc.models.Contact;
import com.utch.agendamvc.models.ContactRepository;

public class EditActivity extends AppCompatActivity {
    private long contactId;
    private ContactRepository repo;

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit);

        repo = new ContactRepository(this);
        contactId = getIntent().getLongExtra("contact_id", -1);
        if (contactId == -1) { finish(); return; }

        EditText etName  = findViewById(R.id.etName);
        EditText etPhone = findViewById(R.id.etPhone);
        EditText etEmail = findViewById(R.id.etEmail);
        EditText etNotes = findViewById(R.id.etNotes);

        Contact c = repo.findById(contactId);
        if (c == null) { finish(); return; }
        etName.setText(c.getName());
        etPhone.setText(c.getPhone());
        etEmail.setText(c.getEmail());
        etNotes.setText(c.getNotes());

        findViewById(R.id.btnSave).setOnClickListener(v -> {
            String name  = etName.getText().toString().trim();
            String phone = etPhone.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String notes = etNotes.getText().toString().trim();

            if (name.isEmpty() || phone.isEmpty()) {
                Toast.makeText(this, "Nombre y teléfono son obligatorios", Toast.LENGTH_SHORT).show();
                return;
            }

            c.setName(name); c.setPhone(phone); c.setEmail(email); c.setNotes(notes);
            if (repo.update(c)) {
                Toast.makeText(this, "Actualizado", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "No se pudo actualizar", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
