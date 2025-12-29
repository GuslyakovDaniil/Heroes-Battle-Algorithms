package programs;

import com.battle.heroes.army.Unit;
import com.battle.heroes.army.programs.Edge;
import com.battle.heroes.army.programs.UnitTargetPathFinder;

import java.util.*;

public class UnitTargetPathFinderImpl implements UnitTargetPathFinder {
    private static final int WIDTH = 27;
    private static final int HEIGHT = 21;

    @Override
    public List<Edge> getTargetPath(Unit attackUnit, Unit targetUnit, List<Unit> existingUnitList) {
        boolean[][] occupied = new boolean[WIDTH][HEIGHT];
        for (Unit u : existingUnitList) {
            if (u.isAlive()) {
                // ИСПРАВЛЕНО: используем getX() и getY()
                occupied[u.getxCoordinate()][u.getyCoordinate()] = true;
            }
        }

        occupied[targetUnit.getxCoordinate()][targetUnit.getyCoordinate()] = false;

        Edge[][] parents = new Edge[WIDTH][HEIGHT];
        boolean[][] visited = new boolean[WIDTH][HEIGHT];

        Queue<Edge> queue = new LinkedList<>();

        int startX = attackUnit.getxCoordinate();
        int startY = attackUnit.getyCoordinate();
        Edge startNode = new Edge(startX, startY);

        queue.add(startNode);
        visited[startX][startY] = true;

        int[][] directions = {
                {0, 1}, {0, -1}, {1, 0}, {-1, 0},
                {1, 1}, {1, -1}, {-1, 1}, {-1, -1}
        };

        boolean pathFound = false;

        while (!queue.isEmpty()) {
            Edge current = queue.poll();

            if (current.getX() == targetUnit.getxCoordinate() && current.getY() == targetUnit.getyCoordinate()) {
                pathFound = true;
                break;
            }

            for (int[] dir : directions) {
                int newX = current.getX() + dir[0];
                int newY = current.getY() + dir[1];

                if (isValid(newX, newY) && !visited[newX][newY] && !occupied[newX][newY]) {
                    visited[newX][newY] = true;
                    parents[newX][newY] = current;
                    queue.add(new Edge(newX, newY));
                }
            }
        }

        if (pathFound) {
            return constructPath(parents, attackUnit, targetUnit);
        } else {
            return new ArrayList<>();
        }
    }

    private boolean isValid(int x, int y) {
        return x >= 0 && x < WIDTH && y >= 0 && y < HEIGHT;
    }

    private List<Edge> constructPath(Edge[][] parents, Unit start, Unit end) {
        List<Edge> path = new ArrayList<>();
        Edge current = new Edge(end.getxCoordinate(), end.getyCoordinate());

        while (current.getX() != start.getxCoordinate() || current.getY() != start.getyCoordinate()) {
            path.add(current);
            current = parents[current.getX()][current.getY()];
        }
        Collections.reverse(path);
        return path;
    }
}