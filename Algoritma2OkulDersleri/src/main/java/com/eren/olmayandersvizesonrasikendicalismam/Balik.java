package com.eren.olmayandersvizesonrasikendicalismam;

public class Balik extends Hayvan {

    @Override
    public void sesCikar(){
        System.out.println("balıklar ses cıkarmaz");
    }
    /*
    balık nesnesi hareket etmeyip yüzdüğü için override ettik
    */
    @Override
    public void move(){
        System.out.println("yüzülüyor...");
    }
    
}
