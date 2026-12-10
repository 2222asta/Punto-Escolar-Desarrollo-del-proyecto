/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectografos;

/**
 *
 * @author PC
 */

public class EjemploAVL {

    static class Nodo {
        int valor;
        int altura;
        Nodo izquierda, derecha;

        Nodo(int valor) {
            this.valor = valor;
            altura = 1;
        }
    }

    static int altura(Nodo nodo) {
        return nodo == null ? 0 : nodo.altura;
    }

    static int balance(Nodo nodo) {
        return nodo == null ? 0 :
                altura(nodo.izquierda) - altura(nodo.derecha);
    }

    static Nodo rotacionDerecha(Nodo y) {
        Nodo x = y.izquierda;
        Nodo auxiliar = x.derecha;

        x.derecha = y;
        y.izquierda = auxiliar;

        y.altura = 1 + Math.max(
                altura(y.izquierda), altura(y.derecha));

        x.altura = 1 + Math.max(
                altura(x.izquierda), altura(x.derecha));

        return x;
    }

    static Nodo insertar(Nodo nodo, int valor) {

        if (nodo == null) {
            return new Nodo(valor);
        }

        if (valor < nodo.valor) {
            nodo.izquierda = insertar(nodo.izquierda, valor);
        } else if (valor > nodo.valor) {
            nodo.derecha = insertar(nodo.derecha, valor);
        } else {
            return nodo;
        }

        nodo.altura = 1 + Math.max(
                altura(nodo.izquierda), altura(nodo.derecha));

        int equilibrio = balance(nodo);

        if (equilibrio > 1 &&
                valor < nodo.izquierda.valor) {
            return rotacionDerecha(nodo);
        }

        return nodo;
    }

    static void mostrar(Nodo nodo) {
        if (nodo != null) {
            System.out.println(nodo.valor);
            mostrar(nodo.izquierda);
            mostrar(nodo.derecha);
        }
    }

    public static void main(String[] args) {

        Nodo raiz = null;

        raiz = insertar(raiz, 30);
        raiz = insertar(raiz, 20);
        raiz = insertar(raiz, 10);

        System.out.println("Arbol AVL equilibrado:");
        mostrar(raiz);
    }
}

