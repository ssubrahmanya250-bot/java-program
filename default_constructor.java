package costructor;

public class default_constructor {
    String name;

    default_constructor(){
        name = "subbu love dishu \uD83D\uDC95";
    }

    void display(){
        System.out.println(name);
    }

    static void main(String[] args) {
        default_constructor d = new default_constructor();
        d.display();
    }
}
