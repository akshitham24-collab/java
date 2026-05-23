package com.company;

public class strings_methods {
    public static void main(String[] args) {
        String name="Akshitha";
        System.out.println(name);
      int start= 3;
      int end = 6;
        System.out.println(name .length());
        System.out.println(name.toLowerCase());
        System.out.println(name.toUpperCase());
        System.out.println(name.trim());
        System.out.println(name.substring(start));
        System.out.println(name.substring(start,end));
        System.out.println(name.replace('A','R'));
        System.out.println(name.startsWith("Ak"));
        System.out.println(name.endsWith("a"));
        System.out.println(name.charAt(5));
        System.out.println(name.indexOf("t"));
        System.out.println(name.indexOf("k",3));
        System.out.println(name.lastIndexOf("i"));
        System.out.println(name.lastIndexOf("t",3));
        System.out.println(name.equals("Akshitha"));
        System.out.println(name.equalsIgnoreCase("akshitha"));


    }
}
