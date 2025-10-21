import java.util.ArrayList;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

/* 1- Write a Java program that accept three numbers from the user and print
 the largest number . */

        System.out.println("Please enter three numbers: ");
        int num1E1 = input.nextInt();
        int num2E1 = input.nextInt();
        int num3E1 = input.nextInt();
        if (num1E1 > num2E1 && num1E1 > num3E1) {
            System.out.println("the first number is the largest: " + num1E1);
        } else if (num2E1 > num1E1 && num2E1 > num3E1) {
            System.out.println("the second number is the largest: " + num2E1);
        } else {
            System.out.println("the third number is the largest: " + num3E1);
        }

/* 2- Write a Java program that accept a String and a number from the user,then
print the character in the given index .
 */

        System.out.println("Please enter a string: ");
        input.nextLine();
        String str = input.nextLine();
        System.out.println("Please enter an index: ");
        int index = input.nextInt();
        if(index>str.length()){
            System.out.println("Invalid index ");
        }else {
            System.out.println("this index " + index + " hold this char: " + str.charAt(index));
        }

/* 3- Write a program to enter the numbers till the user wants and at the end
it should display the sum entered .
 */

        System.out.println("Please enter set of numbers: \nif you want to stop enter 0");
        int sum = 0;
        while (true) {
            int numE3 = input.nextInt();
            if (numE3 == 0) {
                break;
            } else {
                sum = sum + numE3;
            }

        }
        System.out.println("sum = " + sum);

/* 4- Write a Java program to find positive and negative numbers of
a given array: [10, -21 , 30, 31, -25]
 */

        int[] numbers = {10, -21, 30, 31, -25};
        for (int number : numbers) {
            if (number > 0) {
                System.out.println(number + " is a positive number ");
            } else {
                System.out.println(number + " is a negative  number ");
            }
        }

/* 5- Write a Java program to find the shortest word of a
given array: [“Tuwaiq”, “Bootcamp” , “Student”,"JAVA"] */

        ArrayList<String> words = new ArrayList<>();
        words.add("Tuwaiq");
        words.add("Bootcamp");
        words.add("Student");
        words.add("JAVA");

        for (String word : words) {
            System.out.println(word);
        }
        String shortest = words.get(0);
        for (String word : words) {
            if (shortest.length() > word.length()) {
                shortest = word;
            }
        }
        System.out.println("the shortest word is: " + shortest);

    }
}
