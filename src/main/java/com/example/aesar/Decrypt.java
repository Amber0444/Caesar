package com.example.aesar;


import java.util.*;

public class Decrypt {

    private static final char[] RUSSIAN_LETTERS = {
            'о', 'е', 'а', 'и', 'н', 'т', 'с', 'р', 'в', 'л',
            'к', 'м', 'д', 'п', 'у', 'я', 'ы', 'ь', 'г', 'з',
            'б', 'ч', 'й', 'х', 'ж', 'ш', 'ю', 'ц', 'щ', 'э', 'ф', 'ъ'
    };

    private static final double[] RUSSIAN_FREQUENCIES = {
            0.1097, 0.0845, 0.0801, 0.0735, 0.0670, 0.0626, 0.0547, 0.0473,
            0.0454, 0.0440, 0.0349, 0.0321, 0.0298, 0.0281, 0.0262, 0.0201,
            0.0182, 0.0174, 0.0165, 0.0160, 0.0149, 0.0126, 0.0105, 0.0094,
            0.0083, 0.0061, 0.0060, 0.0048, 0.0036, 0.0032, 0.0026, 0.0004
    };

    public static hackTuple Hack(String cryptogram) {

        Map<Character, Integer> letterCounts = new HashMap<>();
        int totalLetters = 0;

        for (char c : cryptogram.toCharArray()) {
            letterCounts.put(c, letterCounts.getOrDefault(c, 0) + 1);
            totalLetters++;
        }

        Map<Character, Double> observedFrequencies = new HashMap<>();
        for (Map.Entry<Character, Integer> entry : letterCounts.entrySet()) {
            observedFrequencies.put(entry.getKey(), (double) entry.getValue() / totalLetters);
        }

        int bestShift = 0;
        double minError = Double.MAX_VALUE;

        for (int shift = 0; shift < 32; shift++) {
            double error = 0.0;

            for (int i = 0; i < RUSSIAN_LETTERS.length; i++) {
                char expectedLetter = RUSSIAN_LETTERS[i];
                char encryptedLetter = (char) ('а' + (expectedLetter - 'а' + shift) % 32);

                double expectedFreq = RUSSIAN_FREQUENCIES[i];
                double observedFreq = observedFrequencies.getOrDefault(encryptedLetter, 0.0);

                error += Math.pow(observedFreq - expectedFreq, 2);
            }

            if (error < minError) {
                minError = error;
                bestShift = shift;
            }
        }

        String message = CaesarCipher.cipher(cryptogram, bestShift, false);

        return new hackTuple(bestShift, message);
    }

    private static Map<Character, Integer> calculateFrequencies(String text) {
        Map<Character, Integer> freqMap = new HashMap<>();
        for (char c : text.toCharArray()) {
            freqMap.put(c, freqMap.getOrDefault(c, 0) + 1);
        }
        return freqMap;
    }

    private static char shiftChar(char c, int shift) {

        final int alphabetSize = 32;

        shift = shift % alphabetSize;
        if (shift < 0) {
            shift += alphabetSize;
        }

        int charCode = c - 'а';
        charCode = (charCode + shift) % alphabetSize;
        return (char) ('а' + charCode);
    }
}