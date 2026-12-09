package costructor;

public class this_keyword {
       int id;
        String name;

        // Constructor
        this_keyword(int id, String name) {
            this.id = id;       // 'this.id' refers to the instance variable
            this.name = name;   // 'name' refers to the constructor parameter
        }

        void display() {
            System.out.println("ID: " + this.id + ", Name: " + this.name);
        }

        public static void main(String[] args) {
            this_keyword t = new this_keyword(101, "subrahmanya");
            t.display();
        }
    }


