/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package osorioespinoza_20251117;

/**
 *
 */
public class ArbolTernarioRecursivo {

    private Nodo raiz;

    public ArbolTernarioRecursivo() {
        construirArbolEjemplo();
    }

    private void construirArbolEjemplo() {
    
        raiz = new Nodo('A');

        Nodo B = new Nodo('B');
        Nodo C = new Nodo('C');
        Nodo D = new Nodo('D');

        raiz.izq = B;
        raiz.medio = C;
        raiz.der = D;

        Nodo E = new Nodo('E');
        Nodo F = new Nodo('F');
        Nodo G = new Nodo('G');
        Nodo H = new Nodo('H');
        Nodo I = new Nodo('I');
        Nodo J = new Nodo('J');
        Nodo K = new Nodo('K');
        Nodo L = new Nodo('L');
        Nodo M = new Nodo('M');

        B.izq = E;
        B.medio = F;
        B.der = G;

        C.izq = H;
        C.medio = I;
        C.der = J;

        D.izq = K;
        D.medio = L;
        D.der = M;
    }

    public void preorden() {
        preorden(raiz);
        System.out.println();
    }

    private void preorden(Nodo nodo) {
        if (nodo == null) return;
        System.out.print(nodo.dato + " ");
        preorden(nodo.izq);
        preorden(nodo.medio);
        preorden(nodo.der);
    }

    public void inorden() {
        inorden(raiz);
        System.out.println();
    }

    private void inorden(Nodo nodo) {
        if (nodo == null) return;
        inorden(nodo.izq);
        System.out.print(nodo.dato + " ");
        inorden(nodo.medio);
        inorden(nodo.der);
    }

    public void postorden() {
        postorden(raiz);
        System.out.println();
    }

    private void postorden(Nodo nodo) {
        if (nodo == null) return;
        postorden(nodo.izq);
        postorden(nodo.medio);
        postorden(nodo.der);
        System.out.print(nodo.dato + " ");
    }
}