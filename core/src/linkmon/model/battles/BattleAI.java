package com.linkmon.model.battles;

import com.badlogic.gdx.Gdx;
import com.linkmon.model.aonevonebattle.moves.MoveFactory;

/* JADX INFO: loaded from: classes.dex */
public class BattleAI {
    public static void runAI(LocalBattleLinkmon linkmon, LocalBattleLinkmon[] battleLinkmons, int targetAdd) {
        if (!defendCheck(linkmon) && !checkTeamsHealth(linkmon, battleLinkmons, targetAdd)) {
            targetEnemy(linkmon, battleLinkmons, targetAdd);
            getMove(linkmon);
        }
    }

    private static boolean defendCheck(LocalBattleLinkmon linkmon) {
        if (Math.random() * 100.0d <= 70.0d) {
            return false;
        }
        linkmon.setCurrentMove(MoveFactory.getMoveFromId(9));
        linkmon.setDefending(true);
        Gdx.app.log("BattleAI", "Defending");
        return true;
    }

    private static boolean checkTeamsHealth(LocalBattleLinkmon linkmon, LocalBattleLinkmon[] battleLinkmons, int targetAdd) {
        if (linkmon.getEnergy() < Math.abs(MoveFactory.getMoveFromId(1).getEnergy())) {
            return false;
        }
        for (int i = 3 - targetAdd; i < 6 - targetAdd; i++) {
            float ratio = battleLinkmons[i].getHealth() / battleLinkmons[i].getMaxHealth();
            if (ratio < 0.6f && !battleLinkmons[i].isDead()) {
                linkmon.setTarget(battleLinkmons[i]);
                linkmon.setOpponentTargetId(i);
                linkmon.setCurrentMove(MoveFactory.getMoveFromId(1));
                Gdx.app.log("BattleAI - HEALING", "Health ratio: " + ratio + " Max Health: " + battleLinkmons[i].getMaxHealth() + " Health: " + battleLinkmons[i].getHealth());
                return true;
            }
        }
        return false;
    }

    private static void targetEnemy(LocalBattleLinkmon linkmon, LocalBattleLinkmon[] battleLinkmons, int targetAdd) {
        double dFloor = Math.floor((Math.random() * 3.0d) + ((double) targetAdd));
        while (true) {
            int target = (int) dFloor;
            if (battleLinkmons[target].isDead()) {
                dFloor = Math.floor((Math.random() * 3.0d) + ((double) targetAdd));
            } else {
                linkmon.setTarget(battleLinkmons[target]);
                linkmon.setOpponentTargetId(target);
                Gdx.app.log("BattleAI", "Target: " + target);
                return;
            }
        }
    }

    private void checkOpponentsTeamsHealth() {
    }

    private static void getMove(LocalBattleLinkmon linkmon) {
        linkmon.setCurrentMove(MoveFactory.getMoveFromId((int) Math.ceil((Math.random() * 5.0d) + 10.0d)));
        Gdx.app.log("BattleAI", "Move: " + linkmon.getCurrentMove().getName());
    }
}
