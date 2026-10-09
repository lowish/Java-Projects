package Interface.SweetLovers;

public abstract class Friend implements Lover {
    private char gender;
    private boolean isLoved;
    
    public Friend(char gender) {
        this.gender = gender;
        this.isLoved = false;
    }
    
    @Override
    public void receiveLove(){
        this.isLoved = true;
    }
    
    @Override
    public String toString() {
        return gender + " - " + isLoved;
    }
}
