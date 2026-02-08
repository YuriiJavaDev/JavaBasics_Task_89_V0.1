package com.yurii.pavlenko;

import java.util.Scanner;

/**
 * MovieReverser: Captures three movie titles from the user
 * and displays them in reverse order.
 * Demonstrates the use of Scanner and manual reverse indexing.
 */
public class MovieReverser {
    public static void main(String[] args) {
        // Initialize Scanner for keyboard input
        Scanner input = new Scanner(System.in);

        // Declare a String array for 3 movies
        String[] favoriteMovies = new String[3];

        // Prompt and read three movie titles
        System.out.println("Enter your three favorite movies:");
        favoriteMovies[0] = input.nextLine();
        favoriteMovies[1] = input.nextLine();
        favoriteMovies[2] = input.nextLine();

        // Output the movies in reverse order
        System.out.println("\nYour movies in reverse order:");
        System.out.println(favoriteMovies[2]); // Last one first
        System.out.println(favoriteMovies[1]); // Middle one second
        System.out.println(favoriteMovies[0]); // First one last

        // Close the scanner to release resources
        input.close();
    }
}