class Solution {
    public String replaceDigits(String s) {
        char charArr[] = s.toCharArray();
        for (int i = 0; i < charArr.length - 1; i += 2) {
            char currChar = charArr[i];
            int distance = charArr[i + 1] - '0';
            char nextChar = (char) (currChar + distance);
            charArr[i + 1] = nextChar;
        }
        return new String(charArr);
    }
}