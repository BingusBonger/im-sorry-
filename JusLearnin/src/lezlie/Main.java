package lezlie;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        /* this some random ass note */
        int Aura = -100;
        System.out.println("your aura is " + Aura);

        Scanner scanner = new Scanner(System.in);
        int number = scanner.nextInt(); // MUST BE NUMBER
        System.out.println("you just typed " + number);

        String input = scanner.next();
        System.out.println("you just typed (String): " + input);

        int a = 100;
        int b = 200;

        int sum = a + b;
        System.out.println("Sum: " + sum);

        int sub = a - b;
        System.out.println("Subtraction: " + sub);

        int multi = a * b;
        System.out.println("Multiplication: " + multi);

        int division = b / a;
        System.out.println("Devision: " + division);

        // REMAINDER (modulo)
        int remainder = 100 % 2;
        System.out.println("Remaining from 100 / 2: " + remainder); // because 100 divided by 2 has no leftovers!

        // not that bad! don't stress!
        System.out.println("Absolute: " + Math.abs(-100)); // number without the thing at beginning

        System.out.println("Ceiling: " + Math.ceil(1.23)); // round up
        System.out.println("Round: " + Math.round(1.23)); // rounding
        System.out.println("Floor: " + Math.floor(1.23)); // rounding down

        System.out.println("Minimum: " + Math.min(10, 200));
        System.out.println("Maximum: " + Math.min(37, 750));

        // booleans are true (1) or false (0)
        boolean goodGirl = true;
        boolean sleeping = false;
        System.out.println("Is my wife a good girl? " + goodGirl);
        System.out.println("Is my wife a sleeping? " + sleeping);

        // comparisons (< <= >= > == !=[do not equals])

        int Based = 420;
        int Score = 69;
        boolean isBased = Score >= Based;
        System.out.println("are you based? " + isBased);

        // Logic (and or not)

        // OR
        // a | b | c
        // 0 | 0 | 0
        // 1 | 0 | 1
        // 0 | 1 | 1
        // 1 | 1 | 1

        // AND
        // a | b | c
        // 0 | 0 | 0
        // 1 | 0 | 0
        // 0 | 1 | 0
        // 1 | 1 | 1

        // NOT
        // a | !a
        // 0 | 1
        // 1 | 0


        boolean isBased1 = true;
        boolean notBRotted = true;
        boolean isMe = isBased1 && notBRotted; // TRUE IF BOTH ARE TRUE!

        Scanner scanner2 = new Scanner(System.in);
        System.out.println("what is your age?");
        int age = scanner.nextInt();
        System.out.println("do you know what 6 7 means? (answer true or false ONLY)");
        boolean sixseven = scanner.nextBoolean();

        int overage = 18;

        boolean isOK = age >= overage || !sixseven;
        System.out.println("are you okay? " + isOK);









    }
}