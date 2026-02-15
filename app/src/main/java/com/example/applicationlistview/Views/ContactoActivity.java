package com.example.applicationlistview.Views;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.applicationlistview.Models.Inmueble;
import com.example.applicationlistview.R;
import com.example.applicationlistview.Util.Validator;

public class ContactoActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contacto);

        TextView tvRef = findViewById(R.id.tvInmuebleRef);
        EditText etNombre = findViewById(R.id.etNombre);
        EditText etCorreo = findViewById(R.id.etCorreo);
        EditText etTelefono = findViewById(R.id.etTelefono);
        EditText etMensaje = findViewById(R.id.etMensaje);
        Button btnEnviar = findViewById(R.id.btnEnviar);

        Inmueble inmueble = (Inmueble) getIntent().getSerializableExtra(MainActivity.EXTRA_INMUEBLE);

        tvRef.setText("Solicitud para: " + (inmueble != null ? inmueble.getTitulo() : "Inmueble"));

        btnEnviar.setOnClickListener(v -> {
            String nombre = etNombre.getText().toString().trim();
            String correo = etCorreo.getText().toString().trim();
            String telefono = etTelefono.getText().toString().trim();
            String mensaje = etMensaje.getText().toString().trim();

            if (!Validator.notEmpty(nombre) || !Validator.notEmpty(correo) ||
                    !Validator.notEmpty(telefono) || !Validator.notEmpty(mensaje)) {
                Toast.makeText(this, "Por favor complete todos los campos.", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!Validator.isEmailValid(correo)) {
                Toast.makeText(this, "Correo no válido.", Toast.LENGTH_SHORT).show();
                return;
            }

            Toast.makeText(this, "Solicitud enviada. Pronto te contactaremos.", Toast.LENGTH_LONG).show();

            etNombre.setText("");
            etCorreo.setText("");
            etTelefono.setText("");
            etMensaje.setText("");
        });
    }
}
