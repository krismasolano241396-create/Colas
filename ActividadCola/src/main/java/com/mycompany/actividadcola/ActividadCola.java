/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.actividadcola;

/**
 *
 * @author krism
 */
public class ActividadCola {

    public static void main(String[] args) {
       CallCenter callCenter = new CallCenter();

        
        Llamada l1 = new Llamada(1, "Juan", Llamada.TipoLlamada.normal, 5.2);
        Llamada l2 = new Llamada(2, "Ana", Llamada.TipoLlamada.prioritaria, 3.4);
        Llamada l3 = new Llamada(3, "Luis", Llamada.TipoLlamada.normal, 4.0);
        Llamada l4 = new Llamada(4, "Marta", Llamada.TipoLlamada.prioritaria, 2.5);

        
        callCenter.recibirLlamada(l1);
        callCenter.recibirLlamada(l2);
        callCenter.recibirLlamada(l3);
        callCenter.recibirLlamada(l4);

      
        callCenter.mostrarCola();
        System.out.println("Llamadas pendientes: " + callCenter.llamadasPendientes());
        System.out.println("Tiempo pendiente: " + callCenter.tiempoTotalPendiente());

       
        System.out.println("\n--- Atendiendo llamadas ---");
        callCenter.atenderLlamada();
        callCenter.atenderLlamada();

        
        callCenter.cancelarLlamada();

     
        System.out.println("\n--- Atendiendo todas las restantes ---");
        callCenter.atenderTodas();

        System.out.println("\nTiempo total atendido: " + callCenter.getTiempoTotal());
        System.out.println("Promedio de puntuaciones: " + callCenter.obtenerPromedio());
    }
}
