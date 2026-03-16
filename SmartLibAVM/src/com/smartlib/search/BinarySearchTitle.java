package com.smartlib.search;

import com.smartlib.model.Book;

public class BinarySearchTitle {

    // Binary search for book by title
    public static int search(Book books[], String key, int size) {

        int low = 0;
        int high = size - 1;

        while (low <= high) {

            int mid = (low + high) / 2;

            int result = books[mid].getTitle().compareToIgnoreCase(key);

            if (result == 0) {
                return mid;   // Book found
            }

            else if (result < 0) {
                low = mid + 1;
            }

            else {
                high = mid - 1;
            }
        }

        return -1; // Book not found
    }
}