package com.eren.ders27nisp2;

public class Daire extends Şekil {
    double r;

    public Daire(double r){
        this.r = r;
    }
    
    @Override
    public double alan() { 
        return Math.PI * r * r; 
    }
}
