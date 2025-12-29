package programs;

import com.battle.heroes.army.Army;
import com.battle.heroes.army.Unit;
import com.battle.heroes.army.programs.PrintBattleLog;
import com.battle.heroes.army.programs.SimulateBattle;

import java.util.*;

public class SimulateBattleImpl implements SimulateBattle {
    private PrintBattleLog printBattleLog;

    @Override
    public void simulate(Army playerArmy, Army computerArmy) throws InterruptedException {

        List<Unit> allUnits = new ArrayList<>();
        allUnits.addAll(playerArmy.getUnits());
        allUnits.addAll(computerArmy.getUnits());

        while (hasAliveUnits(playerArmy) && hasAliveUnits(computerArmy)) {

            allUnits.sort(Comparator.comparingInt(Unit::getBaseAttack).reversed());

            Iterator<Unit> iterator = allUnits.iterator();

            while (iterator.hasNext()) {
                Unit currentUnit = iterator.next();

                if (!currentUnit.isAlive()) {
                    continue;
                }

                Unit target = currentUnit.getProgram().attack();

                if (target != null) {
                    printBattleLog.printBattleLog(currentUnit, target);
                }

                Thread.sleep(10);
            }

            allUnits.removeIf(u -> !u.isAlive());
        }
    }

    private boolean hasAliveUnits(Army army) {
        return army.getUnits().stream().anyMatch(Unit::isAlive);
    }
}