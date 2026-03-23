/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Tipo1;

/**
 *
 * @author Julian Tarazona
 */

// segundo punto
public class Furgoneta extends vehiculo{
    Double VolumenLitros;

    public Furgoneta(String placa, String modelo, String marca, Double VolumenLitros) {
        super(placa, modelo, marca);
        this.VolumenLitros = VolumenLitros;
    }
    

    @Override
    Double calcularAutonomia() {
        return VolumenLitros / 10;
    }
    
    
}
