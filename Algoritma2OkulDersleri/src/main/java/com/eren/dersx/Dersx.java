package com.eren.dersx;

public class Dersx{
    private int guc;
    private int sure;

    public Dersx(){
        this.sure =0;
        this.guc = 1;
    }

    public void sure(){
        sure+=30;
    }

    public void gucuDegis(){
        if(guc==1) guc=2;
        else guc=1;
    }
}
