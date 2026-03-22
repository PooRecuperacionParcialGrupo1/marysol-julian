/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Tipo2;

/**
 *
 * @author Marysol Castaño Loaiza - David Esteban Bahamon Quintero
 */
public class Podcast extends ContenidoMultimedia{
    public String Anfitrion;

    public Podcast(String Anfitrion, String titulo, int duracionMinutos, int anioLanzamiento) {
        super(titulo, duracionMinutos, anioLanzamiento);
        this.Anfitrion = Anfitrion;
    }

    @Override
    public void inicarReproduccion() {
        System.out.println("conectando al servidor de audio y preparando el episodio del podcast...");
    }
    
    
    
}
