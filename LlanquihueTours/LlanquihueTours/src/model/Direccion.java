/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author katae
 */
public class Direccion {
    private String calle;
    private int numero;
    private String ciudad;
    
   public Direccion (){
       
   }
    public Direccion (String calle, int numero, String ciudad){
        this.calle= calle;
        this.numero=numero;
        this.ciudad=ciudad;
    }
        public String getCalle(){
            return calle;
       }
        public void setCalle (String calle){
            if (calle == null || calle.trim().isEmpty()){
                throw new IllegalArgumentException("La calle no puede estar vacia.");
            }
            this.calle=calle;
           
        }
        public int getNumero(){
            return numero;
        }
        public void setNumero( int numero){
            if( numero <=0){
                throw new IllegalArgumentException("El numero de direccion debe ser mayor a 0");
            }
            this.numero= numero;
        }
        public String getCiudad(){
            return ciudad;
            
        }
        public void setCiudad(String ciudad){
            if (ciudad == null || ciudad.trim().isEmpty()){
                throw new IllegalArgumentException("La ciudad no puede estar vacia. ");
            }
            this.ciudad=ciudad;
        }
        @Override
        public String toString(){
            return calle+ " # "+ numero + " , "+ ciudad;
        }
    }
    

