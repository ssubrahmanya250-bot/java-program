package module1;

public class array {

public static void main(String[] args) {
    int[] numbers = {10, 20, 30, 40, 50};


    System.out.println("First element: " + numbers[0]);


    numbers[2] = 35;


    System.out.println("All elements in the array:");
    for (int i = 0; i < numbers.length; i++) {
        System.out.println("Index " + i + ": " + numbers[i]);
    }
}
}



