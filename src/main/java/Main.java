public class Main {

    public static void main(String[] args){

        AFactory AFactory = new AFactory();
        BFactory BFactory = new BFactory();

        AFactory.createButton("A Button");
        AFactory.createCheckBox("A Box");
        AFactory.createTextField("A TextField");

        BFactory.createButton("B Button");
        BFactory.createCheckBox("B Box");
        BFactory.createTextField("B TextField");

        AFactory.display();

        System.out.println(" ");
        System.out.println("Setting new text for factory A...");

        AFactory.setButtonText("New Btn");
        AFactory.setCheckBoxText("New Box");
        AFactory.setTextFieldText("New TextField");


        AFactory.display();

        BFactory.display();
        System.out.println(" ");
        System.out.println("Setting new text for factory B...");

        BFactory.setButtonText("Different Btn");
        BFactory.setCheckBoxText("Different Box");
        BFactory.setTextFieldText("Different TextField");

        BFactory.display();
    }


}
