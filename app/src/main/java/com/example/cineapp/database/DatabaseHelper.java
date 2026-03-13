package com.example.cineapp.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    // --- Configuración de la BD ---
    private static final String DATABASE_NAME    = "cineapp.db";
    private static final int    DATABASE_VERSION = 1;

    // --- Nombre de la tabla ---
    public static final String TABLE_COMPRAS = "compras";

    // --- Columnas de la tabla ---
    public static final String COL_ID       = "id";
    public static final String COL_PELICULA = "pelicula";
    public static final String COL_HORARIO  = "horario";
    public static final String COL_ASIENTOS = "asientos";
    public static final String COL_TOTAL    = "total";
    public static final String COL_FECHA    = "fecha";

    // --- SQL para crear la tabla ---
    private static final String CREATE_TABLE_COMPRAS =
            "CREATE TABLE " + TABLE_COMPRAS + " (" +
                    COL_ID       + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    COL_PELICULA + " TEXT NOT NULL, " +
                    COL_HORARIO  + " TEXT NOT NULL, " +
                    COL_ASIENTOS + " TEXT NOT NULL, " +
                    COL_TOTAL    + " REAL NOT NULL, " +
                    COL_FECHA    + " TEXT NOT NULL" +
                    ");";

    // --- Constructor ---
    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    // --- Se ejecuta la PRIMERA vez que se abre la app ---
    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_TABLE_COMPRAS);
    }

    // --- Se ejecuta si subes la versión de la BD ---
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_COMPRAS);
        onCreate(db);
    }
}