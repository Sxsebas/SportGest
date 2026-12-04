/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package sportgest.modelo;

import sportgest.modelo.Instalacion.TipoInstalacion;

/**
 *
 * @author Iosif Sebastian Sergheis
 */
public class Instalacion {
    private static float IVA=0.21f;

    private static int numeroInstalaciones=0;

    private String nombre;
    private TipoInstalacion tipo;  
    private float precioPorHora;
    private boolean disponible;

    public Instalacion(String nombre,TipoInstalacion tipo,float precioPorHora,boolean disponible) throws NumberFormatException{
        if(precioPorHora<0){throw new NumberFormatException("Precio por hora no puede ser negativo");}
        this.nombre=nombre;            
        this.tipo=tipo;    
        this.precioPorHora=precioPorHora;                    
        this.disponible=disponible;
        numeroInstalaciones++;            
    }
    
    //public Instalacion(Instalacion original){
    //    this.nombre=original.nombre;            
    //    this.tipo=original.tipo;    
    //    this.precioPorHora=original.precioPorHora;                    
    //    this.disponible=original.disponible;
    //    numeroInstalaciones++;    
    //}

    public void mostrarInformacion(){
        System.out.println(
            "nombre "+nombre+"\n"+
            "tipo "+tipo+"\n"+
            "precio por hora "+precioPorHora+"\n"+
            "esta disponible "+(disponible?"Sí":"No")
        );
    }

    public float calcularPrecio(int horas){
        return Math.round((horas*precioPorHora*(1+IVA))*100)/100f;
    }

    public void cambiardisponible(boolean disponible){
        this.disponible=disponible;
    }

    public int getNumeroInstalaciones(){
        return numeroInstalaciones;
    }

    public String getNombre() {
        return nombre;
    }

    public TipoInstalacion getTipo() {
        return tipo;
    }

    public float getPrecioPorHora() {
        return precioPorHora;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPrecioPorHora(float precioPorHora) throws NumberFormatException{
        if(precioPorHora<0){return;}
        this.precioPorHora = precioPorHora;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }




    public enum TipoInstalacion{
        Pádel, Tenis, Fútbol
    }
}
