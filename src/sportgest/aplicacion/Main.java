/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package sportgest.aplicacion;

import java.time.LocalDate;
import java.time.LocalTime;
import sportgest.modelo.Instalacion;
import sportgest.modelo.Reserva;

/**
 *
 * @author Iosif Sebastian Serghei
 */
public class Main {

    public static void main(String args[]) {
        Instalacion prueba=new Instalacion("a", Instalacion.TipoInstalacion.Pádel, 8.52f, false);
        Reserva a=new Reserva("abs", "aaa", prueba, LocalDate.of(2026,12,5), LocalTime.now(), 2);
        a.generarDescripcion();
    }
}
