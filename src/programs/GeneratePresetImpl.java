package programs;

import com.battle.heroes.army.Army;
import com.battle.heroes.army.Unit;
import com.battle.heroes.army.programs.GeneratePreset;

import java.util.*;

public class GeneratePresetImpl implements GeneratePreset {

    @Override
    public Army generate(List<Unit> unitList, int maxPoints) {
        Army computerArmy = new Army();
        List<Unit> selectedUnits = new ArrayList<>();

        List<Unit> sortableUnits = new ArrayList<>(unitList);

        sortableUnits.sort(Comparator.comparingDouble((Unit u) ->
                        ((double) u.getBaseAttack() / u.getCost() + (double) u.getHealth() / u.getCost()))
                .reversed());

        int currentPoints = 0;

        for (Unit unitType : sortableUnits) {
            int unitsCount = 0;
            while (unitsCount < 11 && currentPoints + unitType.getCost() <= maxPoints) {
                Unit newUnit = new Unit(
                        unitType.getName() + " " + unitsCount,
                        unitType.getUnitType(),
                        unitType.getHealth(),
                        unitType.getBaseAttack(),
                        unitType.getCost(),
                        unitType.getAttackType(),
                        new HashMap<>(),
                        new HashMap<>(),
                        -1,
                        -1
                );

                newUnit.setProgram(unitType.getProgram());

                assignRandomCoordinates(newUnit, selectedUnits);

                selectedUnits.add(newUnit);
                currentPoints += newUnit.getCost();
                unitsCount++;
            }
        }

        computerArmy.setUnits(selectedUnits);
        computerArmy.setPoints(currentPoints);
        return computerArmy;
    }

    private void assignRandomCoordinates(Unit unit, List<Unit> existingUnits) {
        Random random = new Random();
        int x, y;
        boolean isOccupied;
        int attempts = 0;

        do {
            isOccupied = false;
            x = 24 + random.nextInt(3);
            y = random.nextInt(21);

            for (Unit existing : existingUnits) {
                if (existing.getxCoordinate() == x && existing.getyCoordinate() == y) {
                    isOccupied = true;
                    break;
                }
            }
            attempts++;
        } while (isOccupied && attempts < 100);

        unit.setxCoordinate(x);
        unit.setyCoordinate(y);
    }
}