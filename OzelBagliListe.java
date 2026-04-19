/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gorevplanlayicisi;

/**
 *
 * @author sudea
 */
class Dugum {
    Gorev gorev;
    Dugum sonraki;
    
    public Dugum(Gorev g) { 
        this.gorev = g; 
        this.sonraki = null; 
    }
}

public class OzelBagliListe {
    Dugum bas;

    public void ekle(Gorev g) {
        Dugum yeni = new Dugum(g);
        if (bas == null) {
            bas = yeni;
        } else {
            Dugum gecici = bas;
            while (gecici.sonraki != null) {
                gecici = gecici.sonraki;
            }
            gecici.sonraki = yeni;
        }
    }

    public void listele() {
        if (bas == null) {
            System.out.println("Liste boş, hiç görev yok.");
            return;
        }
        Dugum gecici = bas;
        while (gecici != null) {
            System.out.println(gecici.gorev);
            gecici = gecici.sonraki;
        }
    }
}
