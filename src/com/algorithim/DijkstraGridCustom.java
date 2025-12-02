package com.algorithim;

import java.util.*;

class DijkstraGridCustom {

    static class Cell implements Comparable<Cell> {
        int x, y, dist;
        Cell(int x, int y, int dist) {
            this.x = x;
            this.y = y;
            this.dist = dist;
        }
        public int compareTo(Cell other) {
            return Integer.compare(this.dist, other.dist);
        }
    }

    // 4-direction movement
    static int[][] dirs = {{1,0},{-1,0},{0,1},{0,-1}};

    public static List<String> dijkstra(int n, int m, int sx, int sy, int ex, int ey, boolean[][] blocked) {

        int[][] dist = new int[n][m];
        for (int[] row : dist) Arrays.fill(row, Integer.MAX_VALUE);

        boolean[][] visited = new boolean[n][m];
        int[][] parentX = new int[n][m];
        int[][] parentY = new int[n][m];

        PriorityQueue<Cell> pq = new PriorityQueue<>();
        pq.add(new Cell(sx, sy, 0));
        dist[sx][sy] = 0;

        while (!pq.isEmpty()) {
            Cell cur = pq.poll();

            if (visited[cur.x][cur.y]) continue;
            visited[cur.x][cur.y] = true;

            if (cur.x == ex && cur.y == ey) break;

            for (int[] d : dirs) {
                int nx = cur.x + d[0];
                int ny = cur.y + d[1];

                // Check boundaries and block
                if (nx >= 0 && ny >= 0 && nx < n && ny < m && !blocked[nx][ny]) {

                    int newDist = dist[cur.x][cur.y] + 1;

                    if (newDist < dist[nx][ny]) {
                        dist[nx][ny] = newDist;
                        parentX[nx][ny] = cur.x;
                        parentY[nx][ny] = cur.y;
                        pq.add(new Cell(nx, ny, newDist));
                    }
                }
            }
        }

        List<String> path = new ArrayList<>();

        if (dist[ex][ey] == Integer.MAX_VALUE) {
            path.add("No path found!");
            return path;
        }

        int x = ex, y = ey;
        while (!(x == sx && y == sy)) {
            path.add("(" + x + "," + y + ")");
            int px = parentX[x][y];
            int py = parentY[x][y];
            x = px; 
            y = py;
        }

        path.add("(" + sx + "," + sy + ")");
        Collections.reverse(path);
        return path;
    }

    public static boolean isValidPoint(int x, int y, int n, int m) {
        return x >= 0 && x < n && y >= 0 && y < m;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== DIJKSTRA GRID PATH FINDER (CUSTOM + BLOCKS) =====");
            System.out.println("1. Find Path");
            System.out.println("2. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter grid rows (n): ");
                    int n = sc.nextInt();
                    System.out.print("Enter grid columns (m): ");
                    int m = sc.nextInt();

                    boolean[][] blocked = new boolean[n][m];

                    System.out.print("Enter number of blocked cells: ");
                    int b = sc.nextInt();

                    System.out.println("Enter blocked cell positions (x y):");
                    for (int i = 0; i < b; i++) {
                        int bx = sc.nextInt();
                        int by = sc.nextInt();

                        if (isValidPoint(bx, by, n, m)) {
                            blocked[bx][by] = true;
                        } else {
                            System.out.println("Invalid block (" + bx + "," + by + ") - Ignored!");
                        }
                    }

                    System.out.print("Enter start x: ");
                    int sx = sc.nextInt();
                    System.out.print("Enter start y: ");
                    int sy = sc.nextInt();

                    System.out.print("Enter end x: ");
                    int ex = sc.nextInt();
                    System.out.print("Enter end y: ");
                    int ey = sc.nextInt();

                    // VALIDATION
                    if (!isValidPoint(sx, sy, n, m)) {
                        System.out.println("ERROR: Start point is outside grid!");
                        break;
                    }
                    if (!isValidPoint(ex, ey, n, m)) {
                        System.out.println("ERROR: End point is outside grid!");
                        break;
                    }
                    if (blocked[sx][sy]) {
                        System.out.println("ERROR: Start point is blocked!");
                        break;
                    }
                    if (blocked[ex][ey]) {
                        System.out.println("ERROR: End point is blocked!");
                        break;
                    }

                    List<String> path = dijkstra(n, m, sx, sy, ex, ey, blocked);

                    System.out.println("\nShortest Path:");
                    System.out.println(String.join(" -> ", path));
                    break;

                case 2:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
