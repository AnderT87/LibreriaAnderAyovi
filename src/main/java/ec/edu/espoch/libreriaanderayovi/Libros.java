/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.libreriaanderayovi;

/**
 *
 * @author SO_LAB1_PC06
 */
public class Libros {
    private String titulo;
    private Autores autor;
    private String precio;
    private String genero;

    public Libros(String titulo, Autores autor, String precio, String genero) {
        this.titulo = titulo;
        this.autor = autor;
        this.precio = precio;
        this.genero = genero;
    }

    @Override
    public String toString() {
        return "Libros{" + "titulo=" + titulo + ", autor=" + autor + ", precio=" + precio + ", genero=" + genero + '}';
    }

    

    
    
}
