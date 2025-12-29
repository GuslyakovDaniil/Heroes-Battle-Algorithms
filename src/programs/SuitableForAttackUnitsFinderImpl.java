package programs;

import com.battle.heroes.army.Unit;
import com.battle.heroes.army.programs.SuitableForAttackUnitsFinder;

import java.util.ArrayList;
import java.util.List;

public class SuitableForAttackUnitsFinderImpl implements SuitableForAttackUnitsFinder {

    @Override
    public List<Unit> getSuitableUnits(List<List<Unit>> unitsByRow, boolean isLeftArmyTarget) {
        List<Unit> suitableUnits = new ArrayList<>();

        for (List<Unit> row : unitsByRow) {
            if (row.isEmpty()) continue;

            List<Unit> validUnitsInRow = new ArrayList<>();

            for (Unit unit : row) {
                if (unit != null && unit.isAlive()) {
                    if (isLeftArmyTarget) {
                        if (unit.getxCoordinate() <= 2) {
                            validUnitsInRow.add(unit);
                        }
                    } else {
                        if (unit.getxCoordinate() >= 24) {
                            validUnitsInRow.add(unit);
                        }
                    }
                }
            }

            if (validUnitsInRow.isEmpty()) continue;

            if (isLeftArmyTarget) {
                Unit rightMost = null;
                int maxX = Integer.MIN_VALUE;
                for (Unit u : validUnitsInRow) {
                    if (u.getxCoordinate() > maxX) {
                        maxX = u.getxCoordinate();
                        rightMost = u;
                    }
                }
                if (rightMost != null) suitableUnits.add(rightMost);

            } else {
                Unit leftMost = null;
                int minX = Integer.MAX_VALUE;
                for (Unit u : validUnitsInRow) {
                    if (u.getxCoordinate() < minX) {
                        minX = u.getxCoordinate();
                        leftMost = u;
                    }
                }
                if (leftMost != null) suitableUnits.add(leftMost);
            }
        }

        return suitableUnits;
    }
}