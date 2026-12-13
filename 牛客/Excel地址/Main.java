package 牛客.Excel地址;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        StringBuilder ans = new StringBuilder();
        while (n > 0) {
            ans.append((char) ('A' + ((--n) % 26)));
            n /= 26;
        }
        System.out.println(ans.reverse());
        in.close();
    }
}
