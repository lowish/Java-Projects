package Interface.GUI;

public class Checkbox implements Clickable {
    private boolean isChecked;
    private String text;
    
    public Checkbox(String text) {
        this.text = text;
        this.isChecked = false;
    }
    @Override
    public void click(){
        this.isChecked = !this.isChecked;
        if (isChecked) {
            System.out.println("Checkbox is checked");
        } else {
            System.out.println("Checked is unchecked");
        }
    }
    
    @Override
    public String toString() {
        return "Checkbox (" + text + " - Checked = " + isChecked + ")";
    }
}