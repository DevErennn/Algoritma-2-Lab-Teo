package com.eren.ders12mayis;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;

import java.awt.event.MouseMotionListener;
//keylist lab ornekleer
class newPanel extends JPanel implements MouseMotionListener{
    int x=0,y=0;
    public newPanel(){
        x=20;
        y=20;
        
        addMouseMotionListener(this);
    }
    protected void paintComponent(Graphics g){
       
        super.paintComponent(g);
        g.setColor(Color.RED);
        g.fillOval(x,y,30,30);

        /*//Satranc Tahtasi
        int w = getWidth();
        int h= getHeight();

        int kareG = w/8;
        int kareY = h/8;

        for(int satir =0;satir<8;satir++){

            for(int sutun = 0;sutun<8;sutun++){

                if((satir + sutun) % 2 == 0){
                    g.setColor(Color.WHITE);
                } else {
                    g.setColor(Color.BLACK);
                }
                g.fillRect(sutun*kareG, satir*kareY , kareG , kareY);
            }
        }

        /* EKRANI DOLDURACAK SEKİİLDE 20CM YARICAPLI DAİRELER OLUSTURMA
        int yaricap=20;
        int cap = yaricap *2;

        for(int y=0;y<getHeight();y+=cap){
            for(int x = 0;x<getWidth();x+=cap){
                g.drawOval(x,y,cap,cap);
            }
        }
        */

       
        
        /*  DAİRENİN İÇİNE EŞİT ARALIKLARLA NOKTALAR KOYMA
        
        int w =getWidth();
        int h = getHeight();
        int cap = 200;
        g.drawOval(w/2-cap/2, h/2-cap/2, cap, cap);

        int mx = w/2, my=h/2;
        for(int i=0;i<w;i+=5){
            for(int j=0;j<h;j+=5){
                double mes=Math.sqrt((mx-i)*(mx-i) + (my-j)*(my-j)) ;
                if(mes<cap/2){
                    g.drawString(".",i,j);
                }
            }
        }

//------------------------------------------------------

        /*g.setColor(Color.black);
        //ucgen
        g.drawLine(150,200,300,200);
        g.drawLine(225,50,300,200);
        g.drawLine(225, 50, 150, 200);

        //kare içine çember
        /*g.setColor(Color.orange);
        g.drawRect(50 , 50, 200, 200);
        g.setColor(Color.green);
        g.drawArc(50, 50,  200, 200, 0, 360);
        g.setColor(Color.BLUE);
        g.setFont(new Font("Arial" ,Font.BOLD,30));
        g.drawString("COMPUTER",20,20);

        

        String isim = "EREN";
        int y= 50;
        for(int i=1;i<=isim.length();i++){
            g.drawString(isim.substring(0,i),50,y);

            y = y+20;
        }


        //poligon çizim
        int[]x = {100,200,300,250};*/
    }

    @Override
    public synchronized void addMouseMotionListener(MouseMotionListener e) {
        // TODO Auto-generated method stub
        super.addMouseMotionListener(e);
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        // TODO Auto-generated method stub
        
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        x= e.getX();
        y = e.getY();
        repaint();
        
    }
}

public class Grafikuygulama extends JFrame {
    public Grafikuygulama(){
        add(new newPanel());

    }
    public static void main(String[] args) {
        Grafikuygulama frame = new Grafikuygulama();
        frame.setTitle("CIZIM");
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.setSize(400,400);
        frame.setVisible(true);


    }
}
