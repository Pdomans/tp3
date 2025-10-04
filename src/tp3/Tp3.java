/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tp3;

/**
 *
 * @author pablo
 */
public class Tp3 {

 
    public static void main(String[] args) {
       Estudiante p= new Estudiante();
       p.apellido="doma";
       p.nombre="pablo";
       p.curso="programacion";
       p.nota=5;
       p.mostrarInfo();
       
        System.out.println(p.bajarCalificacion(2));
        System.out.println(p.subirCalificacion(3));
        
     
       Mascota m= new Mascota("pepe ","dalmata ",5);
        m.mostrarInfo();
        
        System.out.println(m.cumplirAnios(2)); 
    
         Libro l= new Libro();
        l.setTitulo("El Hobbit");
            l.setAutor("Tolkien");
            l.setAnio(1937);

            l.setAnio(2000);
    
    }
    
    }
    
    
   // Libro l= new Libro ("el señor","pablo",2001);
    
   
