/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author hecto
 */
public class Item {
    public final String id, texto;
    public Item(String id, String texto) { this.id = id; this.texto = texto; }
    @Override public String toString() { return texto; }
}
