/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gorevplanlayicisi;

/**
 *
 * @author sudea
 */
class YiginDugumu {
    Islem islem;
    YiginDugumu sonraki;
    
    public YiginDugumu(Islem i) { 
        this.islem = i; 
        this.sonraki = null; 
    }
}

public class OzelYigin {
    YiginDugumu ust;

    public void push(Islem i) {
        YiginDugumu yeni = new YiginDugumu(i);
        yeni.sonraki = ust;
        ust = yeni;
    }

    public Islem pop() {
        if (ust == null) return null;
        Islem silinen = ust.islem;
        ust = ust.sonraki;
        return silinen;
    }
}
