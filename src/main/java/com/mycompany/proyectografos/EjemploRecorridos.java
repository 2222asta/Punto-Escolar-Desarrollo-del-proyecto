/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectografos;

/**
 *
 * @author PC
 */

public class EjemploRecorridos {

    static class Nodo {
        int valor;
        Nodo izquierda, derecha;

        Nodo(int valor) {
            this.valor = valor;
        }
    }

    static void preorden(Nodo nodo) {
        if (nodo != null) {
            System.out.print(nodo.valor + " ");
            preorden(nodo.izquierda);
            preorden(nodo.derecha);
        }
    }

    static void inorden(Nodo nodo) {
        if (nodo != null) {
            inorden(nodo.izquierda);
            System.out.print(nodo.valor + " ");
            inorden(nodo.derecha);
        }
    }

    static void postorden(Nodo nodo) {
        if (nodo != null) {
            postorden(nodo.izquierda);
            postorden(nodo.derecha);
            System.out.print(nodo.valor + " ");
        }
    }

    public static void main(String[] args) {

        Nodo raiz = new Nodo(50);

        raiz.izquierda = new Nodo(30);
        raiz.derecha = new Nodo(70);

        raiz.izquierda.izquierda = new Nodo(20);
        raiz.izquierda.derecha = new Nodo(40);

        raiz.derecha.izquierda = new Nodo(60);
        raiz.derecha.derecha = new Nodo(80);

        System.out.println("Recorrido Preorden:");
        preorden(raiz);

        System.out.println("\nRecorrido Inorden:");
        inorden(raiz);

        System.out.println("\nRecorrido Postorden:");
        postorden(raiz);
    }
}
