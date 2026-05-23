package com.company;
import java.lang.*;
import java.util.Scanner;
public class area {
    public static void main(String arg[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter 1st side");
        float a= sc.nextFloat();
        System.out.println("enter b");
        float b = sc.nextFloat();
        System.out.println("enter 3rd side");
        float c = sc.nextFloat();
        float s = (a+b+c)/2;
        double area = Math.sqrt(s*(s-a)*(s-b)*(s-c));
       // float A = (b * h) / 2;
        System.out.println("surface area");
        System.out.println(s);
       System.out.println("area of triangle is:");
        System.out.println(area);
    }
}

