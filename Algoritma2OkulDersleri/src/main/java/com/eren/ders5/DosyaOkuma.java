package com.eren.ders5;

import java.io.*;
import java.util.Scanner;

public class DosyaOkuma {
    public static void main(String[] args) {
        File dosya = new File("veri.txt");
        
        Scanner oku;

        try{
            oku=new Scanner(dosya);
            while(oku.hasNext()){
                String satir=oku.nextLine();
                System.out.println(satir);
            }
            oku.close();
        } catch (Exception e){

        }
    }
}
