package com.eren.ders5;

import java.io.*;

public class Main {
    public static void main(String[] args) {

        PrintWriter yaz;

        File dosya = new File("veri.txt");

        try{

            yaz = new PrintWriter(dosya);
            yaz.println("merhaba dunya");
            yaz.println("java dosya islemler");
            yaz.println(2026);
            yaz.close();
        }   catch (Exception e){


        }
    }
}