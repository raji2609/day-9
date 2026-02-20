import java.util.ArrayList;
import java.util.Collections;

public class List {
	
	public static void main(String[] args) {
		//TODO Auto-generated method stub
		
		
		ArrayList<String> students = new ArrayList<String>();
		students.add("raji");
		students.add("sudeeksha");
		students.add("yazhini");
		students.add("vaibavi");
		
		 Collections.sort(students);
		 
		System.out.println("sorted student names:");
		for (String name : students) {
            System.out.println(name);
	}
	
	}
}
