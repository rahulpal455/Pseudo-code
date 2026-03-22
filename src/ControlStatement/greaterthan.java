package ControlStatement;

import java.util.Scanner;

public class greaterthan {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.println("Enter a number");
        n=sc.nextInt();
        if (n >= 5) {
            System.out.println("Number is greater than or equal to 5");
        } else {
            System.out.println("Number is less than 5");
        }
        }
    }

/*  Pseudo Code


DECLARE n : INTEGER
READ n
IF n >= 5 THEN
PRINT "Number is greater than or equal to 5"
ELSE
PRINT "Number is less than 5"
END IF

 */