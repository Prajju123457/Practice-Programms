import java.util.Scanner;

class DecimalToHexadecimal {
    public static void main(String[] args) {
        System.out.println("Enter the decimal number:");
        getDecimalToHex();
    }

    static void getDecimalToHex() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); // Decimal input
        String hex = "";

        while (n != 0) {
            int rem = n % 16;
            if (rem < 10)
                hex = rem + hex;
            else
                hex = (char)(rem - 10 + 'A') + hex;
            n = n / 16;
        }

        System.out.println("Hexadecimal: " + hex);
    }
}
