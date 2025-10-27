package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Kutuphane kutuphane = new Kutuphane();
        Scanner input = new Scanner(System.in);
        int secim;

        // 🔹 Menü do-while içinde
        do {
            System.out.println("\n=== KÜTÜPHANE MENÜSÜ ===");
            System.out.println("1. Üye ekle");
            System.out.println("2. Kitap ekle");
            System.out.println("3. Kitap ödünç al");
            System.out.println("4. Kitap iade et");
            System.out.println("5. Kitapları listele");
            System.out.println("6. Üyeleri listele");
            System.out.println("7. Çıkış");
            System.out.print("Seçiminiz: ");

            secim = input.nextInt();
            input.nextLine(); // buffer temizliği

            switch (secim) {
                case 1:
                    System.out.print("Üye adı soyadı: ");
                    String ad = input.nextLine();
                    System.out.print("Üye numarası: ");
                    int uyeNo = input.nextInt();
                    input.nextLine();
                    kutuphane.uyeEkle(new Uye(ad, uyeNo));
                    break;

                case 2:
                    System.out.print("Kitap adı: ");
                    String kitapAd = input.nextLine();
                    System.out.print("Yazar: ");
                    String yazar = input.nextLine();
                    System.out.print("ISBN: ");
                    String isbn = input.nextLine();
                    kutuphane.kitapEkle(new Kitap(kitapAd, yazar, isbn));
                    break;

                case 3:
                    System.out.print("Ödünç alınacak kitabın ISBN numarası: ");
                    String oduncIsbn = input.nextLine();
                    kutuphane.kitapOduncAl(oduncIsbn);
                    break;

                case 4:
                    System.out.print("İade edilecek kitabın ISBN numarası: ");
                    String iadeIsbn = input.nextLine();
                    kutuphane.kitapIadeEt(iadeIsbn);
                    break;

                case 5:
                    kutuphane.kitaplariListele();
                    break;

                case 6:
                    kutuphane.uyeleriListele();
                    break;

                case 7:
                    System.out.println("Programdan çıkılıyor...");
                    break;

                default:
                    System.out.println("Geçersiz seçim!");
            }

        } while (secim != 7);
    }
}
