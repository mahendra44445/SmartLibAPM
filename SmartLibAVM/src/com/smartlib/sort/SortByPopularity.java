package com.smartlib.sort;

import com.smartlib.model.Book;

public class SortByPopularity {

    public static void sort(Book books[], int size) {

        for (int i = 0; i < size - 1; i++) {

            for (int j = 0; j < size - i - 1; j++) {

                if (books[j].getIssueCount() < books[j + 1].getIssueCount()) {

                    Book temp = books[j];
                    books[j] = books[j + 1];
                    books[j + 1] = temp;
                }
            }
        }
    }
}