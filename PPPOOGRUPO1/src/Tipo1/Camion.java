/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Tipo1;

/**
 *
 * @author Julian Tarazona
 */

// primer punto
public class Camion extends vehiculo{
    Double capacidadCargaToneladas;
    String atrDestino;
    int atrDistancia; 

    public Camion(String placa, String modelo, String marca, Double capacidadCargaToneladas){
        super(placa, modelo, marca);
        this.capacidadCargaToneladas = capacidadCargaToneladas;
        
    }
    
    @Override
    Double calcularAutonomia() {
        return capacidadCargaToneladas * 1;
    }
    
    // segundo punto
    
    public void AsignarRuta(){
        System.out.println("Ruta estandar asignada. Sin destino especifico aun");
    }
    
    public void AsignarRuta(String atrDestino){
        System.out.println("Ruta asignada con destino a: " + atrDestino);
    }
    
    public void AsignarRuta(String atrDestino, int atrDistancia){
        System.out.println("Ruta asignada con destino a: " + atrDestino + " y su Distancia total: " + atrDistancia);
    }

   
    




    
    
}
