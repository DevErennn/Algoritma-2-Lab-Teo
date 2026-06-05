package com.eren.ders1veya2;

public class Ders1Veya2 {

    public static int kacdefa(String str,char c){
        int sayac = 0;
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)==c){
                sayac++;
            }
        }

        return sayac;
    }
    public static int rkacdefa(String str, char c){
        
        if(str.length()==0) return 0;
        if(str.charAt(str.length()-1) == c)
            return 
            1+rkacdefa(str.substring(0, str.length()-1),c);
        else
            return
            0 + rkacdefa(str.substring(0, str.length()-1),c);         
    }
    public static void isim(String isim,int kez){

        if(kez>0){
            System.out.println(isim);
            isim(isim,kez-1);
        }
        

    }
    public static void karakter(String isim,int kez){
        if(kez<isim.length()){
            System.out.println(isim.charAt(isim.length()-1));
            karakter(isim,kez+1);
        } 
    }
    public static void terskarakter(String isim,int kez){
        if(kez>=0){
            System.out.println(isim.charAt(isim.length()-1));
            terskarakter(isim, kez-1);
        }
    }
    public static int bastop(int sayi){
        int toplam =0;
        while(sayi>0){
            
            toplam += sayi%10;
            sayi = sayi/10;
            
        }
        return toplam;
    }
    public static int rbastop(int sayi){
        if(sayi==0) return 0;
        else return sayi%10+rbastop(sayi/10);
    }
    public static String ters(String str){

        String sonuc = "";
        for(int i=str.length()-1;i>=0;i--){
            sonuc += str.charAt(i);
        }
        return sonuc;

    } 
    public static String rters(String str){

        if(str.length()==0)
            return "";
        else return ters(str.substring(1))+str.charAt(0);

        /* 
        string
        g + ters(str.substring)
        */
    
    }
    //oklid algorith
    public static int obeb(int a,int b){
        if(b==0) return a;
        else
            return obeb(b, a%b);
    }
        
    public static void main(String[] args){
        int kez = 0;
        String isim = "Eren";
        char c = 'i';
        String str = "Eren";
        
        System.out.println(kacdefa(str,c));   
        terskarakter(isim , kez); 
    }
}
/*

dizideki en büyük elemanı recursive olarak bulan method

verilen bir stringdeki yine verilen bir karakteri silen method yazınız

sıralı bir dizide verilen elemanı recursive olarak bulan method

recursive olarak kendisine bir string alan ve bu string bir url adresi 
    bu adresten dosya adını bulan recursive method


*/