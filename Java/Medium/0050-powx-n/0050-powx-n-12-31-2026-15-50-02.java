/*
Algorithm: 快速幂（递归），x^n = 一半 × 一半（n 奇数再多乘一个 x）

Example: x = 2, n = 10

    2^10 = 2^5 × 2^5
    2^5  = 2^2 × 2^2 × 2
    2^2  = 2^1 × 2^1
    2^1  = 2^0 × 2^0 × 2
    2^0  = 1

Step 1. n 转成 long（防止 -n 溢出）
        N = 10

Step 2. 递归：n 为 0 返回 1；否则先算一半 half，再按奇偶组合
        | n  | half = pow(n/2) | 奇偶 | 返回              |
        |----|-----------------|------|-------------------|
        | 0  | -               | -    | 1                 |
        | 1  | 1               | 奇   | 1 × 1 × 2 = 2     |
        | 2  | 2               | 偶   | 2 × 2 = 4         |
        | 5  | 4               | 奇   | 4 × 4 × 2 = 32    |
        | 10 | 32              | 偶   | 32 × 32 = 1024    |

Step 3. n 是负数：先算 x 的正次方，最后再取倒数（只除一次，避免误差放大）
        边界：x = 2, n = -2 → 1 / 2^2 = 1 / 4 = 0.25
*/
class Solution {
    public double myPow(double x, int n) {
        long N = n;                       // 转成 long，防止 -n 溢出
        if (N < 0) {
            return 1 / fastPow(x, -N);    // 负数：先算正次方，最后取倒数
        }
        return fastPow(x, N);
    }

    private double fastPow(double x, long n) {
        // 1. 出口
        if (n == 0) {
            return 1.0;
        }

        // 2. 变小
        double half = fastPow(x, n / 2);

        // 3. 组合
        if (n % 2 == 0) {
            return half * half;
        } else {
            return half * half * x;
        }
    }
}