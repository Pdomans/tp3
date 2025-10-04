/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp3;

/**
 *
 * @author pablo
 */
public class Estudiante {
    String nombre; 
    String apellido;
    String curso;
     int nota;


     public Estudiante() {} 

    
    public Estudiante(String nombre, String apellido, int nota) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.nota = nota;
    }

   
    
    
void mostrarInfo(){
    System.out.println("apellido:"+this.apellido +"nombre :"+this.nombre+"curso :"+ this.curso);
   
}

 public int subirCalificacion(int puntos){
    this.nota=nota+puntos;
        return nota;

}

 
 
  public int bajarCalificacion(int puntos){
    nota=nota-puntos;
        return nota;
}
}  