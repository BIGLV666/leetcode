package luogu.LongestRegularBracketSequence;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String s = in.next();
        in.close();
        Deque<Character> dq = new ArrayDeque<>();
        int ans = 0;
        int max = 1;
        int tmp = 0;
        for (char c : s.toCharArray()) {
            if (c == ')') {
                if (dq.isEmpty()) {
                    tmp = 0;
                } else {
                    dq.poll();
                    tmp += 2;
                }

            } else {
                if (dq.isEmpty()) {
                    tmp = 0;
                }
                dq.addLast('(');
            }
            if (tmp > ans) {
                ans = tmp;
                max = 1;
            } else if (tmp == ans && tmp != 0) {
                max++;
            }
        }
        System.out.println(ans + " " + max);
    }
}
