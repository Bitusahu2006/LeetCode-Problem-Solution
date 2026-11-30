class Solution {
    public int compress(char[] chars) {
        int readIndex = 0;
        int writeIndex = 0;

        while(chars.length > readIndex){
            char currChar=chars[readIndex];
            int count = 0;

            // count duplocate Character 
            while(chars.length > readIndex && currChar == chars[readIndex]){
                readIndex++;
                count++;
            }
            // character and count both are availavle in below
            chars[writeIndex] = currChar;
            writeIndex++;

            if(count > 1){
                String countStr=String.valueOf(count);
                for(char digit : countStr.toCharArray()){
                    chars[writeIndex]=digit;
                    writeIndex++;
                }
            }
        }
        return writeIndex;
    }
}