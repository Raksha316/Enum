package com.enumm;

enum Course{
	java,python,devops;
}

public class Demo2 {
	      enum WEEKENDS{
	    	  SATURDAY, SUNDAY;
	      }
	
	public static void main(String[] args) {
		//access multiple values//
		Course[] val = Course.values();
			for(Course i : val) {
				System.out.println(i);
			}
		//access single value 
			System.out.println(WEEKENDS.SUNDAY);
	}

}
