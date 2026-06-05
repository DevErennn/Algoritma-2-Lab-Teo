package com.eren.olmayandersvizesonrasikendicalismam;

class HesapMakinesi {
    //Polimorfiszim ve aynı zamanda Overloading örneği
    // İki tam sayıyı toplar
    public int topla(int a, int b) {
        return a + b;
    }

    // Üç tam sayıyı toplar (Parametre sayısı farklı)
    public int topla(int a, int b, int c) {
        return a + b + c;
    }

    // İki ondalıklı sayıyı toplar (Parametre tipi farklı)
    public double topla(double a, double b) {
        return a + b;
    }
}
