package com.eren.ders4;

public class Quiz {

    public static void main(String[] args){
        int[] dizi = {10,20,30,40};
        tersYaz(dizi,3);

    }
    
    public static void tersYaz(int[] dizi,int n){

        if(n < 0) return;
        System.out.print(dizi[n]+" " );
        tersYaz(dizi, n-1);

    }

    
}
