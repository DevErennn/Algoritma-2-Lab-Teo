package com.eren.olmayandersvizesonrasikendicalismam;

public class Main {
    public static void main(String[] args) {
        
        Kopek k1 = new Kopek();
        k1.eat();
        k1.sleep();
        k1.move();

        Kedi kdy = new Kedi();
        kdy.eat();
        kdy.move();
        kdy.sleep();

        System.out.println("--------------------");

        kdy.sesCikar();
        k1.sesCikar();
        
    }
}