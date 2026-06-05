package com.eren.olmayandersvizesonrasikendicalismam;

//Hayvan classı bir abstract classtır çünkü 
//nesne üretilmez sadece şablon olarak kullanılır

abstract class Hayvan {
    
    //OVERLOADİNG
    public void etkilesim(int bilinmeyeni){
        System.out.println(bilinmeyeni + "ile etkilesime girildi");
    }

    public void etkilesim(String bilinmeyen){
        System.out.println(bilinmeyen + "ile etkilesime girildi");
    }
    //AYNI İSİM FARKLI PARAMETRELER VEYA FAZLA PARAMETRE

    public void sesCikar(){
        System.out.println("hayvan ses cikardi");
    }


    public void eat(){
        System.out.println("yeniliyor...");
    }


    public void sleep(){
        System.out.println("uyunuyor...");
    }


    public void move(){
        System.out.println("hareket ediliyor");
    }
    

}
