/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.actividadcola;

import java.util.LinkedList;

/**
 *
 * @author krism
 */
public class CallCenter {
    private Cola<Llamada> colaLlamadas;
    private double tiempoTotal;
    private LinkedList<Integer> puntuaciones;

    public CallCenter() {
        colaLlamadas = new Cola<>();
        tiempoTotal = 0;
        puntuaciones = new LinkedList<>();
    }

    public void recibirLlamada(Llamada llamada) {
        if (llamada.getTipo() == Llamada.TipoLlamada.prioritaria) {
            colaLlamadas.enqueuePrioritario(llamada);
        } else {
            colaLlamadas.enqueue(llamada);
        }
    }

    public Llamada atenderLlamada() {
        Llamada llamada = colaLlamadas.dequeue();
        if (llamada != null) {
            tiempoTotal += llamada.getDuración();
            int puntuacion = llamada.obtenerPuntuacion();
            puntuaciones.add(puntuacion);
            System.out.println("Atendiendo -> " + llamada.getCliente() + 
                               " | Duración: " + llamada.getDuración() + 
                               " | Puntuación: " + puntuacion);
        }
        return llamada;
    }

    public void cancelarLlamada() {
        Llamada llamada = colaLlamadas.dequeue();
        if (llamada != null) {
            System.out.println("Llamada cancelada: " + llamada.getCliente());
        }
    }

    public void mostrarCola() {
        System.out.println("Llamadas pendientes:");
        for (Llamada l : colaLlamadas.getElementos()) {
            System.out.println("Cliente: " + l.getCliente() + " | Duración: " + l.getDuración());
        }
    }

    public double tiempoTotalPendiente() {
        double total = 0;
        for (Llamada l : colaLlamadas.getElementos()) {
            total += l.getDuración();
        }
        return total;
    }

    public int llamadasPendientes() {
        return colaLlamadas.size();
    }

    public void atenderTodas() {
        while (!colaLlamadas.estaVacia()) {
            atenderLlamada();
        }
    }

    public int obtenerPromedio() {
        if (puntuaciones.isEmpty()) return 0;
        int suma = 0;
        for (int p : puntuaciones) suma += p;
        return suma / puntuaciones.size();
    }

    public double getTiempoTotal() {
        return tiempoTotal;
    }
}
