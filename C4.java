import java.util.Scanner;

class C4 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Your Number : ");
        int num = sc.nextInt();

        int[] arr_R = { 1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1 };
        String[] arr_S = { "M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I" };

        for (int i = 0; i < arr_R.length; i++) {
            while (num >= arr_R[i]) {
                System.out.print(arr_S[i]);
                num -= arr_R[i];
            }
            if (num == 0) {
                System.out.println("\nI AM EXITING AT : " + (i + 1));
                break;
            }
        }

        sc.close();

    }
}