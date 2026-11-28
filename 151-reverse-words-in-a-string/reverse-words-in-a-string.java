
class Solution {
    public String reverseWords(String s) {

        StringBuilder ans = new StringBuilder();

        int endIdx = s.length() - 1;

        while (endIdx >= 0) {

            // Skip extra spaces
            while (endIdx >= 0 && s.charAt(endIdx) == ' ') {
                endIdx--;
            }

            if (endIdx < 0) {
                break;
            }

            int RealElement = endIdx;

            // Find beginning of word
            while (RealElement >= 0 && s.charAt(RealElement) != ' ') {
                RealElement--;
            }

            // Append word
            ans.append(s.substring(RealElement + 1, endIdx + 1));

            // Skip spaces
            while (RealElement >= 0 && s.charAt(RealElement) == ' ') {
                RealElement--;
            }

            if (RealElement >= 0) {
                ans.append(' ');
            }

            endIdx = RealElement;
        }

        return ans.toString();
    }
}
