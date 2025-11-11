import java.util.Scanner;

public class fibonacci {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("== DERET FIBONACCI ==");
        System.out.print("Masukkan jumlah: ");
        int x = sc.nextInt();

        System.out.print("Deret: ");
        for (int i = 0; i < x; i++) {
            System.out.print(fibo(i) + (i < x - 1 ? ", " : ""));
        }
    }

    public static int fibo(int n) {
        if (n <= 1) {
            return n;
        } else {
            return fibo(n - 1) + fibo(n - 2);
        }
    }
}
