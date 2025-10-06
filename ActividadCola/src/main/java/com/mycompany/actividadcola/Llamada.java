/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.actividadcola;

import java.util.Random;

/**
 *
 * @author krism
 */
public class Llamada {
      enum TipoLlamada{
        normal,
       prioritaria
    }
    int id;
    String Cliente;
    private TipoLlamada tipo;
    double duración;

    public Llamada(int id, String Cliente, TipoLlamada tipo, double duración) {
        this.id = id;
        this.Cliente = Cliente;
        this.tipo = tipo;
        this.duración = duración;
    }

    public int getId() {
        return id;
    }

    public String getCliente() {
        return Cliente;
    }

    public TipoLlamada getTipo() {
        return tipo;
    }

    public double getDuración() {
        return duración;
    }
    
    public int obtenerPuntuacion(){
       Random rand= new Random();
       return rand.nextInt(10)+ 1;
    }

    @Override
    public String toString() {
        return "ID: "+ id + " | Cliente: "+ Cliente + "| Tipo: "+ tipo + "| Duración de la llamada: " + duración;
    }
    
    
    
    
    
    
}
