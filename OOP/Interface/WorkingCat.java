public class WorkingCat extends cat implements Worker
{
	private int hours;
	public void setHours(int hrs){
		hours = hrs;
	}
	public int getHours(){
	return hours;
	}
	public void work()
	{
		speak();
		System.out.println("I am a Cat who works");
		System.out.println("I have " + hours+" hours of Meow Training! ");
		
	}
	public void work2()
	{
		System.out.println("My other work is catching mice.");
	}
}