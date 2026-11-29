class Solution {
    static boolean containFreq(int []count1, int []count2){
        for(int i=0; i<26; i++){
            if(count1[i]!= count2[i]){
                return false;
            }
        }
        return true;
    }
    
    public boolean checkInclusion(String s1, String s2) {
        if(s1.length()> s2.length()){
            return false;
        }

        // for s1 -> count frequency
        int count1[] = new int[26];

        for(int i=0; i<s1.length(); i++){
            char ch=s1.charAt(i);
            int index=ch - 'a';
            count1[index]++;
        }

        int windowSize=s1.length();

        //for s2 -> count frequency 
        int [] count2=new int[26];
        for(int i=0; i<windowSize; i++){
            char ch=s2.charAt(i);
            int index=ch-'a';
            count2[index]++;
        }
        if(containFreq(count1, count2)){
            return true;
        }else{

            int i=windowSize;

            while(i<s2.length()){
                // New character ko frequency table mein add karo
                char newChar = s2.charAt(i);
                int index=newChar - 'a';
                count2[index]++;

                // Old character ko frequency table se remove karo

                int oldCharIndex= i - windowSize;
                char oldChar = s2.charAt(oldCharIndex);
                int freqTabIndexOfOldChar = oldChar - 'a';
                count2[freqTabIndexOfOldChar]--;

                if(containFreq(count1, count2)== true){
                    return true;
                }

                i++;

            }

        }
        return false;
    }


       
}
