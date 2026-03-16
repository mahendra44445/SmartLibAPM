package com.smartlib.sort;

import com.smartlib.model.Book;

public class QuickSortBooks {

    static int partition(Book a[], int low, int high) {

        int pivot = a[high].getIsbn();
        int i = low - 1;

        for (int j = low; j < high; j++) {

            if (a[j].getIsbn() < pivot) {

                i++;

                Book temp = a[i];
                a[i] = a[j];
                a[j] = temp;
            }
        }

        Book temp = a[i + 1];
        a[i + 1] = a[high]; 
        a[high] = temp;

        return i + 1;
    }

    public static void sort(Book a[], int low, int high) {

        if (low < high) {

            int pi = partition(a, low, high);

            sort(a, low, pi - 1);
            sort(a, pi + 1, high);
        }
    }
}