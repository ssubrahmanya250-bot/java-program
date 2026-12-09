package module1;
//object cereation
public class car {
    String model;
    float price = 103;
    int mileage = 23;

    void move(){
        System.out.println("car is moving");
    }

   public static void main(String[] args) {
        car c1=new car();
        c1.model="BMW";
        System.out.println(c1.model);
       System.out.println(c1.price);
       System.out.println(c1.mileage);
       c1.move();



   }

}
