/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Tipo2;

/**
 *
 * @author Marysol Castaño Loaiza
 */
public class Pelicula extends ContenidoMultimedia{
    public String director;

    public Pelicula(String director, String titulo, int duracionMinutos, int anioLanzamiento) {
        super(titulo, duracionMinutos, anioLanzamiento);
        this.director = director;
    }

    @Override
    public void inicarReproduccion() {
        System.out.println("cargando video y ajustando subtitulos para la pelicula...");
    }
    
//3. crear metodos sobrecargados    
    public void configurarVisualizacion(){
        System.out.println("reproduccion en calidad automatica, idioma original. ");
    }
    
    public void configurarVisualizacion(String artCalidad){
        System.out.println("reproduccion en calidad" + artCalidad);
    }
    
    public void configurarVisualizacion(String calidad, String idiomaSubtitulos){
        System.out.println("reproduccion en calidad" + calidad + "con subtitulos en " + idiomaSubtitulos);
    }
    
    
    
}
