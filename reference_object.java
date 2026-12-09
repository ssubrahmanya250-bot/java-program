package module1;

public class reference_object {
    int marks;
     static void main(String[] args) {
         reference_object r =new reference_object();
         r.marks=45;
         System.out.println(r.marks);
         reference_object r1 = r;
         r1.marks=50;
         System.out.println(r1.marks);


        }
    }

