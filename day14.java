import java.io.*;
 import java.util.*;
 class Solution {
    
    private static int atMostK(String s, int k) {
        int n = s.length();
        int[] freq = new int[26];
        int distinct = 0;
        int left = 0;
        int count = 0;

        for (int right = 0; right < n; right++) {
            if (freq[s.charAt(right) - 'a']++ == 0) {
                distinct++;
            }

            while (distinct > k) {
                if (--freq[s.charAt(left) - 'a'] == 0) {
                    distinct--;
                }
                left++;
            }

            count += right - left + 1;
        }

        return count;
    }

    
    public static int substrCountExactlyK(String s, int k) {
        if (k == 0) return 0;
        return atMostK(s, k) - atMostK(s, k - 1);
    }

   
    public static void main(String[] args) {
        String s = "pqpqs";
        int k = 2;
        System.out.println(substrCountExactlyK(s, k));  
    }
}
