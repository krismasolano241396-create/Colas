/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.actividadcola;



import static java.lang.ModuleLayer.empty;
import java.util.LinkedList;

/**
 *
 * @author krism
 */
public class Cola <T> {
private LinkedList<T> elementos;
    public Cola() {
        elementos = new LinkedList<>();
    }
    public void enqueue(T dato){
        elementos.addLast(dato);
    }
    public T dequeue(){
        if(estaVacia()){
            System.out.println("La cola esta vacia");
        return null;
        }
   return elementos.removeFirst();
    
    }
   public T peek(){
       if(estaVacia()){
           System.out.println("La cola está vacia");
           return null;
       }
       return elementos.getFirst();
   } 
      public boolean estaVacia() {
        return elementos.isEmpty(); 
    }
      public int size(){
          
      return elementos.size();
          
      }
      public void enqueuePrioritario(T dato){
          elementos.addFirst(dato);
      }
      public void MostrarCola(){
          System.out.println("Cola: " + elementos);
      }
      public LinkedList<T> getElementos() {
    return elementos;
}
}
