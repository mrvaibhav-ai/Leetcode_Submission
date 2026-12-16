class Solution {
    public int maxRepeating(String sequence, String words) {
        int count = 0;
        char[] seq = sequence.toCharArray(); 
        char[] word = words.toCharArray();
        int maxCount = 0;
        
        for(int i = 0; i <= seq.length - word.length; i++){
            int ind = i;
            while(ind <= seq.length - word.length){
                ind = match(word, seq, ind);
                if(ind == -1) break;
                count++;
            }
            maxCount = Math.max(count, maxCount);
            count = 0;
        }
        return maxCount;
    }

    public int match(char[] word, char[] seq, int startIndex){
        int i;
        for(i = 0; i < word.length; i++){
            if(word[i] == seq[startIndex + i]) continue;
            else return -1;
        }
        return i + startIndex;
    }
}