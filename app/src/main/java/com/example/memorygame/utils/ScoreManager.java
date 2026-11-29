/*
 * Projet  : MemoryGame
 * Fichier : ScoreManager.java
 * Description : Stockage des scores fictifs en mémoire
 * Responsable :  Haigoun Yassir
 */
package com.example.memorygame.utils;

import com.example.memorygame.models.Score;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class ScoreManager {
    private static final List<Score> scores = new ArrayList<>();

    static {
        scores.add(new Score("Alice", "Facile", 45, 300));
        scores.add(new Score("Bob", "Moyen", 30, 450));
        scores.add(new Score("Chloe", "Difficile", 20, 600));
    }

    public static void addScore(Score s) {
        scores.add(s);
        sort();
    }

    public static List<Score> getScores() {
        sort();
        return scores;
    }

    public static void reset() {
        scores.clear();
    }

    private static void sort() {
        Collections.sort(scores, (a, b) -> Integer.compare(b.getScore(), a.getScore()));
    }
}