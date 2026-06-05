package com.eren.ders4;

import java.io.File;



public class Ders4 {
    public static void main(String[] args){

        File klasor = new File("yeniklasor");
        if(klasor.mkdir()){
            System.out.println("klasor olustu");

        }else{
            System.out.println("klasor olusturulmadı");
        }//try catch neden yok

        for(int i=0;i<10;i++){
            File dosya = new File(klasor,"dosya"+i+".txt");
            try{
                dosya.createNewFile();
                System.out.println(dosya.getName()+"olusturuldu");

            } catch(java.lang.Exception e){}
            

        }

        File dosya = new File("dosya.txt");
        try{
            if(!dosya.exists()){
                dosya.createNewFile();
                System.out.println("dosya olustu");
            }else{
              System.out.println("dosya var mı" + dosya.exists());  
              System.out.println(dosya.isAbsolute());
            }
        } catch (java.lang.Exception e) {

        }
        

        /*kullanıcıdan bir klasor yıolu alan ve kac 
        tane dosya oldugunu kaca tane klasor oldugunu
         ve toplam boyutunu hesaplayan program */


    }
}
    
    

