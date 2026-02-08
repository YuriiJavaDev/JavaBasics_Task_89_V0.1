# Movie Reverser (JavaBasics_Task_89_V0.1)

## 📖 Description
This project demonstrates how to collect user-provided strings into an array and retrieve them in reverse order. It highlights the use of the `Scanner` class for interactive input and the logic of accessing array elements from the highest index down to the lowest.

## 📋 Requirements Compliance
**Capture 3 movie names from input and display them in reverse order.**

**Requirements:**
- Initialize a `String[] favoriteMovies` with size 3.
- Use `Scanner` to read 3 strings from the keyboard.
- Store each string in the array sequentially.
- Print the elements in reverse order (index 2, then 1, then 0).
- Each output must be on a new line.

## 🚀 Architectural Stack
- **Interactive Input**: Utilizing `java.util.Scanner` to handle `System.in`.
- **Reverse Access Logic**: Manually navigating from the end of the array to its beginning.

## 🏗️ Implementation Details
- **Scanner Mechanics**: The `nextLine()` method is used to ensure that titles with multiple words (e.g., "Hot heads") are captured correctly.
- **Index Management**: In a 3-element array, the indices are 0, 1, 2. To reverse the list, we simply start our output at index `2`.

## 📋 Expected result
(If the input is: Matrix, Inception, Tenet)
```text
Enter your three favorite movies:
Matrix
Hot heads
Tenet

Your movies in reverse order:
Tenet
Hot heads
Matrix
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    └── MovieReverser.java # Main Entry Point & Logic

Code
```java
package com.yurii.pavlenko;

import java.util.Scanner;

public class MovieReverser {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        String[] favoriteMovies = new String[3];

        System.out.println("Enter your three favorite movies:");
        favoriteMovies[0] = input.nextLine();
        favoriteMovies[1] = input.nextLine();
        favoriteMovies[2] = input.nextLine();

        System.out.println("\nYour movies in reverse order:");
        System.out.println(favoriteMovies[2]); // Last one first
        System.out.println(favoriteMovies[1]); // Middle one second
        System.out.println(favoriteMovies[0]); // First one last

        input.close();
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
