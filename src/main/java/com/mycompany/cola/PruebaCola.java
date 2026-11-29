/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.mycompany.cola;

/**
 *
 * @author jhosw
 */
public class PruebaCola {
    public static void main(String[] args) {
        Cola cola = new Cola();

        System.out.println("=== COLA VACIA ===");
        System.out.println("¿Esta vacia?: " + cola.estaVacia());

        System.out.println("\n=== ENCOLANDO ELEMENTOS ===");

        cola.enqueue(10);
        cola.enqueue(20);
        cola.enqueue(30);
        cola.enqueue(40);

        System.out.println("Contenido: " + cola);
        System.out.println("Tamanio: " + cola.size());

        System.out.println("\n=== CONSULTAR FRENTE ===");
        System.out.println("Frente: " + cola.peek());

        System.out.println("\n=== DEMOSTRACION FIFO ===");
        System.out.println("Sale: " + cola.dequeue());
        System.out.println("Sale: " + cola.dequeue());

        System.out.println("Contenido actual: " + cola);

        cola.enqueue(50);
        cola.enqueue(60);

        System.out.println("\nDespues de agregar 50 y 60:");
        System.out.println("Contenido: " + cola);

        System.out.println("\n=== VACIANDO COLA ===");

        while (!cola.estaVacia()) {
            System.out.println("Atendiendo: " + cola.dequeue());
        }

        System.out.println("\n¿Esta vacia?: " + cola.estaVacia());

        try {
            cola.dequeue();
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
}
