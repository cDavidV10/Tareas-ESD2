/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package funcion;

import java.util.ArrayList;

/**
 *
 * @author cdavi
 */

public class QuickSort {
    public <T extends Comparable> void quickSort(ArrayList<T> data, int firstIdx, int lastIdx) {
        int i, j, centro;
        T pivote, aux;

        centro = (firstIdx + lastIdx) / 2;
        pivote = (T) data.get(centro);

        i = firstIdx;
        j = lastIdx;

        do {
            while (((T) data.get(i)).compareTo(pivote) < 0) {
                i++;
            }

            while (((T) data.get(j)).compareTo(pivote) > 0) {
                j--;
            }

            if (i <= j) {
                aux = (T) data.get(i);
                data.set(i, data.get(j));
                data.set(j, aux);
                i++;
                j--;
            }

        } while (i <= j);

        if (firstIdx < j) {
            quickSort(data, firstIdx, j);
        }

        if (i < lastIdx) {
            quickSort(data, i, lastIdx);
        }

    }
}
