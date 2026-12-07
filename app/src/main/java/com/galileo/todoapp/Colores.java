package com.galileo.todoapp;

import android.content.Context;
import android.widget.TextView;

import androidx.core.content.ContextCompat;

public class Colores {

    public static void pintarTipo(Context context, TextView txtTipo, String tipo) {
        int color;
        if (tipo.equals("Trabajo")) {
            color = ContextCompat.getColor(context, R.color.trabajo);
        } else if (tipo.equals("Casa")) {
            color = ContextCompat.getColor(context, R.color.casa);
        } else {
            color = ContextCompat.getColor(context, R.color.negocios);
        }
        txtTipo.setText(tipo);
        txtTipo.getBackground().mutate().setTint(color);
    }
}
