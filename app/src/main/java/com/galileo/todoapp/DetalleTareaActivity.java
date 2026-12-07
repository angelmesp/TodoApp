package com.galileo.todoapp;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.google.android.material.appbar.MaterialToolbar;

public class DetalleTareaActivity extends AppCompatActivity {

    private TareasDB db;
    private Tarea tarea;
    private TextView txtEstado;
    private Button btnEstado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle_tarea);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        db = new TareasDB(this);
        int id = getIntent().getIntExtra("id", -1);
        tarea = db.obtenerTarea(id);

        if (tarea == null) {
            Toast.makeText(this, "No se encontró la tarea", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        TextView txtNombre = findViewById(R.id.txtNombre);
        TextView txtDescripcion = findViewById(R.id.txtDescripcion);
        TextView txtTipo = findViewById(R.id.txtTipo);
        txtEstado = findViewById(R.id.txtEstado);
        btnEstado = findViewById(R.id.btnEstado);
        Button btnEliminar = findViewById(R.id.btnEliminar);

        txtNombre.setText(tarea.getNombre());
        if (tarea.getDescripcion().isEmpty()) {
            txtDescripcion.setText("Sin descripción");
        } else {
            txtDescripcion.setText(tarea.getDescripcion());
        }
        Colores.pintarTipo(this, txtTipo, tarea.getTipo());
        mostrarEstado();

        btnEstado.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                tarea.setCompletada(!tarea.isCompletada());
                db.cambiarEstado(tarea.getId(), tarea.isCompletada());
                mostrarEstado();
            }
        });

        btnEliminar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                confirmarEliminar();
            }
        });
    }

    private void mostrarEstado() {
        if (tarea.isCompletada()) {
            txtEstado.setText("Completada");
            txtEstado.setTextColor(ContextCompat.getColor(this, R.color.completada));
            btnEstado.setText("Marcar como pendiente");
        } else {
            txtEstado.setText("Pendiente");
            txtEstado.setTextColor(ContextCompat.getColor(this, R.color.pendiente));
            btnEstado.setText("Marcar como completada");
        }
    }

    private void confirmarEliminar() {
        new AlertDialog.Builder(this)
                .setTitle("Eliminar tarea")
                .setMessage("¿Seguro que quieres eliminar esta tarea?")
                .setPositiveButton("Eliminar", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        db.eliminarTarea(tarea.getId());
                        Toast.makeText(DetalleTareaActivity.this, "Tarea eliminada", Toast.LENGTH_SHORT).show();
                        finish();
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
