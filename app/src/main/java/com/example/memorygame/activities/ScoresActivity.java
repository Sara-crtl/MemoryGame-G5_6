/*
 * Projet  : MemoryGame
 * Fichier : ScoresActivity.java
 * Description : Liste des scores avec ArrayAdapter, sélection et AlertDialog
 * Responsable : Haigoun Yassir
 */
package com.example.memorygame.activities;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.memorygame.R;
import com.example.memorygame.models.Score;
import com.example.memorygame.utils.ScoreManager;
import java.util.List;

public class ScoresActivity extends AppCompatActivity {

    private ListView lvScores;
    private ArrayAdapter<Score> adapter;
    private List<Score> scores;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_scores);

        if (getSupportActionBar() != null)
            getSupportActionBar().setTitle(R.string.scores_title);

        lvScores = findViewById(R.id.lvScores);
        Button btnReset = findViewById(R.id.btnResetScores);
        Button btnBack = findViewById(R.id.btnBack);

        scores = ScoreManager.getScores();
        adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, scores);
        lvScores.setAdapter(adapter);

        lvScores.setOnItemClickListener((parent, view, position, id) -> {
            Score s = scores.get(position);
            new AlertDialog.Builder(this)
                    .setTitle("Détails du score")
                    .setMessage("Joueur : " + s.getPseudo()
                            + "\nNiveau : " + s.getNiveau()
                            + "\nTemps : " + s.getTemps() + "s"
                            + "\nScore : " + s.getScore() + " pts")
                    .setPositiveButton("OK", null)
                    .show();
        });

        lvScores.setOnItemLongClickListener((parent, view, position, id) -> {
            android.widget.PopupMenu pm = new android.widget.PopupMenu(this, view);
            pm.getMenu().add("Supprimer ce score");
            pm.setOnMenuItemClickListener(item -> {
                scores.remove(position);
                adapter.notifyDataSetChanged();
                Toast.makeText(this, "Score supprimé", Toast.LENGTH_SHORT).show();
                return true;
            });
            pm.show();
            return true;
        });

        btnReset.setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setTitle("Réinitialiser")
                    .setMessage("Voulez-vous vraiment effacer tous les scores ?")
                    .setPositiveButton("Oui", (d, w) -> {
                        ScoreManager.reset();
                        scores.clear();
                        adapter.notifyDataSetChanged();
                    })
                    .setNegativeButton("Non", null)
                    .show();
        });

        btnBack.setOnClickListener(v -> finish());
    }

    @Override
    protected void onResume() {
        super.onResume();
        scores.clear();
        scores.addAll(ScoreManager.getScores());
        adapter.notifyDataSetChanged();
    }
}