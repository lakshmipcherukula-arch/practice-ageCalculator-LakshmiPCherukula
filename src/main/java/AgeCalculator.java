import java.util.Scanner;

public class AgeCalculator {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your age: ");
        int age = scanner.nextInt();
        int yearsLeft = 100 - age;
        System.out.println("You have " +yearsLeft+ " years left to become 100");
    }
}
