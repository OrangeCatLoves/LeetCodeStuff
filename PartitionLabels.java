class Solution {
    public List<Integer> partitionLabels(String s) {
        int[] lastIndex = new int[26];
        for (int i = 0; i < s.length(); i++) {
            lastIndex[s.charAt(i) - 'a'] = i;
        }

        List<Integer> ans = new ArrayList<>();
        int start = 0;
        int end = 0;

        for (int i = 0; i < s.length(); i++) {
            end = Math.max(end, lastIndex[s.charAt(i) - 'a']);

            if (i == end) {
                ans.add(end - start + 1);
                start = i + 1;
            }
        }

        return ans;
    }
}

// class Solution {
//     public List<Integer> partitionLabels(String s) {
//         /*
//         Build a hashmap containing the key as the alphabet and the value as a pair of integers indicating
//         the first index appearance and last appearance of this alphabet. Analyse the first character and then do a scan of that character rightwards until we reach the last character. If we encounter another alphabet that has a last character that exceeds the one we last took a snapshot of, we extend our window this last character position
//         */
//         int len = s.length();
//         List<Integer> ans = new ArrayList<>();
//         // Although it seems like O(n) but actually it's not - at max there's 26 entries because 26 alphabets so it's
//         // Technically still O(1) space complexity
//         Map<Character,Integer[]> stringIndex = new HashMap<>();
//         for (int i = 0; i < len; i++) { // Populate the hashmap with the first seen and last seen indexes for the characters
//             if (!stringIndex.containsKey(s.charAt(i))) {
//                 stringIndex.put(s.charAt(i), new Integer[] {i,i});
//             } else if (stringIndex.containsKey(s.charAt(i))) {
//                 stringIndex.put(s.charAt(i), new Integer[] {stringIndex.get(s.charAt(i))[0],i});
//             }
//         }
//         int lastWindowIndex = 0;
//         char currChar = ' ';
//         Integer currLastSeenIndex = 0;
//         int index = 0;
//         int lastCheckpointedIndex = 0; //  To keep track of the last index where I last partitioned 
//         int lengthToCut = 0;
//         while (true) {
//             if (index == len) {
//                 break;
//             }
//             currChar = s.charAt(index);
//             currLastSeenIndex = stringIndex.get(currChar)[1];
//             if (currLastSeenIndex > lastWindowIndex) {
//                 lastWindowIndex = currLastSeenIndex;
//                 if (index == lastWindowIndex) {
//                     ans.add(index - lengthToCut + 1);
//                     System.out.println(lengthToCut);
//                     lengthToCut += index - lastCheckpointedIndex + 1;
//                     lastCheckpointedIndex = index + 1;
//                 }
//                 index++;
//             } else {
//                 if (index == lastWindowIndex) {
//                     ans.add(index - lengthToCut + 1);
//                     System.out.println(lengthToCut);
//                     lengthToCut += index - lastCheckpointedIndex + 1;
//                     lastCheckpointedIndex = index + 1;
//                 }
//                 index++;
//             }
//         }
//         return ans;
//     }
// }
