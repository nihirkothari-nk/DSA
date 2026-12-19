//import java.util.Scanner;
//public class Que {
//    static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        System.out.println("Enter your name:");
//        String name = input.nextLine();
//
//        System.out.println("Enter your age: ");
//        int age = input.nextInt();
//
//        System.out.println("My name is " + name + " and my age is " + age);
//    }
//}

import java.util.Scanner;
public class Que {
    static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int a = input.nextInt();
        int b = input.nextInt();

        if (a>b){
            System.out.println("a is greater than b " );
        }else{
            System.out.println("b is greater than a");
        }

    }
}