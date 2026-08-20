import java.util.InputMismatchException;
import java.util.Scanner;

public class UseCarRental {
    static Scanner input =new Scanner(System.in);
    public static void main(String[] args) {

        try {
            System.out.println("Enter Car Rental Details");
            System.out.print("Enter Rentrs name : "); String name = input.nextLine();
            System.out.print("Enter Rentrs zipcodee : "); int zip = input.nextInt();
            System.out.print("Enter the no of days to rent : "); int days = input.nextInt();
            System.out.println("Choose Car Size");
            System.out.println("[1]\tEconomy\n[2]\tMidsize\n[3]\tFullSize\n[4]\tLuxury\n[5]\tExit");
            System.out.print("Enter choice : "); int cs = input.nextInt();
            check(zip, days, cs);
            if (cs==1 || cs==2 || cs==3 )
                {
                    System.out.println("Displaying car rental details");
                    CarRental cr = new CarRental(name, zip, cs, days);
                    cr.display();
                }
            else if (cs==4)
                {
                    System.out.println("Displaying luxury car rental details");
                    LuxuryCR lux = new LuxuryCR(name, zip, cs, days);
                    lux.display();
                }

            else if (cs==5)
                {
                    System.out.println("Thank you for using my program.");
                }    
            } 
            
            catch (InputMismatchException e) {
                System.out.println("Error : "+DataMessages.msg[1]);
            }

            catch (DataException ee)
            {
                System.out.println("Some data are out of range.");
                System.out.println("Error : "+ee.getMessage());
            }
        
    }
    static void check(int zip, int days, int cs) throws DataException
    {
        if (days<1) throw new DataException(DataMessages.msg[2]);
        if (days>15) throw new DataException(DataMessages.msg[3]);
        if (zip<1000) throw new DataException(DataMessages.msg[4]);
        if (zip>9999) throw new DataException(DataMessages.msg[5]);
        if (cs!=1||cs!=2||cs!=3||cs!=4||cs!=5) throw new DataException(DataMessages.msg[6]);
    }
}
