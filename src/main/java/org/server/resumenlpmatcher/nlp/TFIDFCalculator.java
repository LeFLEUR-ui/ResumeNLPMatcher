package org.server.resumenlpmatcher.nlp;

import java.util.*;

public class TFIDFCalculator {

    /**
     * Computes TF-IDF vectors for a list of documents.
     *
     * @param documents List of raw text documents.
     * @return Map<document, Map<term, tfidfScore>>
     */
    public static Map<String, Map<String, Double>> computeTFIDF(List<String> documents) {

        Map<String, Integer> df = new HashMap<>();
        List<Map<String, Integer>> termFrequencies = new ArrayList<>();

        for (String doc : documents) {
            Map<String, Integer> tf = new HashMap<>();
            String[] words = doc.toLowerCase().split("\\W+");

            for (String w : words) {
                if (!w.isBlank()) {
                    tf.put(w, tf.getOrDefault(w, 0) + 1);
                }
            }

            termFrequencies.add(tf);

            for (String term : tf.keySet()) {
                df.put(term, df.getOrDefault(term, 0) + 1);
            }
        }

        Map<String, Map<String, Double>> tfidf = new HashMap<>();

        for (int i = 0; i < documents.size(); i++) {
            Map<String, Double> vector = new HashMap<>();
            Map<String, Integer> tf = termFrequencies.get(i);

            for (String term : tf.keySet()) {
                double idf = Math.log((double) documents.size() / df.get(term));
                vector.put(term, tf.get(term) * idf);
            }

            tfidf.put(documents.get(i), vector);
        }

        return tfidf;
    }
}
