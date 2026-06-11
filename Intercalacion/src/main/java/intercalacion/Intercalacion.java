/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package intercalacion;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.io.FileWriter;
import interfaz.Parseo;

/**
 *
 * @author cdavid
 */
public class Intercalacion {

    public static <T extends Comparable<T>> void intercalacion(String ruta1, String ruta2, String rutaResutado,
            Parseo<T> parseo, ArrayList<T> dato1, ArrayList<T> dato2, ArrayList<T> resultado) {
        try {
            BufferedReader br1 = new BufferedReader(new FileReader(ruta1));

            BufferedReader br2 = new BufferedReader(new FileReader(ruta2));

            BufferedWriter bw = new BufferedWriter(new FileWriter(rutaResutado));

            String lineaUno = br1.readLine();
            String lineaDos = br2.readLine();

            T object1 = (lineaUno != null) ? parseo.parsear(lineaUno) : null;
            T object2 = (lineaDos != null) ? parseo.parsear(lineaDos) : null;

            while (object1 != null && object2 != null) {

                if (object1.compareTo(object2) <= 0) {
                    bw.write(object1.toString());
                    // ? Guardando los datos en el arraylist para poder verlos en las tablas
                    dato1.add(object1);
                    resultado.add(object1);

                    bw.newLine();
                    lineaUno = br1.readLine();
                    object1 = (lineaUno != null) ? parseo.parsear(lineaUno) : null;
                } else {
                    bw.write(object2.toString());
                    // ? Guardando los datos en el arraylist para poder verlos en las tablas
                    dato2.add(object2);
                    resultado.add(object2);

                    bw.newLine();
                    lineaDos = br2.readLine();
                    object2 = (lineaDos != null) ? parseo.parsear(lineaDos) : null;

                }
            }

            while (object1 != null) {
                bw.write(object1.toString());
                // ? Guardando los datos en el arraylist para poder verlos en las tablas
                dato1.add(object1);
                resultado.add(object1);

                bw.newLine();
                // bw.newLine();
                lineaUno = br1.readLine();
                object1 = (lineaUno != null) ? parseo.parsear(lineaUno) : null;

            }

            while (object2 != null) {
                bw.write(object2.toString());
                // ? Guardando los datos en el arraylist para poder verlos en las tablas
                dato2.add(object2);
                resultado.add(object2);

                bw.newLine();
                // bw.newLine();
                lineaDos = br2.readLine();
                object2 = (lineaDos != null) ? parseo.parsear(lineaDos) : null;

            }

            bw.flush();

            br1.close();
            br2.close();
            bw.close();
        } catch (IOException e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
    }

}
