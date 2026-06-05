package com.eren.ders18teothreads;
import java.lang.Thread;
import java.lang.Runnable;

/* 
java.lang.Thread metotları tanım vs
öncelik ayarı
yield()
sleep()




class PrintNum implements Runnable{
    private int numToPrint;
    //100e kadar yazacak
}
class PrintChar implements Runnable{
    private char charToPrint;
    private int
    //a ve b yazacak
}

ornek cikti:
aaa1bbb2bbaa3bba45aa

*/

class thread1 extends Thread {
    int n;
    String isim;
    

    public thread1 (int n,String isim){
        this.n = n;
        this.isim = isim;

    
    }
    
    @Override
    public void run(){

        try{
            for(int i=0;i<n;i++){
                System.out.println(isim);
                Thread.sleep(500);
            }
        } catch (Exception e){
        }
        /*for(int i=0;i<n;i++){

            System.out.println(i);
            //System.out.println(i+" "+Thread.currentThread().getName()+ "  "+i);

        }*/
    }
    public static void main(String[] args) {
        thread1 t1 = new thread1(5, "Ahmet");
        t1.start();
        /*thread1 t1 = new thread1(5);
        thread1 t2 = new thread1(20);
        
        //nesneyi parametre olarak implementli olana yolluyoz
        Thread tt1 = new Thread(t1);
        Thread tt2 = new Thread(t2);
        //extend için t1.start()
        //implement için tt1.start()
        t1.start();
        t2.start();*/

    }
}

public class isParcaİki {

}
