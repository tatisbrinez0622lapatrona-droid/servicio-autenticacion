package com.example.tiendagoglowmobile;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // Declaramos las variables para los elementos de la vista
    private EditText etBuscar;
    private Button btnVerProductos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Vinculamos los componentes del XML usando sus IDs
        etBuscar = findViewById(R.id.etBuscar);
        btnVerProductos = findViewById(R.id.btnVerProductos);

        // Programamos la acción al hacer clic en el botón
        btnVerProductos.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Capturamos lo que el usuario escribió en el buscador
                String busqueda = etBuscar.getText().toString();

                // Mostramos un mensaje flotante (Toast) temporal de prueba
                Toast.makeText(MainActivity.this, "Consultando catálogo para: " + busqueda, Toast.LENGTH_SHORT).show();
            }
        });
    }
}