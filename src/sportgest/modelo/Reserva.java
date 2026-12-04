/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package sportgest.modelo;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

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
    
    public Reserva(String codigo,String nombreCliente, Instalacion instalacion, LocalDate fecha, LocalTime horaInicio, int duracion) throws DateTimeException {
        LocalDate ahora=LocalDate.now();
        if (fecha.getYear()<ahora.getYear()||fecha.getDayOfYear()<ahora.getDayOfYear()){throw new DateTimeException("Fecha de reserva menor que la actual");}
        
        this.nombreCliente = nombreCliente;
        this.instalacion = instalacion;
        this.fecha = fecha;
        this.horaInicio = horaInicio;
        this.duracion = duracion;
        this.codigo = codigo;
    }

    public Reserva(String codigo,String nombreCliente, Instalacion instalacion, LocalDate fecha, int duracion){
        this.nombreCliente = nombreCliente;
        this.instalacion = instalacion;
        this.fecha = fecha;
        horaInicio = LocalTime.of(9, 0, 0);
        this.duracion = duracion;
        this.codigo = codigo;
    }
    
    public boolean buscarCliente(String texto){
        return nombreCliente.contains(texto);
    }

    public String getNombreClienteMayusculas(){
        return nombreCliente.toUpperCase();
    }

    public void generarDescripcion(){
        StringBuilder mensaje=new StringBuilder("RESERVA ").append(codigo)
        .append("\nCliente: ").append(nombreCliente)
        .append("\nInstalación: ").append(instalacion.getNombre()).append(" (").append(instalacion.getTipo()).append(")")
        .append("\nFecha: ").append(fecha.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")))
        .append("\nHorario: ").append(horaInicio.format(DateTimeFormatter.ofPattern("hh:mm"))).append(" - ").append(getHoraFin().format(DateTimeFormatter.ofPattern("HH:mm")))
        .append("\nPrecio: ").append(calcularPrecio()).append(" €");
        System.out.println(mensaje);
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
