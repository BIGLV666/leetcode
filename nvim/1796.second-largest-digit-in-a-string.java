package nvim;
// @leet imports start
import java.math.*;
import java.util.*;
// @leet imports end

// @leet start
class Solution {
    public int secondHighest(String s) {
        int[] digits = s.chars().filter(Character::isDigit).distinct().sorted().toArray();
        if (digits.length < 2)
            return -1;
        return digits[digits.length - 2] - '0';
    }
}
// @leet end
