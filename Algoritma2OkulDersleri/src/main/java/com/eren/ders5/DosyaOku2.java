package com.eren.ders5;

/*

haftaya quiz

ödev
bir dosyada öğrencilerin adı soyadı vize final dosyaya 
seçim tabanlı menü hazılar 1öğrenci ekle 2dosyadakı ogrencilerin bbilgi listele
 3dosyadaki bilg okuyup kalanları kalan.tx geecenleri gecen.txt 4 çıkış

*/

import java.io.*;
import java.util.Scanner;

public class DosyaOku2 {
    public static void main(String[] args) {
        Scanner oku;
        File dosya = new File("sayilar_2,txt");

        try{

            oku = new Scanner(dosya);
            int i=0;
            while(oku.hasNext()){
                String satir=oku.nextLine();
                String []dizi = satir.split(" ");

                int top=0;

                for(int j=0;j<dizi.length;j++){
                    top = top + Integer.parseInt(dizi[j]);
                    System.out.println(i+".satir toplami ;  " + top);
                    i++;
                }
                
            }
            oku.close();

        } catch(Exception e){

        }
    }
}
