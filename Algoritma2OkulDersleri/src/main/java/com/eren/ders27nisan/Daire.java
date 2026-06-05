package com.eren.ders27nisan;

public class Daire extends Şekil {
    int r;
    
    @Override
    public void bilgi(){
        System.out.println("bu bir daire şeklidir");
    }
    public double alan(int r){
        return Math.PI*r*r;
    }

    @Override
    public double alan() { return 0; }
}
