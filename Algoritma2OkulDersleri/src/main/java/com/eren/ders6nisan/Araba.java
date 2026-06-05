package com.eren.ders6nisan;

public class Araba {
    String plaka;
    String marka;
    int gunlukUcret;
    int kiradakiGun;
    boolean suankiDurum;
    
    public Araba(String plaka,String marka,int gunlukUcret,int kiradakiGun,boolean suankiDurum){
        this.plaka = plaka;
        this.marka = marka;
        this.gunlukUcret = gunlukUcret;
        this.kiradakiGun = 0;
        this.suankiDurum = false;

    }

    public void kirayaVer(int gun){
        if(suankiDurum == true){
            System.out.println("arac zaten kriada");
        }else{
            kiradakiGun = gun;
            suankiDurum = true;
        }
    }

    public void kiradanAl(){
        if(suankiDurum == false){
            System.out.println("arac kirada degil");
        }else{
            kiradakiGun = 0;
            suankiDurum = false;
        }
    }

    public int toplanUcret(){
        double toplam;
        toplam = gunlukUcret*kiradakiGun;
        if(kiradakiGun > 7){
            return (int)(toplam*0.9);
        }else{
            return (int)toplam;
        }
    }

    public void durumYaz(){
        System.out.println("marka" + marka);
        System.out.println("plaka" + plaka);
        System.out.println("kira durumu" + suankiDurum);
        
    }

}
