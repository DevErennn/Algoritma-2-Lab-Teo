package com.eren.ders18teothreads;

class thrd4 extends Thread{
    
    public synchronized topla(int i){
        for(int n=0;n<10;n++){
            System.out.println(Thread.currentThread().getName()+":"+(i+n));
            try {
                Thread.sleep(2000);
            } catch (Exception e) {}
        }
        
    }
    public void run(){
        topla(10);
    }
}
public class uyg4 {
    public static void main(String[] args) {
        thrd4 t1 = new thrd4();
        thrd4 t2 = new thrd4();
        t1.setName("T1");
        t2.setName("T2");

        t1.start();
        t2.start();
    }
}
