import java.util.Scanner;

public class UserInterface {
	public static void  main(String args[]) {
		Scanner sc = new Scanner(System.in);
		int studentId=0;
		String studentName="";
		String departmentName="";
		String gender="";
		String category="";
		double collegeFee=0;
		int roomNumber=0;
		String roomType="";
		char blockName=' ';
		int busNumber=0;
		int distance=0;
		
		
		
		
		Student student=null;
		
		
		

		System.out.println("Enter Student Id :");
		studentId=Integer.parseInt(sc.nextLine()) ;
		System.out.println("Enter Student name :");
		studentName=sc.nextLine();
		System.out.println("Enter Department name:");
		departmentName=sc.nextLine();
		System.out.println("Enter gender:");
		gender=sc.nextLine();
		System.out.println("Enter category:");
		category=sc.nextLine();
		System.out.println("Enter collegeFee:");
		collegeFee=Double.parseDouble(sc.nextLine());
		
		
		
		if(category.equalsIgnoreCase("hosteller")) {
			
			System.out.println("Enter roomNumber:");
			roomNumber= Integer.parseInt(sc.nextLine());

			System.out.println("Enter blockName:");
			blockName = sc.nextLine().charAt(0);
			

			System.out.println("Enter roomType:");
			roomType = sc.nextLine();
			
			student=new Hosteller(studentId, studentName, departmentName, gender, category, collegeFee, roomNumber, blockName, roomType);
			
		}
		
		else if(category.equalsIgnoreCase("dayScholar")) {
			System.out.println("Enter busNumber");
			roomNumber= Integer.parseInt(sc.nextLine());
			System.out.println("Enter distance:");
			roomNumber= Integer.parseInt(sc.nextLine());
			student=new DayScholar(studentId, studentName, roomType, gender, category, collegeFee, busNumber, distance);
			
		}
		
		
		System.out.println("Total college Fee:"+student.calculateTotalFee());
		
		
	}

}
