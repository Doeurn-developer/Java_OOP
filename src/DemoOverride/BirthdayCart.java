package DemoOverride;
//Child class
public class BirthdayCart extends Cart {

    //have all method and variable from parent
    @Override
    public String MessageGreeting() {
        return "Wish you on your birthday!";
    }

    public String showDate() {
        return "10,may,1290";
    }
}
