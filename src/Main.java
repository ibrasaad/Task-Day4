import java.util.Scanner;
import java.io.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        StringBuilder str = new StringBuilder();

        //int x = input.nextInt();
        //String y = input.nextLine();
        //int sum = 0;
        //int counter=0;
       /* while(!y.equalsIgnoreCase("exit")){

            sum=sum+counter;
         counter++;

        }
        */
        System.out.println("Enter a number");
        int nums = input.nextInt();
        int result = 0;
        System.out.println("multiple of number " + "( " + nums + " )");
        for (int i = 1; i <= 12; i++) {
            result = nums * i; // 5 ,
            System.out.println(result);
        }
        //Write a program that prints the numbers from 1 to 100 such that:
        //If the number is a multiple of 3, you need to print "Fizz" instead of that
        //number.
        for (int i = 1; i <= 100; i++) {
            if (i % 3 == 0) {
                System.out.println("Fizz");
            } else if (i % 5 == 0) {
                System.out.println(" Buzz");
            } else if (i % 3 == 0 && i % 5 == 0) {
                System.out.println("FizzBuzz ");

            } else {
                System.out.println(i);
            }

        }


        /*
        Write a Java program to reverse a string.
        Test Data: Input a string: The quick brown fox Expected Output: Reverse
        string: xof nworb kciuq ehT
         */

        input.nextLine();

        System.out.println("Enter Sentnce");
        String sen3 = input.nextLine();
        str.append(sen3);
        while (!sen3.isEmpty()) {
            System.out.println("Reverse string : " + str.reverse());
            break;
        }


        /*
        .Write a program to find the factorial value of any number entered
        through the keyboard. 4! count--  and( * count)
         */
        System.out.println("Enter the number to factorial ");
        int num5 = input.nextInt(); //5 ---- count >=num5  ---- num5.len
        int result44 = 1;
        //5    // 5
        for (int i = num5; i >= 1; i--) {

            result44 = result44 * (i);

        }
        System.out.println("The Factorial of is  " + num5 + " : " + result44);


        /*
        Two numbers are entered through the keyboard. Write a program to find
        the value of one number raised to the power of another. (Do not use Java
        built-in method)

         */
        System.out.println("The first number ");
        int num1_os = input.nextInt(); //5   asas
        System.out.println("The second number ");
        int num2_os = input.nextInt();// os
        int result_os = 1;
        int i = 1;    //
        while (i <= num2_os) {    //  5         // 4
            result_os = (result_os) * num1_os;
            //1            6 *  6
            i++;
        }
        System.out.println("Result of " + num1_os + " Raised to power of " + num2_os + " is " + result_os);
        /*


        Write a program that reads a set of integers, and then prints the sum of
        the even and odd integers    int=13579   int=2468
         */
        System.out.print("set of integers but a number ");

        int sums_of_evens = 0;
        int sums_of_odd = 0;
        for (int j = 1; j <= 10; j++) {
            int nums_1 = input.nextInt();
            if (nums_1 % 2 == 0) {
                sums_of_evens = sums_of_evens + nums_1;
            } else {
                sums_of_odd = sums_of_odd + nums_1;
            }
            System.out.println("sums_of_evens : " + sums_of_evens);
            System.out.println("sums_of_odd : " + sums_of_odd);


        }


        /*
        Write a program that prompts the user to input a positive integer. It
        should then output a message indicating whether the number is a prime
        number
         */


        // prime number is a number dived it self and 1
        System.out.println(" Enter a prime number only");
        int prime = input.nextInt();

        for (int j = 0; j <= 10; j++) {

            if (prime % 1 == 0 && prime % prime == 0 && prime >= 2) {
                System.out.println("this is A Prime number " + prime);
                break;
            } else {
                System.out.println("This is not A prime");
                break;
            }


        }


        /*
        use a for loop to print headings for four weeks (Weeks 1 - 4). Then use
        another for loop to print the days (Days 1 -7) for each week.
        Expected Output:
         */

        System.out.println(" Four weeks   ");


        for (int j = 1; j <= 4; j++) {
            System.out.println("Week " + j);


            for (int k = 1; k <= 7; k++) {
                System.out.println("Day" + k);
            }

        }


        /*
        Write a program thats check if the word is a palindrome or not. hint: A
        string is said to be a palindrome if it is the same if we start reading it from
        left to right or right to left.
         */
        System.out.println("Enter a String");
        input.nextLine();
        String sense=input.nextLine();
        String input_of_user =sense; //apple
        str.append(sense);
        StringBuilder reversed_one =str.reverse(); // apple - elppa
          StringBuilder origin =reversed_one; // apple


        while(!sense.isEmpty()) {


            if (input_of_user.equalsIgnoreCase(str.toString())) {
                System.out.print(sense+" is a palindrome");
                break;
            }
            else{
                System.out.println("Try another word");
                break;
            }

        }



    }

    }



