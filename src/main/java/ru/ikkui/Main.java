package ru.ikkui;

import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите количество вершин графа: ");
        int verticesNum = scanner.nextInt();
        System.out.print("Введите количество рёбер графа: ");
        int edgesNum = scanner.nextInt();
        System.out.print("Введите начальную вершину: ");
        int start = Character.toUpperCase(scanner.next().charAt(0)) - 'A';
        int[][] matrix = new int[verticesNum][verticesNum];
        System.out.println("Вводите вершины через пробел, каждая связь на новой строчке:");
        for (int i = 0; i < edgesNum; ++i) {
            int edge1 = Character.toUpperCase(scanner.next().charAt(0)) - 'A';
            int edge2 = Character.toUpperCase(scanner.next().charAt(0)) - 'A';
            matrix[edge1][edge2] = 1;
        }
        System.out.println("DFS:");
        dfs(start, matrix);
        System.out.println("BFS:");
        bfs(start, matrix);
    }
    public static void dfs(int start, int[][] matrix) {
        boolean[] visited = new boolean[matrix.length];
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(start);

        while (!stack.isEmpty()) {
            int current = stack.pop();
            if (visited[current]) {
                continue;
            }
            visited[current] = true;
            System.out.print((char) ('A' + current) + " ");

            for (int neighbor = matrix.length - 1; neighbor >= 0; --neighbor) {
                if (matrix[current][neighbor] == 1 && !visited[neighbor]) {
                    stack.push(neighbor);
                }
            }

        }
        System.out.println();
    }

    public static void bfs(int start, int[][] matrix) {
        boolean[] visited = new boolean[matrix.length];
        Deque<Integer> queue = new ArrayDeque<>();
        visited[start] = true;
        queue.addLast(start);

        while (!queue.isEmpty()) {
            int current = queue.pollFirst();
            System.out.print((char) ('A' + current) + " ");

            for (int neighbor = 0; neighbor < matrix.length; neighbor++) {
                if (matrix[current][neighbor] == 1 && !visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.addLast(neighbor);
                }
            }
        }
        System.out.println();
    }

}