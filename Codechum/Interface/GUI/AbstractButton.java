package Interface.GUI;

public abstract class AbstractButton implements Clickable, Resizable {
    protected String title;
    protected int width;
    protected int height;
    protected boolean isClicked;
    
    public AbstractButton(String title, int width, int height){
        this.title = title;
        this.width = width;
        this.height = height;
        this.isClicked = false;
    }
    
    public String getTitle(){
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public int getWidth(){
        return width;
    }
    
    public void setWidth(int width) {
        this.width = width;
    }
    
    public int getHeight(){
        return height;
    }
    
    public void setHeight(int height) {
        this.height = height;
    }
    
}