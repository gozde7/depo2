package org.example;

import java.util.ArrayList;
import java.util.Scanner;

public class Kutuphane {
    private ArrayList<Kitap> kitaplar = new ArrayList<>();
    private ArrayList<Uye> uyeler = new ArrayList<>();

    // Kitap ekleme
    public void kitapEkle(Kitap kitap) {
        kitaplar.add(kitap);
        System.out.println("Kitap eklendi: " + kitap);
    }

    // Üye ekleme
    public void uyeEkle(Uye uye) {
        uyeler.add(uye);
        System.out.println("Üye eklendi: " + uye);
    }

    // Kitap ödünç alma
    public void kitapOduncAl(String isbn) {
        for (Kitap k : kitaplar) {
            if (k.getIsbn().equals(isbn) && k.isMevcut()) {
                k.setMevcut(false);
                System.out.println(k.getAd() + " ödünç alındı.");
                return;
            }
        }
        System.out.println("Kitap bulunamadı veya zaten ödünçte.");
    }

    // Kitap iade etme
    public void kitapIadeEt(String isbn) {
        for (Kitap k : kitaplar) {
            if (k.getIsbn().equals(isbn) && !k.isMevcut()) {
                k.setMevcut(true);
                System.out.println(k.getAd() + " iade edildi.");
                return;
            }
        }
        System.out.println("Kitap zaten mevcut veya bulunamadı.");
    }

    // Kitapları listeleme
    public void kitaplariListele() {
        if (kitaplar.isEmpty()) {
            System.out.println("Kütüphanede henüz kitap yok.");
            return;
        }
        System.out.println("\nKütüphanedeki Kitaplar:");
        for (Kitap k : kitaplar) {
            System.out.println(k);
        }
    }

    // Üyeleri listeleme
    public void uyeleriListele() {
        if (uyeler.isEmpty()) {
            System.out.println("Henüz üye yok.");
            return;
        }
        System.out.println("\nKayıtlı Üyeler:");
        for (Uye u : uyeler) {
            System.out.println(u);
        }
    }
}
