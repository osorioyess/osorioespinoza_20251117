/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package osorioespinoza_20251117;

/**
 *
 */
public class Nodo {
    public char dato;     
    public Nodo izq;       
    public Nodo medio;     
    public Nodo der;       
    
    public Nodo(char dato) {
        this.dato = dato;
        this.izq = null;
        this.medio = null;
        this.der = null;
    }
}
