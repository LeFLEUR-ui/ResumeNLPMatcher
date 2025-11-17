package org.server.resumenlpmatcher.nlp;

import java.util.*;

public class CosineSimilarity {

    public static double calculate(Map<String, Double> v1, Map<String, Double> v2) {
        Set<String> allWords = new HashSet<>();
        allWords.addAll(v1.keySet());
        allWords.addAll(v2.keySet());

        double dot = 0, mag1 = 0, mag2 = 0;

        for (String w : allWords) {
            double a = v1.getOrDefault(w, 0.0);
            double b = v2.getOrDefault(w, 0.0);

            dot += a * b;
            mag1 += a * a;
            mag2 += b * b;
        }

        if (mag1 == 0 || mag2 == 0) return 0;
        return dot / (Math.sqrt(mag1) * Math.sqrt(mag2));
    }
}
