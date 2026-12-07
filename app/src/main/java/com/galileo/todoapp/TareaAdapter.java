package com.galileo.todoapp;

import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class TareaAdapter extends RecyclerView.Adapter<TareaAdapter.TareaViewHolder> {

    private ListaTareasActivity activity;
    private ArrayList<Tarea> tareas;

    public TareaAdapter(ListaTareasActivity activity, ArrayList<Tarea> tareas) {
        this.activity = activity;
        this.tareas = tareas;
    }

    @NonNull
    @Override
    public TareaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_tarea, parent, false);
        return new TareaViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(@NonNull TareaViewHolder holder, int position) {
        final Tarea tarea = tareas.get(position);

        holder.txtNombre.setText(tarea.getNombre());

        if (tarea.getDescripcion().isEmpty()) {
            holder.txtDescripcion.setText("Sin descripción");
        } else {
            holder.txtDescripcion.setText(tarea.getDescripcion());
        }

        Colores.pintarTipo(activity, holder.txtTipo, tarea.getTipo());

        if (tarea.isCompletada()) {
            holder.txtNombre.setPaintFlags(holder.txtNombre.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        } else {
            holder.txtNombre.setPaintFlags(holder.txtNombre.getPaintFlags() & ~Paint.STRIKE_THRU_TEXT_FLAG);
        }

        holder.chkCompletada.setOnCheckedChangeListener(null);
        holder.chkCompletada.setChecked(tarea.isCompletada());
        holder.chkCompletada.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                activity.cambiarEstado(tarea, holder.chkCompletada.isChecked());
            }
        });

        holder.btnEliminar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                activity.confirmarEliminar(tarea);
            }
        });

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                activity.abrirDetalle(tarea);
            }
        });
    }

    @Override
    public int getItemCount() {
        return tareas.size();
    }

    public static class TareaViewHolder extends RecyclerView.ViewHolder {

        CheckBox chkCompletada;
        TextView txtNombre;
        TextView txtDescripcion;
        TextView txtTipo;
        ImageButton btnEliminar;

        public TareaViewHolder(@NonNull View itemView) {
            super(itemView);
            chkCompletada = itemView.findViewById(R.id.chkCompletada);
            txtNombre = itemView.findViewById(R.id.txtNombre);
            txtDescripcion = itemView.findViewById(R.id.txtDescripcion);
            txtTipo = itemView.findViewById(R.id.txtTipo);
            btnEliminar = itemView.findViewById(R.id.btnEliminar);
        }
    }
}
