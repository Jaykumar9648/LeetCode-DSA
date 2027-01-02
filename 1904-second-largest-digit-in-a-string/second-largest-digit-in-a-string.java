class Solution {
    public boolean isValid(char ch) {
        if (ch == '0' || ch == '1' || ch == '2' || ch == '3' || ch == '4' || ch == '5' ||
                ch == '6' || ch == '7' || ch == '8' || ch == '9') {
            return true;
        }
        return false;
    }

    public int secondHighest(String s) {
        int largest = -1;
        int secondLargest = -1;
        for (char ch : s.toCharArray()) {

            if (isValid(ch)) {
                int digit = ch - '0';
                if (digit > largest) {
                    secondLargest = largest;
                    largest = digit;
                }
                if (digit < largest && digit > secondLargest) {
                    secondLargest = digit;
                }
            }

        }
        return secondLargest;
    }
}