package Interface.SweetLovers;

public class FemaleFriend extends Friend implements GirlFriend {
    private int flowersReceived;
    private MaleFriend lover;
    
    public FemaleFriend() {
        super('F');
        this.flowersReceived = 0;
    }
    
    @Override
    public void setLover(Lover lover){
        if (lover instanceof MaleFriend) {
            this.lover = (MaleFriend) lover;
        }
    }
    
    @Override
    public void giveLove(){
        System.out.println("tsuptsup");
        if (this.lover != null) {
            this.lover.receiveLove();
        }
    }
    
    @Override
    public void receiveFlowers(int flowerCount) {
        this.flowersReceived += flowerCount;
    }
}