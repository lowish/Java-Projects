import java.util.*;

class mainClass{
	public static void main(String [] args)
	{
		Scanner input = new Scanner(System.in);
		//System.out.println("main");og
		System.out.print("What is the Dog's name : ");
		String dogN = input.nextLine();
		System.out.print("Enter Dog working hours : ");
		int wh = input.nextInt();
		input.nextLine();
		System.out.print("What is the Cat's name : ");
		String catN = input.nextLine();
		System.out.print("Enter Cat working hours : ");
		int wh1 = input.nextInt();
		
		WorkingDog a = new WorkingDog();
		a.setName(dogN);
		a.setHours(wh);
		a.work();
		a.work2();
		
		WorkingCat b = new WorkingCat();
		b.setName(catN);
		b.setHours(wh1);
		b.work();
		b.work2();
		
		
	}
}