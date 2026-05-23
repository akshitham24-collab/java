package com.company;
import java.util.Scanner;
public class percentage_5subjeacts {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
            float total=500;
        System.out.println("enter marks of 5 subjects");
        System.out.println("enter maths");
       float a=sc.nextInt();

        System.out.println("enter bio");
        float b=sc.nextInt();

        System.out.println("eng");
        float c=sc.nextInt();

        System.out.println("telugu");
            float d= sc.nextInt();

        System.out.println("hindi");
            float e= sc.nextInt();
            float sum=a+b+c+d+e;
        System.out.println("your total marks is:");
        System.out.println(sum);
            float percent=(sum/ 500)*100;
        System.out.println("marks percentage is:");
        System.out.println(percent);
    }
}
