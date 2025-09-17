package org.example.First;

public class Senario {
    //Scenario 1
    public static void main(String[] args)
    {
        int num;
        num = 8;
        //num % 2==0
        if (num / 2 == 1 ){
            System.out.println(num+" is even");

        } else if (num == 0) {
            System.out.println(num+"is zero");

        }
        else
        {
            System.out.println(num+" is odd");
        }

//Scenario 2
            int x;

x=1;
while (x <= 5){
    System.out.println(x);
    x++;
}
//Scenario 3
        double value = 5.99;
int b=(int) value;
        System.out.println(b);

        //Scenario 4
        String name;
        name="Dani";
        if (name.length()>5){
            System.out.println("Long name");
        }
else {
            System.out.println("short name");
        }
        //Scenario 5

        int m,n,w;
m=10;
n=20;
w=1;
if (w>m && w<n){
    System.out.println("Number is between "+ m + " and " + n);
}
else {
    System.out.println("Number not is between "+ m + " and " + n);
}

//Scenario 6
        int c,v;
c=8;
v=3;
int Sum=c+v;
int Difference=c-v;
int Product=c*v;
int Quotient=c/v;
        System.out.println("Sum: "+ Sum);
        System.out.println("Difference: "+ Difference);
        System.out.println("Product: "+ Product);
        System.out.println("Quotient: "+ Quotient);

        //Scenario 7
String str1="Hello";
String str2 = "Hello";

if (str1.equals(str2)){
    System.out.println("Strings are equal");
}
else {
    System.out.println("Strings are not equal");
}

//Scenario 8

double t;
t=10;
while (t>=1){
    System.out.println(t);
    t=t/2;
}
//Scenario 9
        int u;
u=0;
if (u>0){
    System.out.println("Positive");
} else if (u<0) {
    System.out.println("Negative");


} else if (u==0) {
    System.out.println("Zero");

}
//Scenario 10

                int age;
age =18;
boolean hasLicense = false;

if (age>=18 && hasLicense){
    System.out.println("Can drive");
}
else {
    System.out.println("Cannot drive");
}
    }
    }

