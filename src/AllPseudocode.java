public class AllPseudocode {
    public static void main(String[] args) {


        // Greather than and less than number
//        DECLARE X: Integer
//                READ X
//                        IF X>=5 THAN
//            PRINT "x is greather than or equal to 5 "
//            ELSE
//               PRINT  "x is less than 5"
//            END IF
//        int x =5;
//        if (x>=5){
//            System.out.println("x is greather than or equal to 5 ");
//        } else {
//            System.out.println("x is less than 5");
//        }
     // -----------------------------------------------------------------------------//

//        POSITIVE / NEGATIVE
//                DECLARE NUM: Integer
//                READ NUM
//                        IF NUM >=0 THEN
//            PRINT "POSITIVE "
//                     ELSE
//                             PRINT"NEGATIVE"
//            END IF
//        int num =-10;
//        if (num>0){
//            System.out.println("positive");
//        } else if (num<0){
//            System.out.println("negative");
//        } else {
//            System.out.println("zero");
//        }

        //---------------------------------------------------------------------------//
//        START
//
//        DECLARE cn, cd, pm, dbms, ml : INTEGER
//        DECLARE per : REAL
//
//        READ cn, cd, pm, dbms, ml
//
//        SET per = (cn + cd + pm + dbms + ml) / 5
//
//        PRINT per
//
//        IF per >= 90 THEN
//        PRINT "Grade A"
//        ELSE IF per >= 80 THEN
//        PRINT "Grade B"
//        ELSE IF per >= 70 THEN
//        PRINT "Grade C"
//        ELSE IF per >= 40 THEN
//        PRINT "Grade D"
//        ELSE
//        PRINT "Fail"
//        END IF
//
//        END

//        int ch = 80, cd= 87, pm=65, dbms=54, m1=98;
//        int total = ch+cd+pm+dbms+m1;
//        double percentage = total/5.0;
//        System.out.println("percentage:" + percentage);
//        if (percentage<=90){
//            System.out.println("Grade A+");
//        } else if(percentage<=80) {
//            System.out.println("Grade A");
//        } else if(percentage<=70){
//            System.out.println("Greade B");
//        } else if(percentage<=60){
//            System.out.println("Greade c");
//        } else {
//            System.out.println("fail");
//        }
        //==========================================================================================

//        DECLARE a, b, c : INTEGER
//
//        READ a, b, c
//
//        IF a > b AND a > c THEN
//        PRINT a
//        ELSE IF b > a AND b > c THEN
//        PRINT b
//        ELSE
//        PRINT c
//        END IF
//
//                Scanner sc = new Scanner(System.in);
//
//                int a = sc.nextInt();
//                int b = sc.nextInt();
//                int c = sc.nextInt();
//
//                if (a > b && a > c) {
//                    System.out.println(a);
//                } else if (b > a && b > c) {
//                    System.out.println(b);
//                } else {
//                    System.out.println(c);
//                }
//            }
//        }
        //===========================================================================

//        check leap year
//        DECLARE year : INTEGER
//
//        READ year
//
//        IF year MOD 4 = 0 THEN
//        PRINT "Leap Year"
//        ELSE
//        PRINT "Not Leap Year"
//        END IF
//
//        Scanner sc = new Scanner(System.in);
//
//        int year = sc.nextInt();
//
//        if (year % 4 == 0) {
//            System.out.println("Leap Year");
//        } else {
//            System.out.println("Not Leap Year");
//        }
// ===========================================================================

//        Factorial
//        DECLARE n, fact : INTEGER
//
//        SET fact := 1
//        READ n
//
//        FOR i = 1 TO n
//        fact := fact * i
//        END FOR
//
//        PRINT fact
//        Scanner sc = new Scanner(System.in);
//
//        int n = sc.nextInt();
//        int fact = 1;
//
//        for (int i = 1; i <= n; i++) {
//            fact = fact * i;
//        }
//
//        System.out.println(fact);
//=====================================================

//        sum of digit
//        DECLARE n, sum, digit : INTEGER
//
//        SET sum := 0
//        READ n
//
//        WHILE n > 0
//        digit := n MOD 10
//        sum := sum + digit
//        n := n / 10
//        END WHILE
//
//        PRINT sum
//        Scanner sc = new Scanner(System.in);
//
//        int n = sc.nextInt();
//        int sum = 0;
//
//        while (n > 0) {
//            int digit = n % 10;
//            sum = sum + digit;
//            n = n / 10;
//        }
//
//        System.out.println(sum);
//    }
        //====================================================
//        Reverse a number
//        DECLARE n, rev, digit : INTEGER
//
//        SET rev := 0
//        READ n
//
//        WHILE n > 0
//        digit := n MOD 10
//        rev := rev * 10 + digit
//        n := n / 10
//        END WHILE
//
//        PRINT rev
//        Scanner sc = new Scanner(System.in);
//
//        int n = sc.nextInt();
//        int rev = 0;
//
//        while (n > 0) {
//            int digit = n % 10;
//            rev = rev * 10 + digit;
//            n = n / 10;
//        }
//
//        System.out.println(rev);
//    }
        //==================================================================

//        calculator
//        DECLARE a, b : INTEGER
//        DECLARE op : CHARACTER
//
//        READ a, b
//        READ op
//
//        SWITCH op
//        CASE '+':
//        PRINT a + b
//        CASE '-':
//        PRINT a - b
//        CASE '*':
//        PRINT a * b
//        CASE '/':
//        PRINT a / b
//        END SWITCH
//        Scanner sc = new Scanner(System.in);
//
//        int a = sc.nextInt();
//        int b = sc.nextInt();
//        char op = sc.next().charAt(0);
//
//        switch (op) {
//            case '+':
//                System.out.println(a + b);
//                break;
//            case '-':
//                System.out.println(a - b);
//                break;
//            case '*':
//                System.out.println(a * b);
//                break;
//            case '/':
//                System.out.println(a / b);
//                break;
//            default:
//                System.out.println("Invalid");
//        }
//=====================================================================
//        Count Digits in Number
//        DECLARE n, count : INTEGER
//
//        SET count := 0
//        READ n
//
//        WHILE n > 0
//        n := n / 10
//        count := count + 1
//        END WHILE
//
//        PRINT count
//        Scanner sc = new Scanner(System.in);
//
//        int n = sc.nextInt();
//        int count = 0;
//
//        while (n > 0) {
//            n = n / 10;
//            count++;
//        }
//
//        System.out.println(count);
//    }
        //====================================================
//        Check Palindrome Number
//        DECLARE n, temp, rev, digit : INTEGER
//
//        SET rev := 0
//        READ n
//        SET temp := n
//
//        WHILE n > 0
//        digit := n MOD 10
//        rev := rev * 10 + digit
//        n := n / 10
//        END WHILE
//
//        IF rev = temp THEN
//        PRINT "Palindrome"
//        ELSE
//        PRINT "Not Palindrome"
//        END IF
//        Scanner sc = new Scanner(System.in);
//
//        int n = sc.nextInt();
//        int temp = n;
//        int rev = 0;
//
//        while (n > 0) {
//            int digit = n % 10;
//            rev = rev * 10 + digit;
//            n = n / 10;
//        }
//
//        if (rev == temp) {
//            System.out.println("Palindrome");
//        } else {
//            System.out.println("Not Palindrome");
//        }
        //================================================================
//        Check Prime Number
//        DECLARE n, i, count : INTEGER
//
//        SET count := 0
//        READ n
//
//        FOR i = 1 TO n
//        IF n MOD i = 0 THEN
//        count := count + 1
//        END IF
//        END FOR
//
//        IF count = 2 THEN
//        PRINT "Prime"
//        ELSE
//        PRINT "Not Prime"
//        END IF
//        Scanner sc = new Scanner(System.in);
//
//        int n = sc.nextInt();
//        int count = 0;
//
//        for (int i = 1; i <= n; i++) {
//            if (n % i == 0) {
//                count++;
//            }
//        }
//
//        if (count == 2) {
//            System.out.println("Prime");
//        } else {
//            System.out.println("Not Prime");
//        }
        //======================================================================
//        Fibonacci Series
//        DECLARE n, a, b, c : INTEGER
//
//        SET a := 0
//        SET b := 1
//
//        READ n
//
//        PRINT a, b
//
//        FOR i = 3 TO n
//        c := a + b
//        PRINT c
//        a := b
//        b := c
//        END FOR
//        Scanner sc = new Scanner(System.in);
//
//        int n = sc.nextInt();
//        int a = 0, b = 1;
//
//        System.out.print(a + " " + b + " ");
//
//        for (int i = 3; i <= n; i++) {
//            int c = a + b;
//            System.out.print(c + " ");
//            a = b;
//            b = c;
//        }
        //=========================================================================
//        Multiplication Table
//        DECLARE n : INTEGER
//
//        READ n
//
//        FOR i = 1 TO 10
//        PRINT n * i
//        END FOR
//        Scanner sc = new Scanner(System.in);
//
//        int n = sc.nextInt();
//
//        for (int i = 1; i <= 10; i++) {
//            System.out.println(n * i);
//        }
    }

}
