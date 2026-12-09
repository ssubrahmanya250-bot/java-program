package statement;

public class nested_if {
    public static void main(String[] args) {
        int age = 19;
        int weight = 56;


        if (age >= 18) {
            System.out.println(" your age ok eligibal");

            if (weight >= 40) {
                System.out.println(" your weight ok eligibal");
            } else {
                System.out.println(" your weight not ok not eligibal");
            }
            } else {
                System.out.println(" your age not ok not eligibal");
              }
        }
    }



