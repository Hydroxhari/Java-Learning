import java.util.Scanner;

public class trail {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        sc.nextLine(); // Consume the newline character

        System.out.print("Enter your full name: ");
        String name = sc.nextLine();

        System.out.printf("Hi %s, you are %d years old!\n", name, age);
        System.out.println("The first letter of your name is: " + name.charAt(0));
        System.out.println("Your name has " + name.length() + " characters.");
        System.out.println("Your name in uppercase: " + name.toUpperCase());
        System.out.println("Your name in lowercase: " + name.toLowerCase());
        System.out.println("Your name without leading/trailing spaces: '" + name.trim() + "'");
        System.out.println("Your name starts with 'A': " + name.startsWith("A"));
        System.out.println("Your name ends with 'Z': " + name.endsWith("Z"));
        System.out.println("Your name contains 'John': " + name.contains("John"));
        System.out.println("Your name replaced 'a' with '@': " + name.replace('a', '@'));
        System.out.println("Your name substring (0 to 3): " + name.substring(0, Math.min(3, name.length())));
        System.out.println("First char at you name is " + name.charAt(0));
        System.out.println("Index of letter a is: "+ name.indexOf('a'));


        sc.close();
    }
}
