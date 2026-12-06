class Solution {
    public List<String> fullJustify(String[] words, int maxWidth) {
        int len = words.length;
        List<String> ans = new ArrayList<>();
        int currLen = 0;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < len; i++) {
            String currWord = words[i];
            int currWordLen = currWord.length();
            if (currLen == 0) { // This is the starting word in the line
                if (currWordLen > maxWidth) {
                    continue;
                } else if (currWordLen + 1 <= maxWidth) {
                    sb.append(currWord).append(" ");
                    currLen = currLen + currWordLen + 1;
                } else if (currWordLen == maxWidth) {
                    ans.add(currWord);
                    currLen = 0;
                    if (i == len - 1) {
                        break;
                    }
                }
            } else if (currLen + currWordLen + 1 <= maxWidth) { // I can add another word, and potentially another
                sb.append(currWord + " ");
                currLen = currLen + currWordLen + 1;
            } else if (currLen + currWordLen == maxWidth) { // I can add 1 last word before moving to next line 
                sb.append(currWord);
                ans.add(sb.toString());
                sb.setLength(0);
                currLen = 0;
                if (i == len - 1) {
                    break;
                }
            } else if (currLen + currWordLen > maxWidth) { // I can't add anymore words, start padding
                i--;
                int remainingSpace = 0;
                boolean retrack = false;
                for (int j = currLen - 1; j >= 0; j--) { // I need to retrack my currLen to the last alphabet.
                    if (sb.charAt(j) == ' ') {
                        currLen--;
                    } else if (sb.charAt(j) != ' ') {
                        break;
                    }
                }
                sb.delete(currLen, sb.length());
                remainingSpace = maxWidth - currLen;
                boolean finalGap = true;
                int gap = 0;
                int lastStartingSpaceIndex = 0;
                for (int j = 0; j < currLen; j++) {
                    if (sb.charAt(j) == ' ') {
                        gap++;
                        finalGap = true;
                        lastStartingSpaceIndex = j;
                    } else if (sb.charAt(j) != ' ') {
                        finalGap = false;
                    }
                }
                if (finalGap) {
                    gap--;
                    sb.delete(lastStartingSpaceIndex, currLen);
                    currLen = currLen - lastStartingSpaceIndex + 1;
                }
                if (gap == 0) { // padding is done separately
                    sb.append(" ".repeat(remainingSpace));
                    ans.add(sb.toString());
                    currLen = 0;
                    sb.setLength(0);
                    continue;
                }
                int distributedSpace = remainingSpace / gap;
                int additionalSpace = remainingSpace % gap;
                // System.out.println("gaps: " + gap);
                // System.out.println("dist space: " + distributedSpace);
                // System.out.println("additional space: " + additionalSpace);
                for (int j = 0; j < currLen; j++) {
                    if (sb.charAt(j) == ' ' && additionalSpace == 0) {
                        sb.insert(j, " ".repeat(distributedSpace));
                        currLen += distributedSpace;
                        j += distributedSpace;
                    } else if (sb.charAt(j) == ' ' && additionalSpace > 0) {
                        sb.insert(j, " ".repeat(distributedSpace + 1));
                        additionalSpace--;
                        currLen += distributedSpace + 1;
                        j += distributedSpace + 1;
                    }
                }
                ans.add(sb.toString());
                currLen = 0;
                sb.setLength(0);
            }

            if (i == len - 1) {
                int remainingSpace = 0;
                remainingSpace = maxWidth - currLen;
                sb.append(" ".repeat(remainingSpace));
                ans.add(sb.toString());
            }

        }
        return ans;
    }
}
