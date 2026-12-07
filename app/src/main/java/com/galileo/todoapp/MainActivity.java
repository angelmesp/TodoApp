package com.galileo.todoapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.appbar.MaterialToolbar;

public class MainActivity extends AppCompatActivity {

    private TareasDB db;
    private TextView txtPendientes;
    private TextView txtCompletadas;
    private TextView txtTrabajo;
    private TextView txtCasa;
    private TextView txtNegocios;
    private TextView txtMensaje;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        db = new TareasDB(this);

        txtPendientes = findViewById(R.id.txtPendientes);
        txtCompletadas = findViewById(R.id.txtCompletadas);
        txtTrabajo = findViewById(R.id.txtTrabajo);
        txtCasa = findViewById(R.id.txtCasa);
        txtNegocios = findViewById(R.id.txtNegocios);
        txtMensaje = findViewById(R.id.txtMensaje);

        Button btnAgregar = findViewById(R.id.btnAgregar);
        Button btnVerTareas = findViewById(R.id.btnVerTareas);

        btnAgregar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, AgregarTareaActivity.class));
            }
        });

        btnVerTareas.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, ListaTareasActivity.class));
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        actualizarResumen();
    }

    private void actualizarResumen() {
        int pendientes = db.contarTareas(false);
        int completadas = db.contarTareas(true);

        txtPendientes.setText(String.valueOf(pendientes));
        txtCompletadas.setText(String.valueOf(completadas));
        txtTrabajo.setText(String.valueOf(db.contarPendientesPorTipo("Trabajo")));
        txtCasa.setText(String.valueOf(db.contarPendientesPorTipo("Casa")));
        txtNegocios.setText(String.valueOf(db.contarPendientesPorTipo("Negocios")));

        if (pendientes == 0 && completadas == 0) {
            txtMensaje.setText("Todavía no tienes tareas. ¡Agrega la primera!");
        } else if (pendientes == 0) {
            txtMensaje.setText("¡Muy bien! No tienes tareas pendientes.");
        } else {
            txtMensaje.setText("Tienes " + pendientes + " tarea(s) por hacer.");
        }
    }
}
