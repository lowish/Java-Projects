public class WorkingDog extends Dog implements Worker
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
		System.out.println("I am a Dog who works");
		System.out.println("I have " + hours+" hours of profesional Training! ");
		
	}
	public void work2()
	{
		System.out.println("My other work is guarding the Dog owners house.");
	}
}