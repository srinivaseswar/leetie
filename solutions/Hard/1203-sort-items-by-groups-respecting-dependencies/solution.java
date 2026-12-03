// ──────────────────────────────────────────────────
// Problem  : 1203. Sort Items by Groups Respecting Dependencies
// Difficulty: Hard
// Tags     : Depth-First Search, Breadth-First Search, Graph Theory, Topological Sort, Directed Acyclic Graph
// Link     : https://leetcode.com/problems/sort-items-by-groups-respecting-dependencies/
// Runtime  : 43 ms (beats 19%)
// Memory   : 78628000 (beats 8%)
// Language : java
// Copyright: (c) 2026 srinivaseswar. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int nextGroupId = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = nextGroupId++;
            }
        }

        List<List<Integer>> itemGraph = new ArrayList<>();
        int[] itemInDegree = new int[n];
        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        List<Set<Integer>> groupGraph = new ArrayList<>();
        int[] groupInDegree = new int[nextGroupId];
        for (int i = 0; i < nextGroupId; i++) {
            groupGraph.add(new HashSet<>());
        }

        for (int curr = 0; curr < n; curr++) {
            int currGroup = group[curr];
            for (int prev : beforeItems.get(curr)) {
                itemGraph.get(prev).add(curr);
                itemInDegree[curr]++;

                int prevGroup = group[prev];
                if (prevGroup != currGroup && groupGraph.get(prevGroup).add(currGroup)) {
                    groupInDegree[currGroup]++;
                }
            }
        }

        List<Integer> orderedGroups = topoSort(groupGraph, groupInDegree, nextGroupId);
        if (orderedGroups.size() < nextGroupId) {
            return new int[0];
        }

        List<Integer> orderedItems = topoSortList(itemGraph, itemInDegree, n);
        if (orderedItems.size() < n) {
            return new int[0];
        }

        Map<Integer, List<Integer>> itemsByGroup = new HashMap<>();
        for (int item : orderedItems) {
            itemsByGroup.computeIfAbsent(group[item], k -> new ArrayList<>()).add(item);
        }

        int[] result = new int[n];
        int idx = 0;
        for (int grp : orderedGroups) {
            List<Integer> members = itemsByGroup.get(grp);
            if (members != null) {
                for (int item : members) {
                    result[idx++] = item;
                }
            }
        }
        return result;
    }

    private List<Integer> topoSort(List<Set<Integer>> graph, int[] inDegree, int totalNodes) {
        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < totalNodes; i++) {
            if (inDegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> order = new ArrayList<>();
        while (!queue.isEmpty()) {
            int node = queue.poll();
            order.add(node);
            for (int next : graph.get(node)) {
                if (--inDegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }
        return order;
    }

    private List<Integer> topoSortList(List<List<Integer>> graph, int[] inDegree, int totalNodes) {
        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < totalNodes; i++) {
            if (inDegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> order = new ArrayList<>();
        while (!queue.isEmpty()) {
            int node = queue.poll();
            order.add(node);
            for (int next : graph.get(node)) {
                if (--inDegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }
        return order;
    }
}