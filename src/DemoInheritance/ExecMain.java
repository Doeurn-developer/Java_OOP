package DemoInheritance;

public class ExecMain {
    public static void main(String[] args) {
        System.out.println("Hello World");


        //parent ===> child

        //create animal object
        Animal animal = new Animal();
        animal.eat();
        animal.sleep();


        System.out.println("\n----------------------");
        System.out.println("Retile Child of Animal");


        //Create Retile Object
        Reptile retile = new Reptile();
        retile.eat();    //call parent method
        retile.sleep();  //call parent method
        retile.crawl();  //call retile method

        System.out.println("\n----------------------");
        System.out.println("Mamal Child of Animal");

        //create mamal object
        Mamal mamal = new Mamal();
        mamal.eat();
        mamal.sleep();
        mamal.breastfeed();

        System.out.println("\n----------------------");
        System.out.println("Human Child of mamal");

        //create Human object
        Human human = new Human();
        human.eat();
        human.sleep();
        human.breastfeed();//call method from mamal
        human.speak();
        human.walk();
    }
}
