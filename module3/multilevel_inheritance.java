package module3;

public class multilevel_inheritance {
    String name = "subbu" ;
    void display() {
        System.out.println(" i am grandfather");
    }
}
class father extends multilevel_inheritance {
    void display1() {
        System.out.println(" i am father");
    }
}

class son extends father {
    void display2() {
        System.out.println(" i am son");
    }
}

class second {
    public static void main(String[] args) {
        son s = new son();
        s.name = "subbu";
        s.display();
        s.display1();
        s.display2();
    }
}
