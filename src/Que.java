import java.util.Scanner;
public class Que {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter your name:");
        String name = input.nextLine();

        System.out.println("Enter your age: ");
        int age = input.nextInt();

        System.out.println("My name is " + name + " and my age is " + age);
    }
}

