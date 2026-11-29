class Solution {

    // Compare both frequency arrays
    static boolean compareFreq(int count1[], int count2[]) {

        for (int i = 0; i < 26; i++) {

            if (count1[i] != count2[i]) {
                return false;
            }
        }

        return true;
    }
    public boolean checkInclusion(String s1, String s2) {

        if (s1.length() > s2.length()) {
            return false;
        }

        // Frequency array for s1
        int count1[] = new int[26];

        for (int i = 0; i < s1.length(); i++) {

            char ch = s1.charAt(i);

            int index = ch - 'a';

            count1[index]++;
        }

        // Sliding window size
        int windowLength = s1.length();

        // Frequency array for s2
        int count2[] = new int[26];

        // First window frequency table
        for (int i = 0; i < windowLength; i++) {

            char ch = s2.charAt(i);

            int index = ch - 'a';

            count2[index]++;
        }

        // Compare first window
        if (compareFreq(count1, count2)) {
            return true;
        }

        else {

            // Both frequency tables are not matching
            // Process remaining windows

            int i = windowLength;

            while (i < s2.length()) {

                // New character ko frequency table mein add karo
                char newChar = s2.charAt(i);

                int newCharIndex = newChar - 'a';

                count2[newCharIndex]++;

                // Old character ko frequency table se remove karo
                int oldCharIndex = i - windowLength;

                char oldChar = s2.charAt(oldCharIndex);

                int freqTabIndexOfOldChar = oldChar - 'a';

                count2[freqTabIndexOfOldChar]--;

                // Updated frequency tables compare karo
                if (compareFreq(count1, count2) == true) {
                    return true;
                }

                // Move to next window
                i++;
            }
        }

        return false;
    }
}
