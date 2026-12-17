package module3;

public class hybrid_inheritance {
    void display(){
        System.out.println(" i am principal");
    }
}

class hod extends hybrid_inheritance{
    void display1(){
        System.out.println(" i am hod");
    }
}

class staff extends hod{
    void display2(){
        System.out.println(" i am staff");
    }
}

class UG extends staff{
    void display3(){
        System.out.println(" i am UG student");
    }
}

class pg extends staff{
    void display4(){
        System.out.println(" i am PG student");
    }
}

class fourth{
    static void main(String[] args) {
        UG u = new UG();
        pg p = new pg();
        u.display();
        u.display1();
        u.display2();
        u.display3();
        p.display();
        p.display1();
        p.display2();
        p.display4();
    }

}


