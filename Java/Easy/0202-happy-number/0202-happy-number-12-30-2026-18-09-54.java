/*
Algorithm: HashSet 判环，反复求"各位平方和"，碰到 1 返回 true，碰到见过的数返回 false

Example: n = 19

    19 → 82 → 68 → 100 → 1 ✓

Step 1. 准备 set 记录见过的数
        seen = {}

Step 2. n 不是 1 就一直算：见过就返回 false，没见过就记下来、算下一个
        | n   | 见过？ | seen 之后          | 下一个 |
        |-----|-------|-------------------|--------|
        | 19  | 否     | {19}              | 82     |
        | 82  | 否     | {19,82}           | 68     |
        | 68  | 否     | {19,82,68}        | 100    |
        | 100 | 否     | {19,82,68,100}    | 1      |

Step 3. n == 1，跳出循环，返回 true
        边界：n = 2 → 2,4,16,37,58,89,145,42,20,4 → 4 见过 → false
*/
class Solution {
    public boolean isHappy(int n) {
        Set<Integer> seen = new HashSet<>();

        while (n != 1) {
            if (seen.contains(n)) {
                return false;
            }
            seen.add(n);
            n = getNext(n);
        }

        return true;
    }

    private int getNext(int n) {
        int sum = 0;
        while (n > 0) {
            int digit = n % 10;
            sum += digit * digit;
            n = n / 10;
        }
        return sum;
    }
}