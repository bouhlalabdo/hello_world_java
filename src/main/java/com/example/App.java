package com.example;

/**
 * Application Hello World.
 */
public class App {

    public static void main(String[] args) {
        System.out.println(getMessage());
    }

    /**
     * Retourne le message de salutation.
     * Extrait dans une méthode pour pouvoir être testé.
     */
    public static String getMessage() {
        return "Hello World from Java + Maven!";
    }
}
