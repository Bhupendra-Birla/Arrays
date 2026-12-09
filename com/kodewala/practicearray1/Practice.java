package com.kodewala.practicearray1;

public class Practice {

	int id =101;
	String name ="Bhupendra";
	

// to string method is used to provide string representation to an object.
	//object ki info ko   string me represent krna 
	@Override
	public String toString() {
		return   id +  " "     +name;
		
		
	}
//static {
//	System.out.println("Practice.enclosing_method(1)");
//}
//	
//static {
//	System.out.println("Practice.enclosing_method(2)");
//}

	public static void main(String[] args) {
		Practice practice = new Practice();
		System.out.println(practice);
		

	}

}
