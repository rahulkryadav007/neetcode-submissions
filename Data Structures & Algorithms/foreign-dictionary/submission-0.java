class Solution {

    public String foreignDictionary(String[] words) {

        // Step 1: Create graph
        Map<Character, List<Character>> graph = new HashMap<>();

        // Step 2: Initialize indegree
        Map<Character, Integer> indegree = new HashMap<>();

        // Add every unique character
        for (String word : words) {
            for (char ch : word.toCharArray()) {
                graph.putIfAbsent(ch, new ArrayList<>());
                indegree.putIfAbsent(ch, 0);
            }
        }

        // Step 3: Compare adjacent words
        for (int i = 0; i < words.length - 1; i++) {

            String w1 = words[i];
            String w2 = words[i + 1];

            int minLen = Math.min(w1.length(), w2.length());

            int j = 0;

            while (j < minLen && w1.charAt(j) == w2.charAt(j)) {
                j++;
            }

            // Invalid prefix case
            if (j == minLen) {
                if (w1.length() > w2.length()) {
                    return "";
                }
            } 
            else {

                char u = w1.charAt(j);
                char v = w2.charAt(j);

                // Avoid duplicate edges
                if (!graph.get(u).contains(v)) {
                    graph.get(u).add(v);
                    indegree.put(v, indegree.get(v) + 1);
                }
            }
        }

        // Step 4: BFS - Kahn's Algorithm
        Queue<Character> queue = new LinkedList<>();

        for (char ch : indegree.keySet()) {
            if (indegree.get(ch) == 0) {
                queue.offer(ch);
            }
        }

        StringBuilder result = new StringBuilder();

        while (!queue.isEmpty()) {

            char current = queue.poll();

            result.append(current);

            for (char neighbor : graph.get(current)) {

                indegree.put(neighbor, indegree.get(neighbor) - 1);

                if (indegree.get(neighbor) == 0) {
                    queue.offer(neighbor);
                }
            }
        }

        // Step 5: Detect cycle
        if (result.length() != indegree.size()) {
            return "";
        }

        return result.toString();
    }
}