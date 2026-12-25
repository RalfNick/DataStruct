package com.ralf.graph;

import java.util.*;

public class MyGraph {

    /**
     * 现有n个编译项，编号为0 ~ n-1。给定一个二维数组，表示编译项之间有依赖关系。如[0, 1]表示1依赖于0。
     */
    public List<Integer> haveCircularDependency(int n, int[][] prerequisites) {
        int[] inDegree = new int[n];
        Map<Integer, List<Integer>> map = new HashMap<>();
        for (int[] prerequisite : prerequisites) {
            int a = prerequisite[0];
            int b = prerequisite[1];
            if (!map.containsKey(b)) {
                map.put(b, new ArrayList<>());
            }
            map.get(b).add(a);
            inDegree[a]++;
        }
        LinkedList<Integer> queue = new LinkedList<>();
        for (int i = 0; i < inDegree.length; i++) {
            if (inDegree[i] == 0) {
                queue.offer(i);
            }
        }
        List<Integer> list = new ArrayList<>();
        if (queue.isEmpty()) {
            return list;
        }
        while (!queue.isEmpty()) {
            int index = queue.poll();
            list.add(index);
            List<Integer> dependency = map.get(index);
            if (dependency != null) {
                for (int temp : dependency) {
                    inDegree[temp]--;
                    if (inDegree[temp] == 0) {
                        queue.offer(temp);
                    }
                }
            }
        }
        return list.size() == n ? list : new ArrayList<>();
    }

    /**
     * 207. 课程表
     */
    public static boolean canFinish(int numCourses, int[][] prerequisites) {
        int[] inDegree = new int[numCourses];
        Map<Integer, List<Integer>> map = new HashMap<>();
        for (int[] prerequisite : prerequisites) {
            int a = prerequisite[0];
            int b = prerequisite[1];
            if (!map.containsKey(b)) {
                map.put(b, new ArrayList<>());
            }
            map.get(b).add(a);
            inDegree[a]++;
        }
        LinkedList<Integer> queue = new LinkedList<>();
        for (int i = 0; i < inDegree.length; i++) {
            if (inDegree[i] == 0) {
                queue.offer(i);
            }
        }
        if (queue.isEmpty()) {
            return false;
        }
        int count = 0;
        while (!queue.isEmpty()) {
            int index = queue.poll();
            count++;
            List<Integer> list = map.get(index);
            if (list == null) {
                continue;
            }
            for (int temp : list) {
                inDegree[temp]--;
                if (inDegree[temp] == 0) {
                    queue.offer(temp);
                }
            }
        }
        return count == numCourses;
    }

    public static void main(String[] args) {
        int[][] temp = {{0, 1}};
        boolean res = canFinish(2, temp);
        System.out.printf("res =" + res);

        int[][] temp1 = {{1, 0}};
        boolean res1 = canFinish(2, temp1);
        System.out.printf("res1 =" + res1);

        int n = 3;
        Node<String>[][] matrix = generateMatrix(n);
        setMatrixValues(matrix, n);

        int[] start = {0, 0};
        int[] end = {2, 2};

        List<String> paths = minPaths(matrix, start, end);

        System.out.println("最短路径数量: " + paths.size());
        for (String path : paths) {
            System.out.println(path);
        }
    }

    @SuppressWarnings("unchecked")
    private static <T> Node<T>[][] generateMatrix(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("n must be positive");
        }

        Node<T>[][] matrix = (Node<T>[][]) new Node[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = new Node<>();
            }
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                Node<T> node = matrix[i][j];
                node.left = j > 0 ? matrix[i][j - 1] : null;
                node.right = j < n - 1 ? matrix[i][j + 1] : null;
                node.up = i > 0 ? matrix[i - 1][j] : null;
                node.down = i < n - 1 ? matrix[i + 1][j] : null;
            }
        }

        return matrix;
    }

    private static void setMatrixValues(
            Node<String>[][] matrix, int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j].value = String.valueOf(
                        (char) ('A' + (i * n + j) % 26)
                );
            }
        }
    }

    // BFS + DFS：查找全部最短路径
    private static List<String> minPaths(
            Node<String>[][] matrix,
            int[] start,
            int[] end) {

        if (matrix == null || matrix.length == 0
                || start == null || end == null
                || start.length != 2 || end.length != 2) {
            throw new IllegalArgumentException("invalid input");
        }

        int n = matrix.length;
        if (start[0] < 0 || start[0] >= n
                || start[1] < 0 || start[1] >= n
                || end[0] < 0 || end[0] >= n
                || end[1] < 0 || end[1] >= n) {
            throw new IllegalArgumentException(
                    "coordinates out of bounds");
        }

        Node<String> source = matrix[start[0]][start[1]];
        Node<String> target = matrix[end[0]][end[1]];

        if (source == null || target == null) {
            return Collections.emptyList();
        }

        // 第一阶段：BFS 计算最短距离
        Map<Node<String>, Integer> dist =
                new IdentityHashMap<>();

        Queue<Node<String>> queue = new ArrayDeque<>();

        dist.put(source, 0);
        queue.offer(source);

        while (!queue.isEmpty()) {
            Node<String> cur = queue.poll();

            for (Node<String> next : neighbors(cur)) {
                if (next != null && !dist.containsKey(next)) {
                    dist.put(next, dist.get(cur) + 1);
                    queue.offer(next);
                }
            }
        }

        List<String> result = new ArrayList<>();

        if (!dist.containsKey(target)) {
            return result;
        }

        // 第二阶段：DFS 回溯所有最短路径
        StringBuilder path = new StringBuilder(source.value);
        dfs(source, target, dist, path, result);

        return result;
    }

    private static void dfs(
            Node<String> cur,
            Node<String> target,
            Map<Node<String>, Integer> dist,
            StringBuilder path,
            List<String> result) {

        if (cur == target) {
            result.add(path.toString());
            return;
        }

        for (Node<String> next : neighbors(cur)) {
            // 只沿最短距离递增的方向前进
            if (next != null
                    && dist.getOrDefault(next, -1)
                    == dist.get(cur) + 1) {

                int oldLength = path.length();

                path.append(" -> ").append(next.value);

                dfs(next, target, dist, path, result);

                // 回溯，恢复路径
                path.setLength(oldLength);
            }
        }
    }

    private static List<Node<String>> neighbors(
            Node<String> node) {
        return Arrays.asList(
                node.right,
                node.down,
                node.left,
                node.up
        );
    }

    private static class Node<T> {
        T value;
        Node<T> up, down, left, right;
    }
}
