/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab08progra02;

import java.io.IOException;
import java.util.ArrayList;

/**
 *
 * @author marlo
 */
public class Lab08progra02 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        try {
        ArrayList<Musica> lista = new ArrayList<>();
        lista.add(new Musica("Thriller", "Michael Jackson", 357, "portada1.jpg", "Pop", "thriller.wav"));
        lista.add(new Musica("Bohemian Rhapsody", "Queen", 354, "portada2.jpg", "Rock", "queen.wav"));
        ArchivePlayList archivo = new ArchivePlayList();
        archivo.guardar(lista);
        ArrayList<Musica> cargadas = archivo.cargar();
        for (Musica c : cargadas) {
            System.out.println(c); 
        }
    } catch (IOException e) {
        System.out.println("Error: " + e.getMessage());
    }
    }
    
}
