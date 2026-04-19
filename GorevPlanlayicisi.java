/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gorevplanlayicisi;

/**
 *
 * @author sudea
 */
import java.util.Scanner;

public class GorevPlanlayicisi {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        OzelBagliListe tumGorevler = new OzelBagliListe();
        MinHeap oncelikliGorevler = new MinHeap(100);
        OzelYigin islemGecmisi = new OzelYigin();

        while (true) {
            System.out.println("\n=== GOREV PLANLAYICI KONTROL PANELI ===");
            System.out.println("1. Yeni Gorev Ekle");
            System.out.println("2. Tum Gorevleri Listele (Bagli Liste)");
            System.out.println("3. En Oncelikli Gorevi Tamamla (Min-Heap)");
            System.out.println("4. Son islemi Geri Al (Yigin/Stack)");
            System.out.println("5. Cikis");
            System.out.print("Seciminiz: ");
            
            int secim = scanner.nextInt();
            scanner.nextLine(); // Enter boşluğunu temizle

            switch (secim) {
                case 1 -> {
                    System.out.print("Görev ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Görev Adı: ");
                    String ad = scanner.nextLine();
                    System.out.print("Öncelik (1 en acil): ");
                    int oncelik = scanner.nextInt();
                    
                    Gorev yeniGorev = new Gorev(id, ad, oncelik);
                    tumGorevler.ekle(yeniGorev);
                    oncelikliGorevler.ekle(yeniGorev);
                    islemGecmisi.push(new Islem("EKLENDI", yeniGorev));
                    System.out.println("[+] Görev sisteme başarıyla eklendi!");
                }

                case 2 -> {
                    System.out.println("\n--- SİSTEMDEKİ TÜM GÖREVLER ---");
                    tumGorevler.listele();
                }

                case 3 -> {
                    Gorev tamamlanan = oncelikliGorevler.cikar();
                    if (tamamlanan != null) {
                        System.out.println("[*] Tamamlanan Görev: " + tamamlanan.ad + " (Öncelik: " + tamamlanan.oncelik + ")");
                        islemGecmisi.push(new Islem("TAMAMLANDI", tamamlanan));
                    } else {
                        System.out.println("[-] İşleme alınacak bekleyen görev yok!");
                    }
                }

                case 4 -> {
                    Islem sonIslem = islemGecmisi.pop();
                    if (sonIslem != null) {
                        System.out.println("[!] Geri alınan işlem türü: " + sonIslem.islemTipi + " | Etkilenen Görev: " + sonIslem.gorev.ad);
                    } else {
                        System.out.println("[-] Geri alınacak işlem geçmişi bulunamadı!");
                    }
                }

                case 5 -> {
                    System.out.println("Programdan çıkılıyor. İyi çalışmalar!");
                    scanner.close();
                    return;
                }

                default -> System.out.println("[-] Geçersiz seçim, lütfen menüdeki rakamlardan birini girin.");
            }
        }
    }
}
