package com.example.mathquiz;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    // Déclaration des composants de l'interface
    private TextView tvNombre1;
    private TextView tvNombre2;
    private TextView tvResultat;
    private Button btnAddition;
    private Button btnSoustraction;
    private Button btnMultiplication;
    private Button btnGenerer;

    // Variables pour stocker les nombres générés
    private int nombre1;
    private int nombre2;

    // Générateur de nombres aléatoires
    private Random random;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialisation du générateur aléatoire
        random = new Random();

        // Récupération des vues par leur ID
        tvNombre1 = findViewById(R.id.tvNombre1);
        tvNombre2 = findViewById(R.id.tvNombre2);
        tvResultat = findViewById(R.id.tvResultat);
        btnAddition = findViewById(R.id.btnAddition);
        btnSoustraction = findViewById(R.id.btnSoustraction);
        btnMultiplication = findViewById(R.id.btnMultiplication);
        btnGenerer = findViewById(R.id.btnGenerer);

        // Configuration des écouteurs d'événements pour les boutons d'opération
        btnAddition.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                effectuerAddition();
            }
        });

        btnSoustraction.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                effectuerSoustraction();
            }
        });

        btnMultiplication.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                effectuerMultiplication();
            }
        });

        // Configuration de l'écouteur pour le bouton Générer
        btnGenerer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                genererNombres();
            }
        });

        // Génération initiale des nombres au démarrage
        genererNombres();
    }

    /**
     * Génère deux nombres aléatoires entre 111 et 999
     * et les affiche dans les TextView correspondants
     */
    private void genererNombres() {
        // Génération de deux nombres entre 111 et 999 inclus
        nombre1 = random.nextInt(889) + 111;  // nextInt(889) donne 0-888, +111 donne 111-999
        nombre2 = random.nextInt(889) + 111;

        // Affichage des nombres générés
        tvNombre1.setText(String.valueOf(nombre1));
        tvNombre2.setText(String.valueOf(nombre2));

        // Réinitialisation du résultat
        tvResultat.setText("?");
    }

    /**
     * Effectue l'addition des deux nombres
     * et affiche le résultat
     */
    private void effectuerAddition() {
        int resultat = nombre1 + nombre2;
        tvResultat.setText(String.valueOf(resultat));
    }

    /**
     * Effectue la soustraction des deux nombres
     * et affiche le résultat
     */
    private void effectuerSoustraction() {
        int resultat = nombre1 - nombre2;
        tvResultat.setText(String.valueOf(resultat));
    }

    /**
     * Effectue la multiplication des deux nombres
     * et affiche le résultat
     */
    private void effectuerMultiplication() {
        int resultat = nombre1 * nombre2;
        tvResultat.setText(String.valueOf(resultat));
    }
}