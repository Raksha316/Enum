package com.enumm;
//create the enum//
enum Course1{
	python, java, devops;
}
public class Demo {
	
	public static void main(String[] args) {
		//access the enum//
		Course1[] val = Course1.values();
		//for each loop//
		for( Course1 i : val) {
			System.out.println(i);
		}
	}

}
