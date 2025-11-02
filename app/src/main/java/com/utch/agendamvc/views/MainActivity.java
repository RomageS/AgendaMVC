package com.utch.agendamvc.views;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.utch.agendamvc.databinding.ActivityMainBinding;
import com.utch.agendamvc.models.ContactRepository;
import com.utch.agendamvc.views.adapters.ContactAdapter;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding b;
    private ContactAdapter adapter;
    private ContactRepository repo;

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        b = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());
        setSupportActionBar(b.toolbar);
        getSupportActionBar().setTitle("Agenda de contactos");


        repo = new ContactRepository(this);

        adapter = new ContactAdapter(new java.util.ArrayList<>(), c -> {
            var i = new android.content.Intent(this, DetailActivity.class);
            i.putExtra("contact_id", c.getId());
            startActivity(i);
        });

        b.rvContacts.setLayoutManager(new LinearLayoutManager(this));
        b.rvContacts.setAdapter(adapter);

        b.fabAdd.setOnClickListener(v ->
                startActivity(new Intent(this, CreateActivity.class))
        );
    }

    @Override protected void onResume() {
        super.onResume();
        var data = repo.findAll();
        adapter.update(data);
        b.tvEmpty.setVisibility(data.isEmpty() ? android.view.View.VISIBLE : android.view.View.GONE);
    }
}
