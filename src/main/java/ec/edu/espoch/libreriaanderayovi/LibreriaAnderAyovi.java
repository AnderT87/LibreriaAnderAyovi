/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package ec.edu.espoch.libreriaanderayovi;

import java.util.ArrayList;

/**
 *
 * @author SO_LAB1_PC06
 */
public class LibreriaAnderAyovi {

    public static void main(String[] args) {
        Autores[] autor = new Autores[5];
        ArrayList<Libros> libro = new ArrayList<>();

        //Autores
        Autores autor1 = new Autores("Pedro", "Ecuador");
        Autores autor2 = new Autores("Fernando", "Chile");
        Autores autor3 = new Autores("Horikosi", "Japon");
        Autores autor4 = new Autores("Akira Toriyama", "Colombia");
        Autores autor5 = new Autores("Gege Akutami", "Japon");

        //Libros
        Libros libro1 = new Libros("La divina comedia", autor1, "123$", "Terror");
        Libros libro2 = new Libros("Comedia", autor2, "453$", "Comedia");
        Libros libro3 = new Libros("Mil formas de ser rico", autor3, "5763$", "Intelectual");
        Libros libro4 = new Libros("Tomate", autor4, "567$", "Agricultura");
        Libros libro5 = new Libros("Jujutsu kaisen", autor5, "59$", "Accion");

        //Agregar libros
        libro.add(libro1);
        
        if(libro.size() == 0){
            System.out.println("No existen libros registrados");
        }
        
        libro.add(libro2);
        libro.add(libro3);
        libro.add(libro4);
        libro.add(libro5);

        //Mostrar libros
        for (Libros o : libro) {
            System.out.println("Libros agregados"+ o);
        }

    }
}
