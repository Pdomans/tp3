/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp3;

/**
 *
 * @author pablo
 */
public class Mascota {
 
    String nombre; 
    String especie;
    int edad;
    
    
    public Mascota() {}
    
    public Mascota(String nombre, String especie, int edad) {
        this.nombre = nombre;
        this.especie = especie;
        this.edad = edad;
    
}

    void mostrarInfo(){
    System.out.println("nombre:"+this.nombre +"especie :"+this.especie+"edad :"+ this.edad);
   
    }
    
    public int cumplirAnios(int anios){
     edad=edad+anios;
        return edad;
    
    }





}