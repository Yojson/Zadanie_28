package com.example.zadanie_28;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    private AutoCompleteTextView autoCompleteCountry;
    private Button btnConfirm;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        autoCompleteCountry = findViewById(R.id.autoCompleteCountry);
        btnConfirm = findViewById(R.id.btnConfirm);

        // 1. Pobranie listy podpowiedzi z zasobów strings.xml
        String[] countries = {
                "Polska",
                "Niemcy",
                "Francja",
                "Włochy",
                "Hiszpania",
                "Wielka brytania",
                "Stany zjednoczone",
                "Kanada",
                "Japonia",
                "Australia"
        };

        // 2. Stworzenie ArrayAdapter
        // simple_dropdown_item_1line to layout zaprojektowany specjalnie
        // pod listy rozwijane AutoCompleteTextView
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_dropdown_item_1line, countries);


        // 3. Podłączenie adaptera do AutoCompleteTextView
        autoCompleteCountry.setAdapter(adapter);

        // Obsługa przycisku do potwierdzenia wyboru
        btnConfirm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String selectedCountry = autoCompleteCountry.getText().toString();
                Toast.makeText(MainActivity.this,
                        "Wybrano: " + selectedCountry,
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}