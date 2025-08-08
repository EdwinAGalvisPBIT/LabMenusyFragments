package com.example.labmenusyfragments;

import android.app.ProgressDialog;
import android.os.Bundle;
import android.os.Handler;
import android.util.Patterns;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class ContactoActivity extends AppCompatActivity {

    private TextInputEditText etNombre, etCorreo, etMensaje;
    private MaterialButton btnEnviar;
    private ProgressDialog progressDialog; // Usaremos esto para simular envío

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contacto);

        etNombre = findViewById(R.id.etNombre);
        etCorreo = findViewById(R.id.etCorreo);
        etMensaje = findViewById(R.id.etMensaje);
        btnEnviar = findViewById(R.id.btnEnviar);

        btnEnviar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                validarYEnviar();
            }
        });
    }

    private void validarYEnviar() {
        String nombre = etNombre.getText().toString().trim();
        String correo = etCorreo.getText().toString().trim();
        String mensaje = etMensaje.getText().toString().trim();

        if (nombre.isEmpty()) {
            etNombre.setError(getString(R.string.error_nombre_vacio));
            etNombre.requestFocus();
            return;
        }

        if (correo.isEmpty()) {
            etCorreo.setError(getString(R.string.error_correo_vacio));
            etCorreo.requestFocus();
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
            etCorreo.setError(getString(R.string.error_correo_invalido));
            etCorreo.requestFocus();
            return;
        }

        if (mensaje.isEmpty()) {
            etMensaje.setError(getString(R.string.error_mensaje_vacio));
            etMensaje.requestFocus();
            return;
        }

        // Simular envío con ProgressDialog
        progressDialog = new ProgressDialog(this);
        progressDialog.setMessage(getString(R.string.enviando));
        progressDialog.setCancelable(false);
        progressDialog.show();

        // Simulamos 2 segundos de espera como si enviara la info
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                progressDialog.dismiss();

                Toast.makeText(ContactoActivity.this, getString(R.string.mensaje_enviado), Toast.LENGTH_LONG).show();

                limpiarCampos();
            }
        }, 2000); // 2000 ms = 2 segundos
    }

    private void limpiarCampos() {
        etNombre.setText("");
        etCorreo.setText("");
        etMensaje.setText("");
    }
}

//REVISADO Y OK






