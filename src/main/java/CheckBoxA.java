public class CheckBoxA extends CheckBox{
    public String text;
    public CheckBoxA(String text){
        this.text = text;
    }
    @Override
    void display() {
        System.out.println("+-----+");
        System.out.println("|"+ text +"|");
        System.out.println("+-----+");
    }
    @Override
    public void setText(String text){
        this.text = text;
    }
}
