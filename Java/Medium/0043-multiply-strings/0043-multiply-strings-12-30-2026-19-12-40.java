/*
Algorithm: 竖式乘法，num1[i] × num2[j] 的个位放到 pos[i+j+1]，进位加到 pos[i+j]

Example: num1 = "12", num2 = "34"

            1  2        i: 0  1
         ×  3  4        j: 0  1
         -------
    pos: [0][1][2][3]   长度 m+n = 4

Step 1. 准备长度 m+n 的数组
        pos = [0, 0, 0, 0]

Step 2. i、j 都从右往左，每一对相乘，个位放 i+j+1，进位加到 i+j
        | i | j | 乘积 | sum          | pos 之后      |
        |---|---|-----|--------------|---------------|
        | 1 | 1 | 8   | 8 + 0 = 8    | [0, 0, 0, 8]  |
        | 1 | 0 | 6   | 6 + 0 = 6    | [0, 0, 6, 8]  |
        | 0 | 1 | 4   | 4 + 6 = 10   | [0, 1, 0, 8]  |
        | 0 | 0 | 3   | 3 + 1 = 4    | [0, 4, 0, 8]  |

Step 3. 跳过开头的 0，拼成字符串 → "408"
        边界：有一个是 "0" → pos 全是 0 → 全跳过，返回 "0"
*/
class Solution {
    public String multiply(String num1, String num2) {
        int m = num1.length();
        int n = num2.length();
        int[] pos = new int[m + n];

        for (int i = m - 1; i >= 0; i--) {
            for (int j = n - 1; j >= 0; j--) {
                int d1 = num1.charAt(i) - '0';
                int d2 = num2.charAt(j) - '0';
                int mul = d1 * d2;

                int p1 = i + j;
                int p2 = i + j + 1;

                int sum = mul + pos[p2];
                pos[p2] = sum % 10;
                pos[p1] += sum / 10;
            }
        }

        StringBuilder sb = new StringBuilder();
        for (int digit : pos) {
            if (sb.length() == 0 && digit == 0) {
                continue;
            }
            sb.append(digit);
        }

        if (sb.length() == 0) {
            return "0";
        }
        return sb.toString();
    }
}