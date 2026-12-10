/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectografos;

/**
 *
 * @author PC
 */

public class EjemploBST {

    static class Nodo {
        int valor;
        Nodo izquierda, derecha;

        Nodo(int valor) {
            this.valor = valor;
        }
    }

    static Nodo raiz;

    public static void insertar(int valor) {
        raiz = insertarNodo(raiz, valor);
    }

    public static Nodo insertarNodo(Nodo actual, int valor) {

        if (actual == null) {
            return new Nodo(valor);
        }

        if (valor < actual.valor) {
            actual.izquierda = insertarNodo(actual.izquierda, valor);
        } else if (valor > actual.valor) {
            actual.derecha = insertarNodo(actual.derecha, valor);
        }

        return actual;
    }

    public static boolean buscar(Nodo actual, int valor) {

        if (actual == null) {
            return false;
        }

        if (actual.valor == valor) {
            return true;
        }

        if (valor < actual.valor) {
            return buscar(actual.izquierda, valor);
        }

        return buscar(actual.derecha, valor);
    }

    public static void main(String[] args) {

        insertar(50);
        insertar(30);
        insertar(70);
        insertar(20);
        insertar(40);
        insertar(60);
        insertar(80);

        System.out.println("Arbol Binario de Busqueda");

        System.out.println("Buscando el numero 60...");

        if (buscar(raiz, 60)) {
            System.out.println("El numero 60 fue encontrado");
        } else {
            System.out.println("Numero no encontrado");
        }
    }
}
