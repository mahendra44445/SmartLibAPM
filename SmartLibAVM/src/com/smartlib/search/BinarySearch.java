package com.smartlib.search;

import com.smartlib.model.Book;

public class BinarySearch {

    public static int search(Book books[], int key, int size) {

        int l = 0;
        int h = size - 1;

        while (l <= h) {

            int mid = (l + h) / 2;

            if (books[mid].getIsbn() == key)
                return mid;

            else if (key < books[mid].getIsbn())
                h = mid - 1;

            else
                l = mid + 1;
        }

        return -1;
    }
}