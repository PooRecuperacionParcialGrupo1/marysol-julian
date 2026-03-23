/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Tipo1;
import java.util.ArrayList;


/**
 *
 * @author Julian Tarazona
 */
//tercer punto
public class PruebaFlota {
    static ArrayList<Camion> Camiones = new ArrayList<>();
    static ArrayList<Furgoneta> Furgonetas = new ArrayList<>();
    static ArrayList<Camion> Camionesaux = new ArrayList<>();
    static ArrayList<Furgoneta> Furgonetasaux = new ArrayList<>();
    public static void main(String[] args) {
        Camion cam1 = new Camion("IOZ-840", "onix", "Chevrolet", 10.0);
        Camion cam2 = new Camion("GTS_987", "Swift", "Suzuki", 8.0);
        Camion cam3 = new Camion("BTI_107", "Picanto", "Kia", 39.0);
        Camion cam4 = new Camion("HHT-117", "Sedan", "Bmw", 18.0);
        Camiones.add(cam1);
        Camiones.add(cam2);
        Camiones.add(cam3);
        Camiones.add(cam4);
    
        Furgoneta fur1 = new Furgoneta("HGY-968", "N300", "Chevrolet", 30.0);
        Furgoneta fur2 = new Furgoneta("OUT-538", "Transit", "Ford", 65.0);
        Furgoneta fur3 = new Furgoneta("EWT-573", "Partner", "Peugeot", 20.0);
        Furgoneta fur4 = new Furgoneta("QJT-286", "Sprinter", "Mercedes", 70.0);
        Furgonetas.add(fur1);
        Furgonetas.add(fur2);
        Furgonetas.add(fur3);
        Furgonetas.add(fur4);
        
        for(Camion x : Camiones ){
            boolean registrado = false;
            for(Camion c : Camionesaux){
                if(c.getPlaca().equals(x.getPlaca())){
                    registrado = true;
                    break;
                }
            }
             if(!registrado){
                Camionesaux.add(x);
            }
        }
        
        for(Furgoneta i : Furgonetas ){
            boolean registrado = false;
            for(Furgoneta n : Furgonetasaux){
                if(n.getPlaca().equals(i.getPlaca())){
                    registrado = true;
                    break;
                }
            }
             if(!registrado){
                Furgonetasaux.add(i);
            }
        }
        // quinto punto
        
        for (int y = 0; y < Camionesaux.size(); y++){
            Camion cam = Camionesaux.get(y);
            System.out.println(cam.mostrarInfoGeneral());
            System.out.println("Autonomia: " + cam.calcularAutonomia());
            
        }
        
        for (int x = 0; x < Furgonetasaux.size(); x++){
            Furgoneta fur= Furgonetasaux.get(x);
            System.out.println(fur.mostrarInfoGeneral());
            System.out.println("Autonomia: " + fur.calcularAutonomia());
        }
        
        // sexto punto
        
        for (int n = 0; n < Camionesaux.size(); n++){
            Camion cam = Camionesaux.get(n);
            cam.AsignarRuta();
            cam.AsignarRuta("Bogota");
            cam.AsignarRuta("Bucaramanga", 168);
            
        }
    }
    
    
}
