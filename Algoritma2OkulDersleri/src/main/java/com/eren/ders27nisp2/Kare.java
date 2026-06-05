package com.eren.ders27nisp2;

public class Kare extends Şekil{
    int a;
    

    public Kare(int a, int b){
        this.a = a;
       
    }

    @Override
    public double alan() { 
        return (a*a); 
    }
}
