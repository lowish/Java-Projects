package Interface.GUI;

public class NormalButton extends AbstractButton {
    public NormalButton(String title, int width, int height) {
        super(title, width, height);
    }
    
    @Override
    public void click(){
        this.isClicked = !this.isClicked;
        if (this.isClicked) {
            System.out.println("Button is clicked");
        } else {
            System.out.println("Button is not clicked anymore");
        }
    }
    
    @Override
    public void resize(int newWidth, int newHeight) {
        this.width = newWidth;
        this.height = newHeight;
    }
    
    @Override 
    public void resize(int multiplier) {
        this.width *= multiplier;
        this.height *= multiplier;
    }
    @Override
    public String toString() {
        return "NormalButton ((" + width + "px, " + height + "px) - Clicked = " + isClicked + ")";
    }
}