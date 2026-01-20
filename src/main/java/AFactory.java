public class AFactory extends UIFactory{
    public ButtonA buttonA;
    public TextFieldA textFieldA;
    public CheckBoxA checkBoxA;


    public void createButton(String text){
         buttonA = new ButtonA(text);
    };
    public void createTextField(String text){
         textFieldA = new TextFieldA(text);
    };
    public void createCheckBox(String text){
         checkBoxA = new CheckBoxA(text);
    };
    public void setButtonText(String text){
        buttonA.setText(text);
    }
    public void setTextFieldText(String text){
        textFieldA.setText(text);
    }
    public void setCheckBoxText(String text){
        checkBoxA.setText(text);
    }
    public void display(){
        System.out.println(" ");
        System.out.println("Factory A");
        buttonA.display();
        textFieldA.display();
        checkBoxA.display();
    }
}
