package com.eren.ders27nisan;

public class Dikdortgen extends Şekil {
    int a,b;

    public Dikdortgen(int a,int b){
        this.a = a;
        this.b = b;
    }

    @Override
    double alan() {
        return a * b;
    }
}
