package com.smartlib.main;

import java.util.Scanner;

import com.smartlib.model.Book;
import com.smartlib.search.BinarySearchTitle;
import com.smartlib.hash.HashTable;
import com.smartlib.sort.SortByPopularity;

public class SmartLibSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Book books[] = new Book[100];
        int size = 0;

        HashTable table = new HashTable();

        int choice;

        do {

            System.out.println("\n====== SMARTLIB MENU ======");
            System.out.println("1 Add Book");
            System.out.println("2 Display Books");
            System.out.println("3 Search by Title");
            System.out.println("4 Search by ISBN");
            System.out.println("5 Issue Book");
            System.out.println("6 Sort Books by Popularity");
            System.out.println("7 Exit");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.println("Enter ISBN:");
                    int isbn = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Enter Title:");
                    String title = sc.nextLine();

                    System.out.println("Enter Author:");
                    String author = sc.nextLine();

                    Book b = new Book(isbn, title, author);

                    books[size] = b;
                    size++;

                    table.insert(b);

                    System.out.println("✅ Book Added Successfully");

                    break;


                case 2:

                    if (size == 0) {
                        System.out.println("No books available");
                    } 
                    else {

                        System.out.println("\n📚 Library Books:\n");

                        for (int i = 0; i < size; i++) {
                            books[i].display();
                        }
                    }

                    break;


                case 3:

                    System.out.println("Enter Title to Search:");

                    String key = sc.nextLine();

                    int index = BinarySearchTitle.search(books, key, size);

                    if (index != -1)
                        books[index].display();
                    else
                        System.out.println("❌ Book not found");

                    break;


                case 4:

                    System.out.println("Enter ISBN to Search:");

                    int searchIsbn = sc.nextInt();

                    Book result = table.search(searchIsbn);

                    if (result != null)
                        result.display();
                    else
                        System.out.println("❌ Book not found");

                    break;


                case 5:

                    System.out.println("Enter ISBN to issue:");

                    int issueIsbn = sc.nextInt();

                    Book issueBook = table.search(issueIsbn);

                    if (issueBook != null) {

                        issueBook.issueBook();

                        System.out.println("📖 Book issued successfully!");

                        System.out.println("Updated Book Details:");

                        issueBook.display();

                    } else {

                        System.out.println("❌ Book not found");

                    }

                    break;


                case 6:

                    if (size > 0) {

                        SortByPopularity.sort(books, size);

                        System.out.println("\n🔥 Books Sorted by Popularity:\n");

                        for (int i = 0; i < size; i++) {

                            books[i].display();

                        }

                    } else {

                        System.out.println("No books available to sort");

                    }

                    break;


                case 7:

                    System.out.println("🚪 Exiting SmartLib System...");
                    break;


                default:

                    System.out.println("Invalid choice");

            }

        } while (choice != 7);

        sc.close();
    }
}