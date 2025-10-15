package com.codegnan.fundamentals;

import java.util.Scanner;

public class Triangleareacalculator {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	System.out.println("enter base");
	double base=s.nextDouble();
	System.out.println("enter height");
	double height=s.nextDouble();
	double area=0.5*base*height;
	System.out.println(area);
	s.close();
	
}
}