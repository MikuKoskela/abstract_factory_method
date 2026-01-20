public class BFactory extends UIFactory {
    public ButtonB buttonB;
    public TextFieldB textFieldB;
    public CheckBoxB checkBoxB;

    public void createButton(String text){
        buttonB = new ButtonB(text);
    };
    public void createTextField(String text){
        textFieldB = new TextFieldB(text);
    };
    public void createCheckBox(String text){
        checkBoxB = new CheckBoxB(text);
    };
    public void setButtonText(String text){
        buttonB.setText(text);
    }
    public void setTextFieldText(String text){
        textFieldB.setText(text);
    }
    public void setCheckBoxText(String text){
        checkBoxB.setText(text);
    }
    public void display(){
        System.out.println(" ");
        System.out.println("Factory B");
        buttonB.display();
        textFieldB.display();
        checkBoxB.display();
    }
}
