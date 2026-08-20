public class LuxuryCR extends CarRental{//child class
    protected double cf = 11754;
    LuxuryCR(String name, int zip, int carSize, int rentalDays){
        super(name, zip, carSize, rentalDays);
        this.carSize=carSize;CS="Luxury";
        this.rentalFee= 4621.02;
        ttl_Fee = (this.rentalFee*rentalDays)+cf;

    }

    protected void display()
    {
        super.display();
        System.out.println("Chauffer Fee : Php "+cf);
    }
    
}
