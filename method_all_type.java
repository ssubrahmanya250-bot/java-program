package method;

public class method_all_type {
    int a =10;
    int b =20;

    void subbu(){

        System.out.println(" is good boy");
    }

    void subbu1(int a,int b){

        System.out.println(a+b);
    }

    int add (int a , int b){

        return a+b;
    }

    static void main(String[] args) {
        method_all_type m1= new method_all_type();
        m1.subbu();
        m1.subbu1(10,30);
        int result = m1.add(12, 12);
        System.out.println(result);
    }

}
