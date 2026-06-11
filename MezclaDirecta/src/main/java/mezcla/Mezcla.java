package mezcla;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

import interfaz.Parseo;

public class Mezcla {
    public static <T extends Comparable<T>> void mezcla(String ruta, Parseo<T> parseo, ArrayList<T> original,
            ArrayList<T> resultado) {
        try {
            BufferedReader br1 = new BufferedReader(new FileReader(ruta));

            String lineaUno;
            original.clear();
            resultado.clear();

            while ((lineaUno = br1.readLine()) != null) {
                T object = parseo.parsear(lineaUno);
                original.add(object);
                resultado.add(object);
            }

            Collections.sort(resultado);
            br1.close();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

    }

}
