public class pt2 {
    public static void main(String[] arge){
        int age = 12;
        int year = 2025;
        int quantity = 1;

        double price = 19.99;
        double gpa = 3.5;
        double temperature = -12.5;

        char grade = 'A';
        char symbol = '!';
        char currency = '$';

        boolean isStudent = false;
        boolean forSale = false;
        boolean isOnline = true;

        String name = "Toon";

        System.out.println("The year is " + year);
        System.out.println("$"+price);
        System.out.println(grade);
        System.out.println(isStudent);
        if (isStudent) {
            System.out.println("You are a student!");
        }
        else {
            System.out.println("You are NOT a student!");
        }
        System.out.println(name);
        System.out.println("My name is "+name);
    }
}
