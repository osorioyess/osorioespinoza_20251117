/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package osorioespinoza_20251117;

/**
 *
 */
public class Main {
    
    public static void main(String[] args) {
        ArbolTernarioRecursivo arbol = new ArbolTernarioRecursivo();

        System.out.print("Recorrido Preorden:   ");
        arbol.preorden();

        System.out.print("Recorrido Inorden:    ");
        arbol.inorden();

        System.out.print("Recorrido Postorden:  ");
        arbol.postorden();
    }
}
