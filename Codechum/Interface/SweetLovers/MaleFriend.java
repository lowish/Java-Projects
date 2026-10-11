package Interface.SweetLovers;

public class MaleFriend extends Friend implements BoyFriend {
    private int flowersGiven;
    private FemaleFriend lover;
    
    public MaleFriend() {
        super('M');
        this.flowersGiven = 0;
    }
    
    @Override
    public void setLover(Lover lover){
        if (lover instanceof FemaleFriend) {
            this.lover = (FemaleFriend) lover;
        }
    }
    
    @Override
    public void giveLove(){
        System.out.println("mwamwa");
        if (this.lover != null) {
            this.lover.receiveLove();
        }
    }
    
    @Override
    public void giveFlowers(int flowerCount){
        this.flowersGiven += flowerCount;
        if (this.lover != null) {
            this.lover.receiveFlowers(flowerCount);
        }
    }
}