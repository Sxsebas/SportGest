/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package sportgest.modelo;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 *
 * @author Iosif Sebastian Serghei
 */
public class Reserva {
    private String codigo;
    private String nombreCliente;
    private Instalacion instalacion;
    private LocalDate fecha;
    private LocalTime horaInicio;
    private int duracion;
    
    public Reserva(String codigo,String nombreCliente, Instalacion instalacion, LocalDate fecha, LocalTime horaInicio, int duracion) {
        this.nombreCliente = nombreCliente;
        this.instalacion = instalacion;
        this.fecha = fecha;
        this.horaInicio = horaInicio;
        this.duracion = duracion;
        this.codigo = codigo;
    }
    
    public float calcularPrecio(){
        return instalacion.calcularPrecio(duracion);
    }

    public void mostrarInformacion(){
        System.out.println(
            "codigo: "+codigo+"\n"+
            "nombre del cliente: "+nombreCliente+"\n"+
            "instalación: "+instalacion+"\n"+
            "día de reserva: "+fecha+"\n"+
            "hora de inicio: "+horaInicio+"\n"+
            "duración: "+duracion
        );
    }
    public LocalTime getHoraFin(){
        return horaInicio.plusHours(duracion);
    }
}
