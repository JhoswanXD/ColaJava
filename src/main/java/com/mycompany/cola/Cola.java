/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.cola;

/**
 *
 * @author jhosw
 */
public class Cola {
    // Referencia al primer nodo
    private Nodo frente;

    // Referencia al último nodo
    private Nodo fin;

    // Cantidad de elementos
    private int tamanio;

    /**
     * Constructor de la cola.
     */
    public Cola() {
        frente = null;
        fin = null;
        tamanio = 0;
    }

    /**
     * Verifica si la cola está vacía.
     *
     * @return true si está vacía, false en caso contrario.
     */
    public boolean estaVacia() {
        return frente == null;
    }

    /**
     * Inserta un elemento al final de la cola.
     *
     * @param dato valor a insertar.
     */
    public void enqueue(int dato) {

        Nodo nuevo = new Nodo(dato);

        if (estaVacia()) {
            frente = nuevo;
            fin = nuevo;
        } else {
            fin.setSiguiente(nuevo);
            fin = nuevo;
        }

        tamanio++;
    }

    /**
     * Elimina y devuelve el primer elemento.
     *
     * @return dato eliminado.
     */
    public int dequeue() {

        if (estaVacia()) {
            throw new IllegalStateException("La cola esta vacia");
        }

        int dato = frente.getDato();

        frente = frente.getSiguiente();

        if (frente == null) {
            fin = null;
        }

        tamanio--;

        return dato;
    }

    /**
     * Consulta el primer elemento sin eliminarlo.
     *
     * @return dato almacenado al frente.
     */
    public int peek() {

        if (estaVacia()) {
            throw new IllegalStateException("La cola esta vacia");
        }

        return frente.getDato();
    }

    /**
     * Devuelve la cantidad de elementos.
     *
     * @return tamaño de la cola.
     */
    public int size() {
        return tamanio;
    }

    @Override
    public String toString() {

        String resultado = "";

        Nodo aux = frente;

        while (aux != null) {
            resultado += "[" + aux.getDato() + "] -> ";
            aux = aux.getSiguiente();
        }

        resultado += "NULL";

        return resultado;
    }
}
