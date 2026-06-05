package com.eren.ders5;

import java.io.*;
import java.util.Scanner;
/*
negatif sayı girilene kadar girilen sayıları dosyaya yazan
sonra dosyadaki sayıları okuyarak ortalamasını ve kaç adet oldugunu
bulan program
*/
public class Neybu {
    public static void main(String[] args) {
        File dosya = new File("sayiler.txt");
        PrintWriter yaz;
        Scanner klavye = new Scanner(System.in);

        try{

            yaz = new PrintWriter(dosya);

            while(true){
                System.out.println("sayi gir");
                int sayi =klavye.nextInt();
                if(sayi<0) break;
                else
                    yaz.println(sayi);
            }
            yaz.close();

            Scanner oku = new Scanner(dosya);

            int top = 0,say = 0;

            while(oku.hasNext()){
                int okunan = oku.nextInt();
                top += okunan;
                say++;
            }
            double ort = (double)top/say;
            System.out.println("ortalama =  " + ort);

        } catch (Exception e){

        }
    }
}
