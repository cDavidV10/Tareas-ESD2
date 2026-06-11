/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tarea;

import java.util.ArrayList;
import java.util.Comparator;

/**
 *
 * @author cdavi
 */
public class QuickSort {

    public <T> void quickSort(ArrayList<T> data, int firstIndx, int lastIndx,
            Comparator<T> criterio, boolean ascendente) {
        int i, j, centro;
        T pivote, datoTemporal;

        centro = (firstIndx + lastIndx) / 2;
        pivote = (T) data.get(centro);

        i = firstIndx;
        j = lastIndx;

        do {

            if (ascendente) {
                while (criterio.compare(data.get(i), pivote) < 0) {
                    i++;
                }

                while (criterio.compare(data.get(j), pivote) > 0) {
                    j--;
                }
            } else {
                while (criterio.compare(data.get(i), pivote) > 0) {
                    i++;
                }

                while (criterio.compare(data.get(j), pivote) < 0) {
                    j--;
                }
            }

            if (i <= j) {
                datoTemporal = (T) data.get(i);
                data.set(i, data.get(j));
                data.set(j, datoTemporal);
                i++;
                j--;

            }

        } while (i <= j);

        if (firstIndx < j) {
            quickSort(data, firstIndx, j, criterio, ascendente);
        }

        if (i < lastIndx) {
            quickSort(data, i, lastIndx, criterio, ascendente);
        }
    }

}
