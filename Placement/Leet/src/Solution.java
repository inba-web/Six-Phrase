
class Solution {
    public int romanToInt(String s) {   
        int n = s.length();
        int result = 0;

        for (int i = n - 1; i >= 0; i--) {
            int cur = getValue(s.charAt(i));

            if (i < n - 1 && cur < getValue(s.charAt(i + 1))) {
                result -= cur;
            } else {
                result += cur;
            }
        }

        return result;
    }

    private int getValue(char ch) {
        switch (ch) {
            case 'I': return 1;
            case 'V': return 5;
            case 'X': return 10;
            case 'L': return 50;
            case 'C': return 100;
            case 'D': return 500;
            case 'M': return 1000;
            default: return 0;
        }
    }
        public static void main(String[] args) {
            String roman = "MCMXCIV";
            Solution rm = new Solution();
            System.out.println(rm.romanToInt(roman));
        }
    }