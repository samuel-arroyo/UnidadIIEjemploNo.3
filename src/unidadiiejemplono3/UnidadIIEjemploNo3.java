/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package unidadiiejemplono3;

/**
 *
 * @author Samuel A
 */
public class UnidadIIEjemploNo3 
{

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) 
    {
       int salarioNeto;
       int pagoXHoras = 20, horasTrabajadas = 35;
       
       salarioNeto = (horasTrabajadas >= 40) ? pagoXHoras * horasTrabajadas + 500 : pagoXHoras * horasTrabajadas;
       
         
       System.out.println("El salario del empleado es" + salarioNeto);
    }
    
}
