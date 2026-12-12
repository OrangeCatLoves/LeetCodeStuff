class Solution {
    public boolean mergeTriplets(int[][] triplets, int[] target) {
        int firstTargetElement = target[0];
        int secondTargetElement = target[1];
        int thirdTargetElement = target[2];
        boolean firstElementFound = false;
        boolean secondElementFound = false;
        boolean thirdElementFound = false;
        boolean startTripletFound = false;
        int len = triplets.length;
        /*
        Perform a scan to find if a triplet exists for each of the 3 different elements in target. There should be 3 triplets found. For example, for firstElement, we find a triplet where the first element equals to the firstElement in target and the other 2 values has to be less than or equals to the secondElement and thirdElement in target. This guarantees that we can get the firstElement in target. We do the same for secondElement and thirdElement. Lastly we need to find a triplet that is at least as small as target for all 3 values.
        */
        for (int i = 0; i < len; i++) {
            int[] currTriplet = triplets[i];
            int first = currTriplet[0];
            int second = currTriplet[1];
            int third = currTriplet[2];
            if (!firstElementFound && first == firstTargetElement && second <= secondTargetElement && third <= thirdTargetElement) {
                firstElementFound = true;
            }
            if (!secondElementFound && first <= firstTargetElement && second == secondTargetElement && third <= thirdTargetElement) {
                secondElementFound = true;
            }
            if (!thirdElementFound && first <= firstTargetElement && second <= secondTargetElement && third == thirdTargetElement) {
                thirdElementFound = true;
            }
            if (!startTripletFound && first <= firstTargetElement && second <= secondTargetElement && third <= thirdTargetElement) {
                startTripletFound = true;
            }
        }
        return firstElementFound && secondElementFound && thirdElementFound && startTripletFound;
    }
}
