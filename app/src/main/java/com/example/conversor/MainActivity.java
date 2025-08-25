package com.example.conversor;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    protected Float converteUnidade(String unidade_in, String unidade_out, float valor){
        switch (unidade_in){
            case("CM"):// Entrada Centimetros
                switch (unidade_out) {
                    case ("CM"):
                        return valor;
                    case ("M"):
                        return valor/100;
                    case ("In"):
                        return valor/(float)2.54;
                }

            case("M"):// Entrada Metros
                switch (unidade_out) {
                    case ("CM"):
                        return valor*100;
                    case ("M"):
                        return valor;
                    case ("In"):
                        return valor*(float)39.37;
                }
                break;
            case("In"): //Entrada Polegadas
                switch (unidade_out) {
                    case ("CM"):
                        return valor*(float)2.54;
                    case ("M"):
                        return valor*(float)0.0254;
                    case ("In"):
                        return valor;
                }
                break;

            case("Celsius")://Entrada Celsius
                switch(unidade_out){
                    case("Celsius"):
                        return valor;
                    case ("Fahrenheit"):
                        return valor*(float)9/5+32;
                }
                break;
            case("Fahrenheit"): //Entrada Fahrenheit
                switch (unidade_out) {
                    case ("Celsius"):
                        return (valor - 32) * (float) 5 / 9;
                    case ("Fahrenheit"):
                        return valor;
            }


            case("Kg")://Entrada Kg
                switch (unidade_out) {
                    case ("Kg"):
                        return valor;
                    case ("g"):
                        return valor*(float)1000;
                    case ("Lb"):
                        return valor*(float)2.20;
                }
                break;
            case("g"):
                switch (unidade_out) {
                    case ("Kg"):
                        return valor*(float)0.001;
                    case ("g"):
                        return valor;
                    case ("Lb"):
                        return valor*(float)0.0022;
                }
                break;
            case("Lb"):
                switch (unidade_out) {
                    case ("Kg"):
                        return valor*(float)0.45;
                    case ("g"):
                        return valor*(float)453.59;
                    case ("Lb"):
                        return valor;
                }
                break;



        }
        return (float)1.0;


    }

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


        Spinner modo = findViewById(R.id.spn_modos);
        Spinner unidade_in = findViewById(R.id.spn_unidade_input);
        Spinner unidade_out = findViewById(R.id.spn_unidade_output);

        Button converter = findViewById(R.id.btn_converter);

        TextView txt_output = findViewById(R.id.txt_output);

        String[] modos = new String[]{"Distância","Temperatura","Peso"};

        String[] unidades_distancia = new String[]{"CM","M","In"};
        String[] unidades_temperatura = new String[]{"Celsius","Fahrenheit"};
        String[] unidades_peso = new String[]{"Kg","g","Lb"};

        EditText txt_input_valor = findViewById(R.id.txt_input_valor);
        txt_input_valor.setText("0");



        ArrayAdapter<String> adapterModo = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item,modos);
        adapterModo.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        modo.setAdapter(adapterModo);

        ArrayAdapter<String> adapterUnidades = new ArrayAdapter<>(MainActivity.this, android.R.layout.simple_spinner_item);
        adapterUnidades.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        unidade_in.setAdapter(adapterUnidades);
        unidade_out.setAdapter(adapterUnidades);

        modo.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                adapterUnidades.clear();

                String escolhido = adapterView.getItemAtPosition(i).toString();
                Toast.makeText(getApplicationContext(), escolhido, Toast.LENGTH_SHORT).show();

                switch(escolhido){
                    case "Distância":
                        adapterUnidades.addAll(unidades_distancia);
                        break;
                    case "Temperatura":
                        adapterUnidades.addAll(unidades_temperatura);
                        break;
                    case "Peso":
                        adapterUnidades.addAll(unidades_peso);
                        break;

                }


            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });

        converter.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        Float resultado = converteUnidade(unidade_in.getSelectedItem().toString(),unidade_out.getSelectedItem().toString(),Float.parseFloat(txt_input_valor.getText().toString()));
                        txt_output.setText(resultado.toString());

                    }

                }
        );

        unidade_in.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                Float resultado = converteUnidade(unidade_in.getSelectedItem().toString(),unidade_out.getSelectedItem().toString(),Float.parseFloat(txt_input_valor.getText().toString()));
                txt_output.setText(resultado.toString());
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {}

        });

        unidade_out.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                Float resultado = converteUnidade(unidade_in.getSelectedItem().toString(),unidade_out.getSelectedItem().toString(),Float.parseFloat(txt_input_valor.getText().toString()));
                txt_output.setText(resultado.toString());
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {}

        });
    }
}