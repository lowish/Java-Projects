public class CarRental { //parent class
    protected String name;
    protected int zip;
    protected int carSize;
    protected String CS;
    protected double rentalFee;
    protected int rentalDays;
    protected double ttl_Fee=0;

    CarRental(String name, int zip, int carSize, int rentalDays)
    {
        this.name = name;
        this.zip = zip;
        this.carSize = carSize;
        this.rentalDays= rentalDays;

        if (carSize==1)
            {
                this.rentalFee = 1702.53; CS="Economy";
            }
        else if (carSize==2)
            {
                this.rentalFee = 2213.46; CS="Midsize";
            }
        else if (carSize==3)
            {
                this.rentalFee = 2469.5; CS="Fullsize";
            }
        ttl_Fee = (this.rentalFee*rentalDays);
    }
        protected void display()
        {
            System.out.println("Renter's Name : "+name);
            System.out.println("Renter's Zipcode : "+zip);
            System.out.println("Car Size : "+CS);
            System.out.println("Daily Rental Fee : Php "+rentalFee);
            System.out.println("No of days rented : "+ rentalDays);
            System.out.println("Total Amount Due : Php "+ ttl_Fee);

        }
    
}
