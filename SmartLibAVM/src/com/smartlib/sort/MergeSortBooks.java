package com.smartlib.sort;

import com.smartlib.model.Book;

public class MergeSortBooks {

    public static void merge(Book a[], int l, int m, int r) {

        int n1 = m - l + 1;
        int n2 = r - m;

        Book L[] = new Book[n1];
        Book R[] = new Book[n2];

        for (int i = 0; i < n1; i++)
            L[i] = a[l + i];

        for (int j = 0; j < n2; j++)
            R[j] = a[m + 1 + j];

        int i = 0, j = 0, k = l;

        while (i < n1 && j < n2) {

            if (L[i].getIsbn() <= R[j].getIsbn())
                a[k++] = L[i++];

            else
                a[k++] = R[j++];
        }

        while (i < n1)
            a[k++] = L[i++];

        while (j < n2)
            a[k++] = R[j++];
    }

    public static void sort(Book a[], int l, int r) {

        if (l < r) {

            int m = (l + r) / 2;

            sort(a, l, m);
            sort(a, m + 1, r);

            merge(a, l, m, r);
        }
    }
}