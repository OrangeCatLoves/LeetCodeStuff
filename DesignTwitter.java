class Twitter {

    /*
    Implement a hashmap where the key is the user's ID and the value is the list of IDs of users that the key user ID follows. follow() would simply add the followeeId to the list for that followerId and unfollow() would just be removing.
    Maintain a linked list where each node represents each user's tweet. For getNewsFeed(), I will first fetch all userID I am currently following, store them in a hashmap and then iterate down through the linked list while checking if the userID is in the hashmap. Return the latest 10 matching entries which should correspond to the 10 latest relevant tweets. postTweet() would simply just place that tweet to the front of the list.
    */

    public class Node {
        public int tweetId;
        public int userId;
        public Node next;

        public Node(int tweetId, int userId) {
            this.tweetId = tweetId;
            this.userId = userId;
            this.next = null;
        }
    }

    Node head; // Keep track of the most recent tweet 
    HashMap<Integer, Set<Integer>> network = new HashMap<>(); // Store all the network connections
    Set<Integer> fetchedFollowers = new HashSet<>(); // Should store all following entries for a specific user

    public Twitter() {
        
    }
    
    public void postTweet(int userId, int tweetId) {
        if (this.network.get(userId) == null) {
            HashSet<Integer> set = new HashSet<>();
            set.add(userId);
            this.network.put(userId, set);
        }
        if (this.head == null) {
            Node tweet = new Node(tweetId, userId);
            this.head = tweet;
        } else {
            Node tweet = new Node(tweetId, userId);
            tweet.next = this.head;
            this.head = tweet;
        }
    }
    
    public List<Integer> getNewsFeed(int userId) {
        this.fetchedFollowers = this.network.get(userId);
        if (this.fetchedFollowers == null) {
            return new ArrayList<>();
        }
        this.fetchedFollowers.add(userId);
        List<Integer> newsFeed = new ArrayList<>();
        Node currNode = this.head;
        int count = 0;
        while (currNode != null) {
            if (count == 10) {
                break;
            }
            if (this.fetchedFollowers.contains(currNode.userId)) {
                newsFeed.add(currNode.tweetId);
                currNode = currNode.next;
                count++;
            } else {
                currNode = currNode.next;
            }
        }
        return newsFeed;
    }
    
    public void follow(int followerId, int followeeId) {
        if (!this.network.containsKey(followerId)) {
            Set<Integer> followings = new HashSet<>();
            followings.add(followeeId);
            this.network.put(followerId, followings);
        } else {
            this.network.get(followerId).add(followeeId);
        }
    }
    
    public void unfollow(int followerId, int followeeId) {
        if (this.network.get(followerId) != null) {
            this.network.get(followerId).remove(followeeId);
        }
    }
}

/**
 * Your Twitter object will be instantiated and called as such:
 * Twitter obj = new Twitter();
 * obj.postTweet(userId,tweetId);
 * List<Integer> param_2 = obj.getNewsFeed(userId);
 * obj.follow(followerId,followeeId);
 * obj.unfollow(followerId,followeeId);
 */
