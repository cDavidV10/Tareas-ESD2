package mezcla;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

import interfaz.Parseo;

public class Mezcla {
    public static <T extends Comparable<T>> void natural(String ruta, Parseo<T> parseo, ArrayList<T> original,
            ArrayList<T> ordenado) {

        try {
            BufferedReader br = new BufferedReader(new FileReader(ruta));

            String linea;
            original.clear();
            ordenado.clear();

            while ((linea = br.readLine()) != null) {
                T obj = parseo.parsear(linea);
                original.add(obj);
                ordenado.add(obj);

            }
            mezclaNatural(ordenado);
            br.close();

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

    }

    private static <T extends Comparable<T>> void mezclaNatural(ArrayList<T> lista) {
        boolean ordenado = false;
        while (!ordenado) {
            ordenado = true;

            for (int i = 0; i < lista.size() - 1; i++) {
                if (lista.get(i).compareTo(lista.get(i + 1)) > 0) {
                    T aux = lista.get(i);
                    lista.set(i, lista.get(i + 1));
                    lista.set(i + 1, aux);
                    ordenado = false;
                }
            }
        }
    }

}
