package com.eren.odev;

public class Odev {
    

    public static int toplam(int n){
        int toplam = 0;
        if(n==0) return 0;
        
        else return  toplam = n + toplam(n-1);
            
        
    }
    //parametrede diziyi ve dizi uzunlugunu tanıtııyoruz
    public static int diziTopla(int[] dizi, int n) {
        
        //dzii indisi 0dan kucuk olma sarti
        if (n < 0) {
            return 0;
        }

        //degilse n. eleman + metot(dizi) {n-1 olmasının sebebi 7. sayı 6. elemandır}
        return dizi[n] + diziTopla(dizi, n - 1);
    }

    public static void main(String[] args) {
        int[] dizi = {1, 2, 3, 4, 5, 6, 7, 8, 9,}; 

        int sonuc = diziTopla(dizi, dizi.length - 1);

        System.out.println(sonuc);

        System.out.println(toplam(15));
    }
}