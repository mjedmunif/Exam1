import java.sql.Array;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
//       Q1 : Write a Java program that accept three numbers from the user and print the largest number .

        System.out.print("Enter a First Number :");
        int num1 = input.nextInt();
        System.out.print("Enter a Second Number :");
        int num2 = input.nextInt();
        System.out.print("Enter a Third Number :");
        int num3 = input.nextInt();

        if (num1 > num2 && num1 > num3){
            System.out.println("a large 1st number  :" + num1);
        } else if (num2 > num1 && num2 > num3) {
            System.out.println("a large 2nd number : " + num2);
        } else {
            System.out.println("a large 3rd number : " + num3);
        }


//        Q2 : Write a Java program that accept a String and a number from the user,then print the character in the given index .
//
        input.nextLine();
        System.out.println("Enter your name :");
          String userInfo = input.nextLine();
        System.out.println("enter number index :");
        int index = input.nextInt() - 1;
        System.out.println(userInfo.charAt(index ));

//        Write a program to enter the numbers till the user wants and at the end it should display the sum entered .
//
        int sum = 0;
        System.out.print("how many number you want's?");
        int result = input.nextInt();
        for (int i = 0 ; i < result ; i++){
            System.out.print("Enter a " + (i + 1 )+ ":");
           int userInput = input.nextInt();
           sum += userInput;
        }
        System.out.println(sum);
////
//        Write a Java program to find positive and negative numbers of a given array:

//        -  Original Array:
//      [10, -21 , 30, 31, -25]
//        -  Expected Output:
//        10  is a positive number
//        -21 is a negative number
//        30 is a positive number
//        31 is a positive number
//        -25 is a negative number

            int[]arr1 = {10 , -21 , 30 , 31 , 25};
            for (int i = 0 ; i < arr1.length ; i++){
                if (arr1[i] > 0){
                    System.out.println(arr1[i] + " is a positive number");
                }else {
                    System.out.println(arr1[i] + " is a negative number");
                }
            }

//        Write a Java program to find a shortest word of a given array:
//        - Original Array:
//        [“Tuwaiq”, “Bootcamp” , “Student”,”JAVA”]
//        - Expected Output:
//        JAVA

        String[]arr2 = {"Tuwaiq" , "bootcamp" , "Student" , "java"};

        for(String a : arr2){
            if (a.length() <= 4){
                System.out.println("a shortest word :" + a);
            }
        }



    }
}