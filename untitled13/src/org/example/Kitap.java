package org.example;

public class Kitap {
    private String ad;
    private String yazar;
    private String isbn;
    private boolean mevcut;

    public Kitap(String ad, String yazar, String isbn) {
        this.ad = ad;
        this.yazar = yazar;
        this.isbn = isbn;
        this.mevcut = true;
    }

    public String getAd() { return ad; }
    public String getYazar() { return yazar; }
    public String getIsbn() { return isbn; }
    public boolean isMevcut() { return mevcut; }
    public void setMevcut(boolean mevcut) { this.mevcut = mevcut; }

    @Override
    public String toString() {
        return "ISBN: " + isbn + ", Ad: " + ad + ", Yazar: " + yazar +
                ", Durum: " + (mevcut ? "Mevcut" : "Ödünçte");
    }
}
