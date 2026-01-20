public class ButtonA extends Button {
    public String text;
    public ButtonA(String text){
        this.text = text;
    }
    @Override
    public void display(){
        System.out.println("|" + text + "|");
    }

    @Override
    public void setText(String text){
        this.text = text;
    }

}
