package com.example.myapplication;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    ListView ListaView;
    ArrayList<String> ListaArray;
    ArrayList<Notatka> notatka = new ArrayList<>();
    ArrayAdapter<Notatka> AdapterListyArrayNotatka;

    Button DodajButton;
    EditText EditTextListy , EditTextListyTemat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        ListaView = findViewById(R.id.ListaView);
        EditTextListy = findViewById(R.id.EditTextListy);

        DodajButton = findViewById(R.id.Dodaj);
        EditTextListyTemat = findViewById(R.id.EditTextListyTemat);



        //ListaArray = new ArrayList<>();

        AdapterListyArrayNotatka =new ArrayAdapter<>(MainActivity.this, android.R.layout.simple_list_item_1,notatka);
        ListaView.setAdapter(AdapterListyArrayNotatka);
        AdapterListyArrayNotatka.notifyDataSetChanged();



        DodajButton.setOnClickListener(view -> {
            String temat = EditTextListyTemat.getText().toString();
            String element = EditTextListy.getText().toString();
            notatka.add(new Notatka(element, temat));

            AdapterListyArrayNotatka.notifyDataSetChanged();
        });

    }
}