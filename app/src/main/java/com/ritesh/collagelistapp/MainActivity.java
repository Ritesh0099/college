package com.ritesh.collagelistapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    EditText nameET, locationET;
    Button btn;
    RecyclerView recyclerView;
    List<Collage> collageList;
    collageAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        nameET = findViewById(R.id.name);
        locationET = findViewById(R.id.location);
        btn = findViewById(R.id.btn);
        recyclerView = findViewById(R.id.recyclerView);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        collageList = new ArrayList<>();
        collageList.add(new Collage("VESIT", "CHEMBUR"));
        collageList.add(new Collage("kj", "mumbai"));
        collageList.add(new Collage("Armiet", "shahapur"));

        adapter = new collageAdapter(this, collageList);
        recyclerView.setAdapter(adapter);

        btn.setOnClickListener(v -> {
            String name = nameET.getText().toString().trim();
            String location = locationET.getText().toString().trim();

            if (!name.isEmpty() && !location.isEmpty()) {
                collageList.add(new Collage(name, location));
                adapter.notifyItemInserted(collageList.size() - 1);

                nameET.setText("");
                locationET.setText("");

                Toast.makeText(this, "College added", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Please enter both name and location", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
