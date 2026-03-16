package com.smartlib.hash;

import com.smartlib.model.Book;

public class HashTable {

    Book table[] = new Book[20];

    int hash(int key) {
        return key % 20;
    }

    // Insert book into hash table
    public void insert(Book b) {

        int i = hash(b.getIsbn());   // FIXED

        while (table[i] != null)
            i = (i + 1) % 20;

        table[i] = b;
    }

    // Search book using ISBN
    public Book search(int key) {

        int i = hash(key);

        while (table[i] != null) {

            if (table[i].getIsbn() == key)   // FIXED
                return table[i];

            i = (i + 1) % 20;
        }

        return null;
    }
}