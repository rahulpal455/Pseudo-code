package ControlStatement;

import java.util.Scanner;

public class EvenOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int n = sc.nextInt();
        if (n%2==0){
            System.out.println("Even number");
        } else {
            System.out.println("Odd number");
        }
    }
}
   /*
   Pseudo code
DECLARE n : INTEGER
READ n
IF n MOD 2 = 0 THEN
PRINT "Even"
ELSE
PRINT "Odd"
END IF


    */