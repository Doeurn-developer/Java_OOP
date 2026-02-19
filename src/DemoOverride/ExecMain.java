package DemoOverride;

public class ExecMain {
    public static void main(String[] args) {
        //Create object Cart
        Cart cart = new Cart();
        cart.MessageGreeting();

        //Create BirthdayCart
        BirthdayCart birthdayCart = new BirthdayCart();


        System.out.println(cart.MessageGreeting());
        System.out.println("=============================\n");
        System.out.println(birthdayCart.MessageGreeting());
        birthdayCart.showDate();
        System.out.println(birthdayCart.showDate());

    }
}
