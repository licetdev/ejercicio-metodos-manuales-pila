package com.stackclass;

public class Stack {
    
    private Node cima;
    private int tamaño;


    public Stack() {
        this.cima = null;
        this.tamaño = 0;
    }

    public void push(int dato){
        Node newNode = new Node(dato);
        newNode = cima.siguiente;
        tamaño++;

    }

    public int pop() {
        int dato = cima.getDato();
        cima = cima.siguiente;
        tamaño--;
        return dato;
    }

    public int peek(){
        return cima.getDato();

    }

    public boolean isEmpty(){
        return cima == null;
    }

    public void showData(){
        Node actual = cima;

        if (actual == null){
            System.out.println("La pila está vacía");
            return;
        }

        System.out.println("Elemento...");
        while (actual != null) {
            System.out.println(actual.getDato());
            actual = actual.siguiente;
        }
    }



    

}