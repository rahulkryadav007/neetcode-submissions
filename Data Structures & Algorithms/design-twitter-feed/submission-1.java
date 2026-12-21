class Twitter {

    private int time = 0;

    // User -> List of tweets
    private Map<Integer, List<int[]>> tweets;

    // User -> Following users
    private Map<Integer, Set<Integer>> following;

    public Twitter() {
        tweets = new HashMap<>();
        following = new HashMap<>();
    }

    // Post a tweet
    public void postTweet(int userId, int tweetId) {

        tweets.putIfAbsent(userId, new ArrayList<>());

        tweets.get(userId).add(new int[]{time++, tweetId});
    }

    // Get latest 10 tweets
    public List<Integer> getNewsFeed(int userId) {

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> b[0] - a[0]
        );

        // Include user's own tweets
        addTweets(pq, userId);

        // Include followed users' tweets
        Set<Integer> users = following.getOrDefault(
            userId, new HashSet<>()
        );

        for (int followee : users) {
            addTweets(pq, followee);
        }

        List<Integer> result = new ArrayList<>();

        while (!pq.isEmpty() && result.size() < 10) {
            result.add(pq.poll()[1]);
        }

        return result;
    }

    // Add tweets to heap
    private void addTweets(PriorityQueue<int[]> pq, int userId) {

        List<int[]> list = tweets.get(userId);

        if (list == null) return;

        for (int[] tweet : list) {
            pq.offer(tweet);
        }
    }

    // Follow a user
    public void follow(int followerId, int followeeId) {

        following.putIfAbsent(
            followerId, new HashSet<>()
        );

        following.get(followerId).add(followeeId);
    }

    // Unfollow a user
    public void unfollow(int followerId, int followeeId) {

        if (following.containsKey(followerId)) {
            following.get(followerId).remove(followeeId);
        }
    }
}
