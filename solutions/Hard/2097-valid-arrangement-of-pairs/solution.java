// ──────────────────────────────────────────────────
// Problem  : 2097. Valid Arrangement of Pairs
// Difficulty: Hard
// Tags     : Array, Depth-First Search, Graph Theory, Eulerian Circuit, Eulerian Path, Semi-Eulerian Graph
// Link     : https://leetcode.com/problems/valid-arrangement-of-pairs/
// Runtime  : 158 ms (beats 77%)
// Memory   : 278480000 (beats 35%)
// Language : java
// Copyright: (c) 2026 srinivaseswar. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> outDeg = new HashMap<>();
        Map<Integer, Integer> inDeg = new HashMap<>();

        for (int[] pair : pairs) {
            int u = pair[0], v = pair[1];
            adj.computeIfAbsent(u, k -> new ArrayDeque<>()).add(v);
            outDeg.put(u, outDeg.getOrDefault(u, 0) + 1);
            inDeg.put(v, inDeg.getOrDefault(v, 0) + 1);
        }

        // Find start node: look for outDeg - inDeg == 1; fallback to pairs[0][0]
        int start = pairs[0][0];
        for (int node : outDeg.keySet()) {
            if (outDeg.get(node) - inDeg.getOrDefault(node, 0) == 1) {
                start = node;
                break;
            }
        }

        // Iterative Hierholzer's algorithm to avoid recursion stack overflow (n <= 10^5)
        List<Integer> route = new ArrayList<>();
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(start);

        while (!stack.isEmpty()) {
            int curr = stack.peek();
            Deque<Integer> neighbors = adj.get(curr);
            if (neighbors != null && !neighbors.isEmpty()) {
                stack.push(neighbors.poll());
            } else {
                route.add(stack.pop());
            }
        }

        Collections.reverse(route);

        int[][] result = new int[pairs.length][2];
        for (int i = 0; i < pairs.length; i++) {
            result[i][0] = route.get(i);
            result[i][1] = route.get(i + 1);
        }

        return result;
    }
}