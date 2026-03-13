package com.example.cineapp.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.cineapp.models.Compra;

import java.util.ArrayList;
import java.util.List;

// DAO = Data Access Object
// Toda operación con la BD pasa por aquí

public class CompraDAO {

    private DatabaseHelper dbHelper;

    // --- Constructor ---
    public CompraDAO(Context context) {
        dbHelper = new DatabaseHelper(context);
    }

    // ─────────────────────────────────────────
    //  INSERTAR una nueva compra
    // ─────────────────────────────────────────
    public long insertar(Compra compra) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.COL_PELICULA, compra.getPelicula());
        values.put(DatabaseHelper.COL_HORARIO,  compra.getHorario());
        values.put(DatabaseHelper.COL_ASIENTOS, compra.getAsientos());
        values.put(DatabaseHelper.COL_TOTAL,    compra.getTotal());
        values.put(DatabaseHelper.COL_FECHA,    compra.getFecha());

        long id = db.insert(DatabaseHelper.TABLE_COMPRAS, null, values);
        db.close();
        return id;   // retorna el ID generado, o -1 si falló
    }

    // ─────────────────────────────────────────
    //  OBTENER todas las compras
    // ─────────────────────────────────────────
    public List<Compra> obtenerTodas() {
        List<Compra> lista = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        // SELECT * FROM compras ORDER BY id DESC
        Cursor cursor = db.query(
                DatabaseHelper.TABLE_COMPRAS,
                null,           // todas las columnas
                null,           // sin WHERE
                null,
                null,
                null,
                DatabaseHelper.COL_ID + " DESC"  // más reciente primero
        );

        // Recorrer cada fila del resultado
        if (cursor.moveToFirst()) {
            do {
                Compra c = new Compra(
                        cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_ID)),
                        cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_PELICULA)),
                        cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_HORARIO)),
                        cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_ASIENTOS)),
                        cursor.getDouble(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_TOTAL)),
                        cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_FECHA))
                );
                lista.add(c);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return lista;
    }

    // ─────────────────────────────────────────
    //  ELIMINAR todas las compras (opcional)
    // ─────────────────────────────────────────
    public void eliminarTodas() {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        db.delete(DatabaseHelper.TABLE_COMPRAS, null, null);
        db.close();
    }
}