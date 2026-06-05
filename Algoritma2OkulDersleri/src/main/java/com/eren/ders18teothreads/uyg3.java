package com.eren.ders18teothreads;


class dosyaindir extends Thread{
    private String dosyaAdi;
    public dosyaindir(String dosyaAdi){
        this.dosyaAdi = dosyaAdi;
    }
    
    public void run(){
        for(int i=0;i<100;i+=(Math.random()*10)){
            System.out.println(dosyaAdi + " indiliyor..."+i);
            try {
                Thread.sleep(1000);
            } catch (Exception e) {}
        }
        System.out.println(dosyaAdi + " indirildi");
    }
}
public class uyg3 {
    public static void main(String[] args) {
        dosyaindir d1 = new dosyaindir("Call of Duty 2");
        dosyaindir d2 = new dosyaindir("Counter Strike 2");
        d1.start();
        d2.start();
    }
}
