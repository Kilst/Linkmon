package com.linkmon.model.battles;

import com.linkmon.eventmanager.EventManager;
import com.linkmon.model.aonevonebattle.moves.MoveFactory;
import com.linkmon.model.aonevonebattle.moves.OneVMove;

/* JADX INFO: loaded from: classes.dex */
public class OnlineBattle {
    private EventManager eManager;
    private boolean first;
    private BattleLinkmon opponent;
    private int opponentDamage;
    private boolean opponentDodge;
    private int opponentEnergy;
    private OneVMove opponentMove;
    private BattleLinkmon player;
    private int playerDamage;
    private boolean playerDodge;
    private int playerEnergy;
    private OneVMove playerMove;
    private boolean playerWin;
    private String opponentName = "a";
    private boolean updated = true;
    private boolean ended = false;
    private String[][] battleMessages = new String[2][];

    public OnlineBattle(BattleLinkmon player, BattleLinkmon opponent, EventManager eManager) {
        this.eManager = eManager;
        this.player = player;
        this.opponent = opponent;
    }

    public void updateBattle(int playerHealth, int playerDamage, int playerMoveId, int playerDodge, int playerEnergy, int first, int opponentHealth, int opponentDamage, int opponentMoveId, int opponentDodge, int opponentEnergy) {
        if (first == 0) {
            this.first = false;
        } else {
            this.first = true;
        }
        this.player.setHealth(playerHealth);
        this.opponent.setHealth(opponentHealth);
        this.playerMove = MoveFactory.getMoveFromId(playerMoveId);
        this.opponentMove = MoveFactory.getMoveFromId(opponentMoveId);
        this.playerDamage = playerDamage;
        this.opponentDamage = opponentDamage;
        if (playerDodge == 0) {
            this.playerDodge = false;
        } else {
            this.playerDodge = true;
        }
        if (opponentDodge == 0) {
            this.opponentDodge = false;
        } else {
            this.opponentDodge = true;
        }
        this.playerEnergy = playerEnergy;
        this.player.setEnergy(playerEnergy);
        this.opponentEnergy = opponentEnergy;
        this.opponent.setEnergy(opponentEnergy);
        buildBattleString();
        setUpdated(true);
    }

    private void buildBattleString() {
        String[] playerMessages = new String[2];
        String[] opponentMessages = new String[2];
        if (this.playerMove.getId() == 9) {
            playerMessages[0] = "You are defending!";
            playerMessages[1] = "Damaged reduced by 50% for 1 turn!";
        } else {
            playerMessages[0] = "You are using " + this.playerMove.getName();
            if (this.opponentDodge) {
                playerMessages[1] = "Opponent evaded the attack!";
            } else {
                playerMessages[1] = "It did " + this.playerDamage + " points of damage!";
            }
        }
        if (this.opponentMove.getId() == 9) {
            opponentMessages[0] = "Opponent is defending!";
            opponentMessages[1] = "Damaged reduced by 50% for 1 turn!";
        } else {
            opponentMessages[0] = "Opponent is using " + this.opponentMove.getName();
            if (this.playerDodge) {
                opponentMessages[1] = "You evaded the attack!";
            } else {
                opponentMessages[1] = "It did " + this.opponentDamage + " points of damage!";
            }
        }
        if (this.first) {
            this.battleMessages[0] = playerMessages;
            this.battleMessages[1] = opponentMessages;
        } else {
            this.battleMessages[0] = opponentMessages;
            this.battleMessages[1] = playerMessages;
        }
    }

    public BattleLinkmon getPlayer() {
        return this.player;
    }

    public BattleLinkmon getOpponent() {
        return this.opponent;
    }

    public String getOpponentName() {
        return this.opponentName;
    }

    public void setOpponentName(String opponentName) {
        this.opponentName = opponentName;
    }

    public boolean isUpdated() {
        return this.updated;
    }

    public void setUpdated(boolean updated) {
        this.updated = updated;
    }

    public boolean isEnded() {
        return this.ended;
    }

    public void setEnded(boolean ended) {
        this.ended = ended;
    }

    public String[][] getBattleMessages() {
        return this.battleMessages;
    }

    public boolean getFirst() {
        return this.first;
    }

    public int getPlayerMoveType() {
        if (this.playerMove != null) {
            return this.playerMove.getType();
        }
        return -1;
    }

    public int getOpponentMoveType() {
        if (this.opponentMove != null) {
            return this.opponentMove.getType();
        }
        return -1;
    }
}
