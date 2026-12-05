package com.tp;

import java.util.Locale;

/**
 * Classe utilitaire principale pour le TP Jenkins Multibranch Pipeline.
 */
public class App {

    /**
     * Point d'entrée de l'application.
     *
     * @param args arguments de la ligne de commande
     */
    public static void main(String[] args) {
        System.out.println("TP Jenkins Multibranch Pipeline - Application démarrée avec succès.");
    }

    /**
     * Additionne deux entiers.
     *
     * @param a premier entier
     * @param b second entier
     * @return la somme de {@code a} et {@code b}
     */
    public static int add(int a, int b) {
        return a + b;
    }

    /**
     * Vérifie si une chaîne est un palindrome (insensible à la casse et aux espaces).
     * Retourne {@code false} si l'entrée est {@code null}.
     *
     * @param s la chaîne à tester
     * @return {@code true} si {@code s} est un palindrome, {@code false} sinon
     */
    public static boolean isPalindrome(String s) {
        if (s == null) {
            return false;
        }
        String normalized = s.replaceAll("\\s+", "").toLowerCase(Locale.ROOT);
        int left = 0;
        int right = normalized.length() - 1;
        while (left < right) {
            if (normalized.charAt(left) != normalized.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    /**
     * Inverse les caractères d'une chaîne.
     * Retourne {@code null} si l'entrée est {@code null}.
     *
     * @param s la chaîne à inverser
     * @return la chaîne inversée, ou {@code null} si {@code s} vaut {@code null}
     */
    public static String reverse(String s) {
        if (s == null) {
            return null;
        }
        return new StringBuilder(s).reverse().toString();
    }
}
