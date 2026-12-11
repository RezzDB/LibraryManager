package com.library;

import com.library.model.Book;
import com.library.model.Magazine;
import com.library.service.Library;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Library library = new Library();

        System.out.print("Book or Magazine: ");
        String type = scanner.nextLine().trim();
        System.out.print("Title: ");
        String title = scanner.nextLine();

        if (type.equalsIgnoreCase("magazine")) {
            System.out.print("Year: ");
            int year = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Issue number: ");
            int issue = Integer.parseInt(scanner.nextLine().trim());
            library.add(new Magazine(title, year, issue));
        } else {
            System.out.print("Author: ");
            String author = scanner.nextLine();
            System.out.print("Year: ");
            int year = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Genre: ");
            String genre = scanner.nextLine();
            library.add(new Book(title, author, year, genre));
        }

        System.out.println(library.getAll().get(0).getDetails());
    }
}