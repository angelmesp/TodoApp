package com.galileo.todoapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;

public class TareasDB extends SQLiteOpenHelper {

    private static final String NOMBRE_DB = "tareas.db";
    private static final int VERSION = 1;

    public TareasDB(Context context) {
        super(context, NOMBRE_DB, null, VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE tareas ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "nombre TEXT NOT NULL, "
                + "descripcion TEXT, "
                + "tipo TEXT NOT NULL, "
                + "completada INTEGER DEFAULT 0)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int versionAnterior, int versionNueva) {
        db.execSQL("DROP TABLE IF EXISTS tareas");
        onCreate(db);
    }

    public void agregarTarea(String nombre, String descripcion, String tipo) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues valores = new ContentValues();
        valores.put("nombre", nombre);
        valores.put("descripcion", descripcion);
        valores.put("tipo", tipo);
        valores.put("completada", 0);
        db.insert("tareas", null, valores);
        db.close();
    }

    public ArrayList<Tarea> obtenerTareas(boolean completadas) {
        ArrayList<Tarea> lista = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        String estado = completadas ? "1" : "0";
        Cursor cursor = db.rawQuery("SELECT * FROM tareas WHERE completada = ? ORDER BY id DESC", new String[]{estado});

        while (cursor.moveToNext()) {
            lista.add(leerTarea(cursor));
        }

        cursor.close();
        db.close();
        return lista;
    }

    public Tarea obtenerTarea(int id) {
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM tareas WHERE id = ?", new String[]{String.valueOf(id)});
        Tarea tarea = null;

        if (cursor.moveToFirst()) {
            tarea = leerTarea(cursor);
        }

        cursor.close();
        db.close();
        return tarea;
    }

    public void cambiarEstado(int id, boolean completada) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues valores = new ContentValues();
        valores.put("completada", completada ? 1 : 0);
        db.update("tareas", valores, "id = ?", new String[]{String.valueOf(id)});
        db.close();
    }

    public void eliminarTarea(int id) {
        SQLiteDatabase db = getWritableDatabase();
        db.delete("tareas", "id = ?", new String[]{String.valueOf(id)});
        db.close();
    }

    public int contarTareas(boolean completadas) {
        SQLiteDatabase db = getReadableDatabase();
        String estado = completadas ? "1" : "0";
        Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM tareas WHERE completada = ?", new String[]{estado});
        cursor.moveToFirst();
        int total = cursor.getInt(0);
        cursor.close();
        db.close();
        return total;
    }

    public int contarPendientesPorTipo(String tipo) {
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM tareas WHERE completada = 0 AND tipo = ?", new String[]{tipo});
        cursor.moveToFirst();
        int total = cursor.getInt(0);
        cursor.close();
        db.close();
        return total;
    }

    private Tarea leerTarea(Cursor cursor) {
        int id = cursor.getInt(cursor.getColumnIndexOrThrow("id"));
        String nombre = cursor.getString(cursor.getColumnIndexOrThrow("nombre"));
        String descripcion = cursor.getString(cursor.getColumnIndexOrThrow("descripcion"));
        String tipo = cursor.getString(cursor.getColumnIndexOrThrow("tipo"));
        boolean completada = cursor.getInt(cursor.getColumnIndexOrThrow("completada")) == 1;
        return new Tarea(id, nombre, descripcion, tipo, completada);
    }
}
