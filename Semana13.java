/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package semana13;

/**
 *
 * @author pc
 */
import java.util.Scanner;
public class Semana13 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
  
        String nombre;        
        double n1, n2, n3;
  
        System.out.println("Ingresa el nombre: ");        
        nombre = sc.nextLine();
  
        System.out.println("Ingresa nota 1");        
        n1 = sc.nextDouble();
  
        System.out.println("Ingresa nota 2");        
        n2 = sc.nextDouble();
  
        System.out.println("Ingresa nota 3");        
        n3 = sc.nextDouble();
  
        mostrarNombre(nombre);        
        mostrarNota(n1, n2, n3);        
        double p = promedio(n1, n2, n3);        
        System.out.println("promedio" + p);        
        
        estado(p);        
    }
  
    static void mostrarNombre(String nombre) {
  
        System.out.println("Estudiante: " + nombre);
  
    }   
    
    static void mostrarNota(double n1, double n2, double n3) {        
        System.out.println(n1);        
        System.out.println(n2);        
        System.out.println(n3);        
        
    }   
    
    static double promedio(double n1, double n2, double n3) {        
        return (n1 + n2 + n3)/3;        
    }    
    
    static void estado(double p){        
        if (p >= 7) {            
            System.out.println("aprobado");            
            
        } else {            
            System.out.println("Reprobado");        
        }        
    } 
}
