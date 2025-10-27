package org.example;

public class Uye {
    private String adSoyad;
    private int uyeNo;

    public Uye(String adSoyad, int uyeNo) {
        this.adSoyad = adSoyad;
        this.uyeNo = uyeNo;
    }

    public String getAdSoyad() { return adSoyad; }
    public int getUyeNo() { return uyeNo; }

    @Override
    public String toString() {
        return "Üye No: " + uyeNo + ", Ad Soyad: " + adSoyad;
    }
}
