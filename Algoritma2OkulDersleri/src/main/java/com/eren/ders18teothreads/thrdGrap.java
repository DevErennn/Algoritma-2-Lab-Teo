package com.eren.ders18teothreads;
/*
join()
nesne kilidi synchronized
*/
class thrduyg extends Thread{

    int i;

    public thrduyg(int i){this.i=i;}

    public void run(){

        while(true){
            try {
                System.out.println("uyuyor");
                Thread.sleep(500);
                i++;
                if(i==5){
                    System.out.println("uyandi");
                    return;
                }
            } catch (Exception e) {}
        }

    }
}
public class thrdGrap  {
    public static void main(String[] args) {
        thrduyg t = new thrduyg(0);
        t.start();
    }
}
