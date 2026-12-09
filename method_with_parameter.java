package method;

public class method_with_parameter {

    void display(int a,int b){
        System.out.println(a+b);
    }

    static void main(String[] args) {
        method_with_parameter m= new method_with_parameter();
        m.display(10, 20);

    }
}
