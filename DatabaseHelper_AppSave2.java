package com.example.app_save2;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/**
 * DatabaseHelper - Gestion de la base de données SQLite
 * Base de données: gestion.db
 * Table: client (id, nom)
 */
public class DatabaseHelper extends SQLiteOpenHelper {
    
    // Informations de la base de données
    public static final String DATABASE_NAME = "gestion.db";
    private static final int DATABASE_VERSION = 1;
    
    // Table Client
    public static final String TABLE_CLIENT = "client";
    public static final String COL_ID = "id";
    public static final String COL_NOM = "nom";
    
    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Création de la table Client
        String createClientTable = "CREATE TABLE " + TABLE_CLIENT + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_NOM + " TEXT NOT NULL)";
        db.execSQL(createClientTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CLIENT);
        onCreate(db);
    }
    
    // ==================== CRUD pour Client ====================
    
    /**
     * Ajouter un nouveau client
     */
    public boolean ajouterClient(String nom) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(COL_NOM, nom);
        
        long result = db.insert(TABLE_CLIENT, null, contentValues);
        return result != -1;
    }
    
    /**
     * Afficher tous les clients
     */
    public Cursor afficherClients() {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_CLIENT, null);
    }
    
    /**
     * Modifier un client
     */
    public boolean modifierClient(String id, String nom) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(COL_NOM, nom);
        
        int result = db.update(TABLE_CLIENT, contentValues, 
                COL_ID + " = ?", new String[]{id});
        return result > 0;
    }
    
    /**
     * Supprimer un client
     */
    public Integer supprimerClient(String id) {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.delete(TABLE_CLIENT, COL_ID + " = ?", new String[]{id});
    }
}
