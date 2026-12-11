class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        /*
        First build a hashmap where its key is the value in hand so hand[i] and the value of the key value pair
        will be its count in hand array. Iterate through the hand, for each hand[i], look at the left most consecutive value to locate the start of the window. 
        */
        int len = hand.length;
        if (len % groupSize != 0) {
            return false;
        }
        HashMap<Integer,Integer> counts = new HashMap<>();
        for (int i = 0; i < len; i++) { // Build the hashmap first
            if (!counts.containsKey(hand[i])) {
                counts.put(hand[i], 1);
            } else {
                counts.put(hand[i], counts.get(hand[i]) + 1);
            }
        }
        
        int windowCount = 0; // Window count tracker
        int smallestCardInWindow = 0; // Finds the smallest card in a stretch of consecutive cards first
        for (int i = 0; i < len; i++) {
            System.out.println("i: " + i);
            int currEle = hand[i];
            if (counts.get(currEle) == 0) {
                continue;
            }
            int j = 0;
            while (true) { // Find the first element in a window by scanning to the left
                if (counts.containsKey(currEle - j) && counts.get(currEle - j) > 0) {
                    smallestCardInWindow = currEle - j;
                    j++;
                } else {
                    break;
                }
            }
            int currCard = smallestCardInWindow;
            int index = 0; // Keeps increasing to scan forward from smallestCardInWindow
            while (true) { // Keep iterating forward in batches of groupSize to check if it's possible to arrange them in groups
                if (counts.containsKey(currCard + index) && counts.get(currCard + index) > 0) {
                    if (windowCount == groupSize) {
                        windowCount = 0;
                        j = 0;
                        int finalCard = 0;
                        while (true) { // Find the first element in a window by scanning to the left again
                            if (counts.containsKey(currCard + index - j) && counts.get(currCard + index - j) > 0) {
                                finalCard = currCard + index - j;
                                j++;
                            } else {
                                break;
                            }
                        }
                        currCard = finalCard;
                        index = 0;
                    } else if (windowCount < groupSize) {
                        counts.put(currCard + index, counts.get(currCard + index) - 1);
                        windowCount++;
                        index++;
                    }
                } else if (counts.containsKey(currCard + index) && counts.get(currCard + index) == 0 || !counts.containsKey(currCard + index)) {
                    if (windowCount < groupSize) {
                        return false;
                    } else if (windowCount == groupSize) {
                        windowCount = 0;
                        break;
                    }
                } 
            }
        }
        return true;
    }
}
