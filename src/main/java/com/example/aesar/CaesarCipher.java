package com.example.aesar;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class CaesarCipher {

    public static String cleanText(String input) {
        StringBuilder result = new StringBuilder();

        String replacedText1 = input.replace('ё', 'е');
        String replacedText = replacedText1.replace('Ё', 'е');

        for (char c : replacedText.toCharArray()) {
            if ((c >= 'a' && c <= 'z') || (c >= 'а' && c <= 'я') || (c >= 'A' && c <= 'Z') || (c >= 'А' && c <= 'Я')) {
                result.append(Character.toLowerCase(c));
            }
        }

        return result.toString();
    }

    public static int detectLanguage(String message) {
        int englishCount = 0;
        int russianCount = 0;

        for (char c : message.toLowerCase().toCharArray()) {
            if (c >= 'a' && c <= 'z') {
                englishCount++;
            } else if (c >= 'а' && c <= 'я' || c == 'ё') {
                russianCount++;
            }
        }

        return russianCount > englishCount ? 2 : 1;
    }

    public static String insertNewLineEvery5Chars(String input) {
        if (input == null || input.isEmpty()) {
            return input;
        }

        StringBuilder result = new StringBuilder();
        int length = input.length();

        for (int i = 0; i < length; i++) {
            result.append(input.charAt(i));

            if ((i + 1) % 5 == 0 && i != length - 1) {
                result.append("\n");
            }
        }

        return result.toString();
    }

    public static String cipher(String message, int shift, boolean encrypt) {
        StringBuilder result = new StringBuilder();

        for (char c : message.toCharArray()) {
            char firstLetter;
            int alphabetSize;

            if (c >= 'a' && c <= 'z') {
                firstLetter = 'a';
                alphabetSize = 26;
            } else if (c >= 'а' && c <= 'я') {
                firstLetter = 'а';
                alphabetSize = 32;
            } else {
                result.append(c);
                continue;
            }

            int currentShift = shift % alphabetSize;
            if (currentShift < 0) {
                currentShift += alphabetSize;
            }

            if (!encrypt) {
                currentShift = alphabetSize - currentShift;
            }

            char shifted = (char)(firstLetter + (c - firstLetter + currentShift) % alphabetSize);
            result.append(shifted);
        }

        return insertNewLineEvery5Chars(result.toString());
    }
}