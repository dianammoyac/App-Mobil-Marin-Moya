package com.example.applicationlistview.Views;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.applicationlistview.Models.Inmueble;
import com.example.applicationlistview.R;

public class DetalleActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle);

        TextView tvTitulo = findViewById(R.id.tvDTitulo);
        TextView tvCiudad = findViewById(R.id.tvDCiudad);
        TextView tvPrecio = findViewById(R.id.tvDPrecio);
        TextView tvEstatus = findViewById(R.id.tvDEstatus);
        TextView tvDescripcion = findViewById(R.id.tvDDescripcion);
        Button btnSolicitar = findViewById(R.id.btnSolicitar);

        Inmueble inmueble = (Inmueble) getIntent().getSerializableExtra(MainActivity.EXTRA_INMUEBLE);

        if (inmueble != null) {
            tvTitulo.setText(inmueble.getTitulo());
            tvCiudad.setText("Ciudad: " + inmueble.getCiudad());
            tvPrecio.setText("Precio: " + inmueble.getPrecio());
            tvEstatus.setText("Estatus: " + inmueble.getEstatus());
            tvDescripcion.setText(inmueble.getDescripcion());
        }

        btnSolicitar.setOnClickListener(v -> {
            Intent i = new Intent(DetalleActivity.this, ContactoActivity.class);
            i.putExtra(MainActivity.EXTRA_INMUEBLE, inmueble);
            startActivity(i);
        });
    }
}
