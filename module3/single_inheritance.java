package module3;

 class single_inheritance {
    String name ;
    void display() {
        System.out.println("animal eats");
    }
}

class dog extends single_inheritance{
    String name1 = "dishu";
    void display1(){
        System.out.println(  "dog barks ");
        System.out.println( name1 + " is dog ");
        System.out.println( name1 + " she is not dog she is mine ❤\uFE0F ");
    }
}
class first {
    public static void main(String[] args) {
        dog d = new dog();
        d.name = "subbu";
        d.display();
        d.display1();
        System.out.println(d.name);
        System.out.println(d.name1);


    }

}

