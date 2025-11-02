package com.utch.agendamvc.views;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.utch.agendamvc.R;
import com.utch.agendamvc.models.Contact;
import com.utch.agendamvc.models.ContactRepository;

public class DetailActivity extends AppCompatActivity {
    private long contactId;
    private ContactRepository repo;

    private TextView tvName, tvPhone, tvEmail, tvNotes;

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        repo = new ContactRepository(this);
        contactId = getIntent().getLongExtra("contact_id", -1);
        if (contactId == -1) { finish(); return; }

        tvName = findViewById(R.id.tvName);
        tvPhone = findViewById(R.id.tvPhone);
        tvEmail = findViewById(R.id.tvEmail);
        tvNotes = findViewById(R.id.tvNotes);

        findViewById(R.id.btnEdit).setOnClickListener(v -> {
            Intent i = new Intent(this, EditActivity.class);
            i.putExtra("contact_id", contactId);
            startActivity(i);
        });

        findViewById(R.id.btnDelete).setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setTitle("Eliminar")
                    .setMessage("¿Deseas eliminar este contacto?")
                    .setPositiveButton("Sí", (d, w) -> {
                        if (repo.delete(contactId)) {
                            Toast.makeText(this, "Eliminado", Toast.LENGTH_SHORT).show();
                            finish();
                        } else {
                            Toast.makeText(this, "No se pudo eliminar", Toast.LENGTH_SHORT).show();
                        }
                    })
                    .setNegativeButton("No", null)
                    .show();
        });
    }

    @Override protected void onResume() {
        super.onResume();
        Contact c = repo.findById(contactId);
        if (c == null) { finish(); return; }
        tvName.setText(c.getName());
        tvPhone.setText(c.getPhone());
        tvEmail.setText(c.getEmail());
        tvNotes.setText(c.getNotes());
    }
}
