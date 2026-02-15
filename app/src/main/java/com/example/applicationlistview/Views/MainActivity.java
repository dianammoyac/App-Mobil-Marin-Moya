package com.example.applicationlistview.Views;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.applicationlistview.Adapters.InmuebleAdapter;
import com.example.applicationlistview.Models.Inmueble;
import com.example.applicationlistview.R;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    public static final String EXTRA_INMUEBLE = "inmueble";
    private static final String TAG = "M2-App";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ListView lvInmuebles = findViewById(R.id.lvInmuebles);

        ArrayList<Inmueble> lista = new ArrayList<>();
        lista.add(new Inmueble("Apartamento Torre Central", "Bogotá", "$ 320.000.000", "Disponible",
                "Apartamento de 2 habitaciones, 2 baños, excelente ubicación."));
        lista.add(new Inmueble("Casa Campestre La Arboleda", "Armenia", "$ 540.000.000", "Disponible",
                "Casa amplia con zona verde, ideal para familia."));
        lista.add(new Inmueble("Lote Mirador del Mar", "Cartagena", "$ 410.000.000", "En negociación",
                "Lote con potencial para proyecto turístico."));
        lista.add(new Inmueble("Apartamento Moderno", "Mosquera", "$ 250.000.000", "Vendido",
                "Apartamento moderno, cerca a vías principales."));
        lista.add(new Inmueble("Casa Urbana Familiar", "Bogotá", "$ 680.000.000", "Disponible",
                "Casa de 3 niveles, garaje y patio interior."));

        InmuebleAdapter adapter = new InmuebleAdapter(this, lista);
        lvInmuebles.setAdapter(adapter);

        lvInmuebles.setOnItemClickListener((parent, view, position, id) -> {
            Inmueble seleccionado = lista.get(position);
            Log.d(TAG, "Click inmueble: " + seleccionado.getTitulo());

            Intent intent = new Intent(MainActivity.this, DetalleActivity.class);
            intent.putExtra(EXTRA_INMUEBLE, seleccionado);
            startActivity(intent);
        });
    }
}
