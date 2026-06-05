package com.eren.ders6nisan;

public class Rasyonel {
    
    int pay;
    int payda;

    public Rasyonel(int pay,int payda){
        if(payda == 0){
            throw new IllegalArgumentException("payda sifir olamaz");
        }
        this.pay = pay;
        this.payda = payda;
        this.sadelestir(this.pay, this.payda);
    }

    public int sadelestir(int pay,int payda){
return 1;
    }
    public static Rasyonel topla(Rasyonel r1,Rasyonel r2){
        int yeniPay = r1.pay*r2.payda + r2.pay*r1.payda;
return new Rasyonel(yeniPay, r1.payda*r2.payda);
    }

}
