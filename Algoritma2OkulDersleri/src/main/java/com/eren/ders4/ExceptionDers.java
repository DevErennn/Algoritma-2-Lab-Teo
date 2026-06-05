package com.eren.ders4;

public class ExceptionDers {

    public static void main(String[] args){

        int a = 0;
        try{
            a = 2/0;
        }catch(java.lang.Exception err){
            System.out.println(err.getMessage());
        }

        

        System.out.print(a);
    }
    
}
