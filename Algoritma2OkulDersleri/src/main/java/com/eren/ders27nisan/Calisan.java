package com.eren.ders27nisan;

abstract class Calisan {
    String isim;

    public Calisan(String isim){
        this.isim = isim;
    }

    abstract double maasHesapla();

    final void bilgiG(){
        System.out.println("isim" + isim);
    }

}
