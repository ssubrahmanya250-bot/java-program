package module3;
 class inheritance_super_keyword {
    String name = "subbu";
    int age = 19;
    void  display1(){
        System.out.println("i am person");
    }
}

class student1 extends inheritance_super_keyword {
    String usn = "26UG1BYAI446-T";
    int marks = 28;
    String name = "subbu1";


    void display1() {
       super.display1();
        System.out.println("i am student");
    }
}

class superkeyword{
    static void main(String[] args) {
        student1 s = new student1();
        System.out.println(s.name);




    }
}


