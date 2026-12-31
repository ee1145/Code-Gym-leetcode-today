/*
Algorithm: 贪心，用 [leftMin, leftMax] 记录"没配对的 ( 可能有几个"的范围，* 让范围变宽

Example: s = "(*))"

    (   *   )   )
    ↑   ↑
       可以是 ( / ) / 空

Step 1. leftMin = 0, leftMax = 0

Step 2. 逐个字符更新范围；leftMax < 0 → false；leftMin < 0 → 改回 0
        | 字符 | leftMin | leftMax | 说明               |
        |------|---------|---------|--------------------|
        | (    | 1       | 1       |                    |
        | *    | 0       | 2       | 范围变宽           |
        | )    | -1→0    | 1       | leftMin 改回 0     |
        | )    | -1→0    | 0       | leftMin 改回 0     |

Step 3. 最后 leftMin == 0 → true
        边界："())" → 第 3 个字符时 leftMax = -1 → false
*/
class Solution {
    public boolean checkValidString(String s) {
        int leftMin = 0;
        int leftMax = 0;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (c == '(') {
                leftMin++;
                leftMax++;
            } else if (c == ')') {
                leftMin--;
                leftMax--;
            } else {
                leftMin--;
                leftMax++;
            }

            if (leftMax < 0) {
                return false;
            }
            if (leftMin < 0) {
                leftMin = 0;
            }
        }

        return leftMin == 0;
    }
}