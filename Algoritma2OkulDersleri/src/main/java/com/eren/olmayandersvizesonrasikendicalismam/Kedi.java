package com.eren.olmayandersvizesonrasikendicalismam;

public class Kedi extends Hayvan{
    
    @Override
    public void sesCikar(){
        System.out.println("Kedi miyavladı");
    }


}
/*
Child claslar private değişkenleri göremezler
ama
protected(aynı packagede olmak kosuuyla)
public ve default değişkenleri görebilirler
*/