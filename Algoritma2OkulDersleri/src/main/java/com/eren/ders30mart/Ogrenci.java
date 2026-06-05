package com.eren.ders30mart;

public class Ogrenci {
    int ogrNo;
    String isim;
    int vize;
    int genel;

    public Ogrenci(int ogrNo, String isim,int vize, int genel){

        this.ogrNo = ogrNo;
        this.isim = isim;
        this.vize = vize;
        this.genel = genel;

    }

    public double ortalama(){
        return vize*0.4 + genel*0.6;
    }

    public String durum(){
        if(genel <50 || this.ortalama() < 50){
            return "kaldi";
        }else
            return "gecti";
    }
}
