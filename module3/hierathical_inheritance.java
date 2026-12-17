package module3;

public class hierathical_inheritance {
    void display() {
        System.out.println(" i am student");
    }
}

class eng_student extends hierathical_inheritance {
    void display1() {
        System.out.println(" i am eng student");
    }
}

class AIML_student extends hierathical_inheritance{
    void display2() {
        System.out.println(" i am aiml student");
    }
}

class third{
    public static void main(String[] args) {
        eng_student e = new eng_student();
        e.display();
        e.display1();
        AIML_student a = new AIML_student();
        a.display();
        a.display2();
    }
}
