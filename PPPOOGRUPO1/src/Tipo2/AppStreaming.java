/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Tipo2;
import java.util.ArrayList;
/**
 *
 * @author Marysol Castaño Loaiza - David Esteban Bahamon Quintero
 */
public class AppStreaming {
    static ArrayList<Pelicula> arregloPeli = new ArrayList<>();
    static ArrayList<Pelicula> arregloauxPeli = new ArrayList<>();
    static ArrayList<Podcast> arregloPo = new ArrayList<>();
    static ArrayList<Podcast> arregloauxPo = new ArrayList<>();
    public static void main(String[] args) {
//4. Crear main y los objetos de clase   
        Pelicula p1 = new Pelicula("Maria", "Godzila", 60, 1999);
        Pelicula p2 = new Pelicula("Shakepear", "nomeo y julieta", 60, 2007);
        Pelicula p3 = new Pelicula("Pedro", "voces de aliento", 30, 2022);
        Pelicula p4 = new Pelicula("newton", "teoria de la fisica", 60, 2015);
        arregloauxPeli.add(p1);
        arregloauxPeli.add(p2);
        arregloauxPeli.add(p3);
        arregloauxPeli.add(p4);
        
        Podcast po1 = new Podcast("Amanda", "bibliografia", 60, 2024);
        Podcast po2 = new Podcast("Susana", "bibliografia", 30, 2025);
        Podcast po3 = new Podcast("Antonio", "hola", 10, 2000);
        Podcast po4 = new Podcast("Sara", "mundoa", 5, 2000);
        arregloauxPo.add(po1);
        arregloauxPo.add(po2);
        arregloauxPo.add(po3);
        arregloauxPo.add(po4);
        
        for (Pelicula i : arregloauxPeli) {
            
            if(arregloPeli.isEmpty()){
                arregloPeli.add(i);
            }
            else if(!arregloPeli.contains(i)){
                arregloPeli.add(i);
            }
        }
        
        for (Podcast i : arregloauxPo) {
            
            if(arregloPo.isEmpty()){
                arregloPo.add(i);
            }
            else if(!arregloPo.contains(i)){
                arregloPo.add(i);
            }
            
        }
//5. metodo obtener resumen con for each
        for (Pelicula j : arregloPeli) {
            j.inicarReproduccion();
            System.out.println(j.obtenerResumen());
        }
        
        for (Podcast j : arregloPo) {
            j.inicarReproduccion();
            System.out.println(j.obtenerResumen());
        }
//6. usar el arreglo pelicula para llamar los metodos sobrecargados
        for (int i = 0; i < arregloPeli.size(); i++) {
            arregloPeli.get(i).configurarVisualizacion();
            arregloPeli.get(i).configurarVisualizacion("4K");
            arregloPeli.get(i).configurarVisualizacion("1080p", "español");
        }
    }
}
