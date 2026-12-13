package CF.PerfectSandwiches;

import java.util.Scanner;
// 2276A
class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        while (n-- > 0) {
            int a = in.nextInt();
            int b = in.nextInt();
            if (a <= b)
                System.out.println(-1);
            else
                System.out.println(Math.min(b, a - b));
        }
        in.close();
    }
}
