package luogu.字符串的展开;

import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int p1 = in.nextInt();
        int p2 = in.nextInt();
        int p3 = in.nextInt();

        String s = in.next();
        in.close();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '-') {
                int start = i - 1;
                int end = i + 1;
                if (start < 0 || end >= s.length())
                    sb.append(s.charAt(i));
                else {
                    sb.append(get(s.charAt(start), s.charAt(end), p1, p2, p3));
                }
            } else {
                sb.append(s.charAt(i));
            }
        }
        System.out.print(sb);
    }

    private static StringBuilder get(int start, int end, int p1, int p2, int p3) {
        StringBuilder sb = new StringBuilder();
        if (p1 == 3) {
            for (int i = start + 1; i < end; i++) {
                for (int p = 0; p < p2; p++) sb.append("*");
            }
            return sb;
        } else {
            for (int i = start + 1; i < end; i++) {
                for (int p = 0; p < p2; p++) sb.append(i);
            }
        }

        return p3 == 1 ? sb : sb.reverse();
    }

    private static StringBuilder get(char start, char end, int p1, int p2, int p3) {
        if (start >= end)
            return new StringBuilder("-");
        else if (start == '-' || end == '-')
            return new StringBuilder("-");
        else if (Character.isDigit(start) && Character.isDigit(end))
            return get(start - '0', end - '0', p1, p2, p3);
        else if ((Character.isDigit(start) && !Character.isDigit(end))
                || (!Character.isDigit(start) && Character.isDigit(end)))
            return new StringBuilder("-");
        else if (start == end)
            return new StringBuilder("-");
        StringBuilder ans = new StringBuilder();

        if (p1 == 3) {
            for (int i = start + 1; i < end; i++) {
                for (int p = 0; p < p2; p++) ans.append("*");
            }
            return ans;
        }

        for (int i = start + 1; i < end; i++) {
            for (int p = 0; p < p2; p++) ans.append(p1 == 1 ? (char) i : Character.toUpperCase((char) i));
        }

        return p3 == 1 ? ans : ans.reverse();
    }
}
