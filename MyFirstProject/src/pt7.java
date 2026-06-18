import java.util.Scanner;

public class pt7 {
    public static void main(String[] args){

        // if statement = proforms a blook of code if its condition is true

        Scanner scanner = new Scanner(System.in);

        String name;
        int age;
        boolean isStudent;

        System.out.print("Enter your name:");
        name = scanner.nextLine();

        System.out.print("Enter your age: ");
        age = scanner.nextInt();

        System.out.print("Are you a student (true/false): ");
        isStudent = scanner.nextBoolean();

        //GROUP1
        if (name.isEmpty()){
            System.out.print("You didn't enter your name! 😘");
        }
        else{
            System.out.print("Hello " + name + "!🤣");
        }
        //GROUP2
        if (age >= 65) {
        
            System.out.print ("You are a senior!");
        }
        else if(age >= 18){
            System.out.print("You are an adult!");
        }
        else if (age < 0) {
            System.out.print("You haven't been born yet!");
        }
        else if (age == 0) {
            System.out.print("You are a baby!");
        }
        else{
            System.out.print("You are a child!");
        }

        //GROUP3

        if (isStudent) {
            System.out.print("Ypu are a student!");
        }
        else{
            System.out.print("You are NOT a student");
        }
        scanner.close();
    }
}
