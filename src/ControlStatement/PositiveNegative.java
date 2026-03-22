package ControlStatement;

import java.util.Scanner;

public class PositiveNegative {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.println("Enter a number:");
        n=sc.nextInt();
        if (n>0){
            System.out.println("Postive number");
        } else if(n<0) {
            System.out.println("Negative number");
        } else {
            System.out.println("Zero number");
        }
    }
}
/*
DECLARE n : INTEGER


READ n

IF n > 0 THEN
PRINT "Positive Number"
ELSE IF n < 0 THEN
PRINT "Negative Number"
ELSE
PRINT "Zero"
END IF

 */