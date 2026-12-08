
class Solution {
    public boolean hasGroupsSizeX(int[] deck) {
        int[] freq = new int[10000];

        for (int num : deck) {
            freq[num]++;
        }

        int gcd = 0;

        for (int count : freq) {
            if (count > 0) {
                gcd = findGCD(gcd, count);
            }
        }

        return gcd >= 2;
    }

    private int findGCD(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}
