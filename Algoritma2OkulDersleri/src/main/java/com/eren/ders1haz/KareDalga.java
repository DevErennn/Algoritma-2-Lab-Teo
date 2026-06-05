package com.eren.ders1haz;

import java.awt.*;
import javax.swing.JPanel;

//sin fonk dalgası
public class KareDalga extends JPanel{

    
    protected void paintComponent(Graphics g){
        super.paintComponent(g);
        int width = getWidth();
        int height = getHeight();

        int tepeNok = 100;
        int frekans = 50;

        int[] xn = new int[1000];
        int[] yn = new int[1000];

        System.out.println(width);
        System.out.println(height);

        for(int i=0;i<width;i++){
            
            double sinDegeri = Math.sin(2.Math.PI*frekans*i)/
            double kareDegeri =
            double y = height/2+tepeNok*kareDegeri;

            xn[i] =0;
            yn[i] =0;
        }
        
    }   

}
