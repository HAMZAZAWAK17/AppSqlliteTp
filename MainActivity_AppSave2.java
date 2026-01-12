package com.example.app_save2;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

/**
 * MainActivity - Gestion CRUD des Clients
 */
public class MainActivity extends AppCompatActivity {
    
    DatabaseHelper myDb;
    
    // Champs pour Client
    EditText editIdUpdate, editNom;
    
    // Boutons
    Button btnAjouter, btnAfficher, btnModifier, btnSupprimer;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        
        myDb = new DatabaseHelper(this);
        
        // Initialisation des vues
        initializeViews();
        
        // Configuration des listeners
        setupListeners();
    }
    
    private void initializeViews() {
        // Champs Client
        editIdUpdate = findViewById(R.id.editIdUpdate);
        editNom = findViewById(R.id.editNom);
        
        // Boutons
        btnAjouter = findViewById(R.id.btnAjouter);
        btnAfficher = findViewById(R.id.btnAfficher);
        btnModifier = findViewById(R.id.btnModifier);
        btnSupprimer = findViewById(R.id.btnSupprimer);
    }
    
    private void setupListeners() {
        // Boutons CRUD
        btnAjouter.setOnClickListener(v -> ajouterClient());
        btnAfficher.setOnClickListener(v -> afficherClients());
        btnModifier.setOnClickListener(v -> modifierClient());
        btnSupprimer.setOnClickListener(v -> supprimerClient());
    }
    
    private void clearAllFields() {
        editIdUpdate.setText("");
        editNom.setText("");
    }
    
    // ==================== Opérations CRUD ====================
    
    /**
     * Ajouter un nouveau client
     */
    private void ajouterClient() {
        String nom = editNom.getText().toString().trim();
        
        if (nom.isEmpty()) {
            Toast.makeText(this, "Le nom est obligatoire!", Toast.LENGTH_SHORT).show();
            return;
        }
        
        boolean isInserted = myDb.ajouterClient(nom);
        if (isInserted) {
            Toast.makeText(this, "✓ Client ajouté avec succès!", Toast.LENGTH_SHORT).show();
            clearAllFields();
        } else {
            Toast.makeText(this, "✗ Erreur lors de l'ajout", Toast.LENGTH_SHORT).show();
        }
    }
    
    /**
     * Afficher tous les clients
     */
    private void afficherClients() {
        Cursor cursor = myDb.afficherClients();
        if (cursor.getCount() == 0) {
            showMessage("Clients", "Aucun client trouvé");
            return;
        }
        
        StringBuilder buffer = new StringBuilder();
        while (cursor.moveToNext()) {
            buffer.append("━━━━━━━━━━━━━━━━━━━━\n");
            buffer.append("👤 ID: ").append(cursor.getString(0)).append("\n");
            buffer.append("📝 Nom: ").append(cursor.getString(1)).append("\n");
        }
        buffer.append("━━━━━━━━━━━━━━━━━━━━\n");
        cursor.close();
        
        showMessage("Liste des Clients", buffer.toString());
    }
    
    /**
     * Modifier un client
     */
    private void modifierClient() {
        String id = editIdUpdate.getText().toString().trim();
        String nom = editNom.getText().toString().trim();
        
        if (id.isEmpty() || nom.isEmpty()) {
            Toast.makeText(this, "ID et Nom sont obligatoires!", Toast.LENGTH_SHORT).show();
            return;
        }
        
        boolean isUpdated = myDb.modifierClient(id, nom);
        if (isUpdated) {
            Toast.makeText(this, "✓ Client modifié!", Toast.LENGTH_SHORT).show();
            clearAllFields();
        } else {
            Toast.makeText(this, "✗ Erreur lors de la modification", Toast.LENGTH_SHORT).show();
        }
    }
    
    /**
     * Supprimer un client
     */
    private void supprimerClient() {
        String id = editIdUpdate.getText().toString().trim();
        
        if (id.isEmpty()) {
            Toast.makeText(this, "ID est obligatoire!", Toast.LENGTH_SHORT).show();
            return;
        }
        
        new AlertDialog.Builder(this)
                .setTitle("Confirmation")
                .setMessage("Voulez-vous vraiment supprimer ce client?")
                .setPositiveButton("Oui", (dialog, which) -> {
                    Integer deletedRows = myDb.supprimerClient(id);
                    if (deletedRows > 0) {
                        Toast.makeText(MainActivity.this, 
                                "✓ Client supprimé!", 
                                Toast.LENGTH_SHORT).show();
                        clearAllFields();
                    } else {
                        Toast.makeText(MainActivity.this, "✗ Client non trouvé", 
                                Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Non", null)
                .show();
    }
    
    /**
     * Afficher un message dans un dialogue
     */
    private void showMessage(String title, String message) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setCancelable(true);
        builder.setTitle(title);
        builder.setMessage(message);
        builder.setPositiveButton("OK", null);
        builder.show();
    }
}
