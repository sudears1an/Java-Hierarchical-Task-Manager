/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gorevplanlayicisi;

/**
 *
 * @author sudea
 */
public class Gorev {
    int id;
    String ad;
    int oncelik; // 1 en yüksek öncelik

    public Gorev(int id, String ad, int oncelik) {
        this.id = id;
        this.ad = ad;
        this.oncelik = oncelik;
    }

    @Override
    public String toString() {
        return "Görev ID: " + id + " | Ad: " + ad + " | Öncelik: " + oncelik;
    }
}