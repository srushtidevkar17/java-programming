public class Statement {
    public static void main(String[] args) {

        int age = 15;

        if (age > 18) {
            System.out.println("You are eligible to vote");
            }
        else {
            System.out.println("You are not eligible to vote");
            }
        }
}


public class EvenOdd {
    public static void main(String[] args) {

        int num = 10;

        if (num % 2 == 0) {
            System.out.println("Even Number");
        } else {
            System.out.println("Odd Number");
        }
    }
}


public class Marks {
    public static void main(String[] args) {

        int marks = 75;

        if (marks >= 90) {
            System.out.println("A Grade");
        } else if (marks >= 75) {
            System.out.println("B Grade");
        } else if (marks >= 60) {
            System.out.println("C Grade");
        } else if (marks >= 35) {
            System.out.println("Pass");
        } else {
            System.out.println("Fail");
        }
    }
}