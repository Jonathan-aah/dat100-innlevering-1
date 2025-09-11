import java.util.Scanner;
public class O3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Oppgi heltall: ");
        int n = in.nextInt();

        int x = 1;
        for (int i = 2; i <= n; i++) {
            x *= i;
        }

        System.out.println(x);
    }
}