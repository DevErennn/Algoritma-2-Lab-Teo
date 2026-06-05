package com.eren.dersEk;

import javax.swing.*;
import java.awt.*;

class newPanel extends JPanel{
    protected void paintComponent(Graphics g){
        super.paintComponent(g);
        // EKRANI DOLDURACAK SEKİİLDE 20CM YARICAPLI DAİRELER OLUSTURMA
        int yaricap=20;
        int cap = yaricap *2;

        for(int y=0;y<getHeight();y+=cap){
            for(int x = 0;x<getWidth();x+=cap){
                g.drawOval(x,y,cap,cap);
                
            }
        }
public class GrafikCizimEk extends JFrame{
    public GrafikCizimEk(){
        add(new newPanel());

    }
}
    public static void main(String[] args) {
        GrafikCizimEk frame = new GrafikCizimEk();
        frame.setTitle("CIZIM");
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.setSize(400,400);
        frame.setVisible(true);


    }
}
