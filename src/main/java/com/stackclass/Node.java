package com.stackclass;

public class Node {
    int dato;
    Node siguiente;

    public Node(int dato) {
        this.dato = dato;
        this.siguiente = null;
    }

    public int getDato() {
        return dato;
    }

    
}