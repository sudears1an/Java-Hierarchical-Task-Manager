/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gorevplanlayicisi;

/**
 *
 * @author sudea
 */
public class Islem {
    String islemTipi; // "EKLENDI" veya "TAMAMLANDI"
    Gorev gorev;

    public Islem(String islemTipi, Gorev gorev) {
        this.islemTipi = islemTipi;
        this.gorev = gorev;
    }
}