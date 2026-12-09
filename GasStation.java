class Solution {
    // 1. A failed attempt eliminates every starting position in that stretch.
    // 2. A nonnegative overall balance guarantees the final candidate can handle the wrapped portion.
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int start = 0;
        int tank = 0;
        int total = 0;

        for (int i = 0; i < gas.length; i++) {
            int change = gas[i] - cost[i];

            tank += change;
            total += change;

            if (tank < 0) { // To check whether or not it is a failed stretch and if we need to move onto a different one
                // Every starting position from start through i fails. So we move start to i + 1
                start = i + 1;
                tank = 0;
            }
        }

        return total < 0 ? -1 : start;
    }
}

// class Solution {
//     public int canCompleteCircuit(int[] gas, int[] cost) {
//         /*
//         First process an array that calculates the net loss/gain from moving from one position to the next. We start from
//         analysing at index 0. Maintain a currGas and ensure that it does not hit negative as we try to expand this
//         window by having a left and right pointer. If the currGas hits negative, we try to shift the left pointer
//         by one position up to the right pointer and compensate accordingly by looking at the value in the processed array.
//         The stopping condition will be when the right meets the left pointer or we have analuysed every starting position
//         and there's no index to return. This is done by summing up all indexes and minusing the index we have started with.
//         */
//         int len = gas.length;
//         if (len == 1) {
//             if (cost[0] > gas[0]) {
//                 return -1;
//             } else {
//                 return 0;
//             }
//         }
//         int[] netChanges = new int[len];
//         for (int i = 0; i < len; i++) {
//             netChanges[i] = gas[i] - cost[i];
//         }
//         int left = 0;
//         int right = 0;
//         int currGas = gas[0];
//         boolean wrappedOnce = false;
//         while (right + 1 != left) { // Winning condition
//             if (cost[right] > currGas) { // There's insufficient gas to proceed on
//                 if (left == right) {
//                     if (left == len - 1) {
//                         return -1;
//                     }
//                     left++;
//                     right++;
//                     currGas = gas[right];
//                 } else {
//                     currGas = currGas - netChanges[left];
//                     if (left == len - 1) {
//                         return -1;
//                     }
//                     left++;
//                 }
//             } else if (cost[right] <= currGas) { // There's sufficient gas to proceed
//                 currGas = currGas - cost[right];
//                 if (right == len - 1) { // Right pointer wrapping around back to index 0
//                     right = 0;
//                     if (right == left) {
//                         return 0;
//                     }
//                     if (wrappedOnce) {
//                         return -1;
//                     } else {
//                         wrappedOnce = true;
//                     }
//                     currGas += gas[right];
//                 } else { // Else just increment
//                     right++;
//                     currGas += gas[right];
//                 }
//             }
//             if (right + 1 == left && currGas >= cost[right]) { // If there's a valid path return the index
//                 return left;
//             }
//         }
//         return -1; // Nothing should reach here technically
//     }
// }
