
class Solution {
    public String removeOccurrences(String s, String part) {

        while (s.contains(part)) {

            // Find first occurrence
            int index = s.indexOf(part);

            // Remove the occurrence
            s = s.substring(0, index) + s.substring(index + part.length());
        }

        return s;
    }
}
