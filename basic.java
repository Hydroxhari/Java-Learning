public class basic {
    public static void main(String[] args) {
        String name = "Alice";
        int age = 12;

        System.out.println("Name: " + name+" Age: " + age);

        String n2m = "123";
        int n2 = Integer.parseInt(n2m);
        System.out.println("Converted number: " + n2);

        double decimalNumber = 45.67;
        int intNumber = (int) decimalNumber;
        intNumber = intNumber + 10;
        System.out.println("Converted integer: " + intNumber);



    }
}