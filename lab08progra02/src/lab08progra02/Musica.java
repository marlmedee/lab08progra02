/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab08progra02;

/**
 *
 * @author marlo
 */
public class Musica {
    private String nombrecan;
    private String artista;
    private long duracion;
    private String ubiImagen;
    private String genero;
    private String ubiaudio;

    public Musica(String nombrecan, String artista, long duracion, String ubiImagen, String genero, String ubiaudio) {
        this.nombrecan = nombrecan;
        this.artista = artista;
        this.duracion = duracion;
        this.ubiImagen = ubiImagen;
        this.genero = genero;
        this.ubiaudio = ubiaudio;
    }

    public String getNombrecan() {
        return nombrecan;
    }

    public String getArtista() {
        return artista;
    }

    public long getDuracion() {
        return duracion;
    }

    public String getUbiImagen() {
        return ubiImagen;
    }

    public String getGenero() {
        return genero;
    }

    public String getUbiaudio() {
        return ubiaudio;
    }
    @Override
    public String toString(){
        return nombrecan+" - "+artista;
    }
    public String getDuracionFormateada() {
        long minutos = duracion / 60;
        long segundos = duracion % 60;
        return String.format("%d:%02d", minutos, segundos);
    }
}
