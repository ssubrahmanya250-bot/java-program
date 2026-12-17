package module3;

public class hierathical_scenario {
    void sound(){
        System.out.println("animal make sound ");
    }
}

class Dog extends hierathical_scenario{

    void sound(){
        System.out.println("bow bow");
    }

}

class cat extends hierathical_scenario{

    void sound(){
        System.out.println("meow");
    }

}


class Super {
    public static void main(String[] args) {
        hierathical_scenario a;
        a= new hierathical_scenario();
        a.sound();
        a= new Dog();
        a.sound();
        a= new cat();
        a.sound();




    }
}
