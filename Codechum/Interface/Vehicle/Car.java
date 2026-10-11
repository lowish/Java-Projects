package Interface.Vehicle;

public class Car implements VehicleControls {
    
    @Override
    public void startEngine(){
        System.out.println("Engine started.");
    }
    
    @Override
    public void stopEngine(){
        System.out.println("Engine stopped.");
    }
    
    @Override
    public void turnOnHeadlights(){
        System.out.println("Headlights turned on.");
    }
    
    @Override 
    public void turnOffHeadlights(){
        System.out.println("Headlights turned off.");
    }
    
    @Override 
    public void honk(){
        System.out.println("Horn sounds.");
    }
}