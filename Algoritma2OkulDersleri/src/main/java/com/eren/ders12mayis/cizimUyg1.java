package com.eren.ders12mayis;
import javax.swing.*;
import java.awt.*;


class cizim extends JPanel{
    protected void  paintComponent(Graphics g){
        super.paintComponent(g);
        int w = getWidth();
        int h = getHeight();
        int genlik = 100;
        int f=5;
        int []x = new int[w];
        int []y = new int[h];

        for(int i=0; i<w ;i++){
            double sinus=h/2+genlik*Math.sin((2*Math.PI*f*i/w));
            x[i] = i;
            y[i] = (int)sinus;
        }
        g.setColor(Color.red);
        g.drawPolyline(x,y,w);
    }
    public static void main(String[] args) {
        JFrame frame = new JFrame();
        cizim p = new cizim();
        frame.setTitle("CIZIM");
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.setSize(400,400);
        frame.setVisible(true);


    }
}
public class cizimUyg1{
    
}
