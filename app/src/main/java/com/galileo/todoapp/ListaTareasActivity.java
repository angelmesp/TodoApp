package com.galileo.todoapp;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class ListaTareasActivity extends AppCompatActivity {

    private TareasDB db;
    private TareaAdapter adapter;
    private ArrayList<Tarea> tareas = new ArrayList<>();
    private TextView txtVacio;
    private boolean verCompletadas = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista_tareas);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        db = new TareasDB(this);
        txtVacio = findViewById(R.id.txtVacio);

        RecyclerView rvTareas = findViewById(R.id.rvTareas);
        adapter = new TareaAdapter(this, tareas);
        rvTareas.setLayoutManager(new LinearLayoutManager(this));
        rvTareas.setAdapter(adapter);

        MaterialButtonToggleGroup grupoFiltro = findViewById(R.id.grupoFiltro);
        grupoFiltro.check(R.id.btnPendientes);
        grupoFiltro.addOnButtonCheckedListener(new MaterialButtonToggleGroup.OnButtonCheckedListener() {
            @Override
            public void onButtonChecked(MaterialButtonToggleGroup group, int checkedId, boolean isChecked) {
                if (isChecked) {
                    verCompletadas = checkedId == R.id.btnCompletadas;
                    cargarTareas();
                }
            }
        });

        FloatingActionButton fabAgregar = findViewById(R.id.fabAgregar);
        fabAgregar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(ListaTareasActivity.this, AgregarTareaActivity.class));
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        cargarTareas();
    }

    private void cargarTareas() {
        tareas.clear();
        tareas.addAll(db.obtenerTareas(verCompletadas));
        adapter.notifyDataSetChanged();

        if (tareas.isEmpty()) {
            txtVacio.setVisibility(View.VISIBLE);
            if (verCompletadas) {
                txtVacio.setText("No hay tareas completadas");
            } else {
                txtVacio.setText("No hay tareas pendientes");
            }
        } else {
            txtVacio.setVisibility(View.GONE);
        }
    }

    public void abrirDetalle(Tarea tarea) {
        Intent intent = new Intent(this, DetalleTareaActivity.class);
        intent.putExtra("id", tarea.getId());
        startActivity(intent);
    }

    public void cambiarEstado(Tarea tarea, boolean completada) {
        db.cambiarEstado(tarea.getId(), completada);
        if (completada) {
            Toast.makeText(this, "Tarea completada", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Tarea marcada como pendiente", Toast.LENGTH_SHORT).show();
        }
        cargarTareas();
    }

    public void confirmarEliminar(final Tarea tarea) {
        new AlertDialog.Builder(this)
                .setTitle("Eliminar tarea")
                .setMessage("¿Seguro que quieres eliminar \"" + tarea.getNombre() + "\"?")
                .setPositiveButton("Eliminar", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        db.eliminarTarea(tarea.getId());
                        Toast.makeText(ListaTareasActivity.this, "Tarea eliminada", Toast.LENGTH_SHORT).show();
                        cargarTareas();
                    }
                })
                .setNegativeButton("Cancelar", null)
                .show();
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
