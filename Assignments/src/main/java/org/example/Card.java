package org.example;

public class Card{

    Double id;
    String Fullname,Country,Birthday,Birthplace, Sex;
    Card( double i, String f, String c, String pd, String bp,String s){
        id=i;
        Fullname=f;
        Country=c;
        Birthday=pd;
        Birthplace=bp;
        Sex=s;
    }
public void Printcard(){
    System.out.println("ID : "+id);
    System.out.println("Full name : "+Fullname);
    System.out.println("Country : "+Country);
    System.out.println("Birthday : "+Birthday);
    System.out.println("Birthplace : "+Birthday);
    System.out.println("Sex : "+Sex);

}
public String End(){
        String X="The end";
        return X;
}
}
