package com.linkmon.model.battles;

import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.model.ModelEvent;
import com.linkmon.model.aonevonebattle.moves.OneVMove;
import com.linkmon.model.gameobject.GameObject;
import com.linkmon.model.linkmon.LinkmonExtraComponents;
import com.linkmon.model.linkmon.LinkmonStatsComponent;
import com.linkmon.view.HelpText;

/* JADX INFO: loaded from: classes.dex */
public class LocalBattleLinkmon {
    private int attack;
    private OneVMove currentMove;
    private int damageDone;
    private int damageTaken;
    private int defense;
    private EventManager eManager;
    private int healingDone;
    private int healingTaken;
    private int health;
    private int id;
    private boolean isDead;
    private boolean isDefending;
    private boolean isPlayerControlled;
    private boolean isPoisoned;
    private int maxHealth;
    private int move1;
    private int move2;
    private int opponentTargetId;
    private String owner;
    private String playerName;
    private int poisonDamageTaken;
    private boolean poisonRemoved;
    private int poisonTick;
    private int rank;
    private int speed;
    private LocalBattleLinkmon target;
    private int targetId;
    public boolean updated;
    private int energy = 15;
    private final int maxEnergy = 50;

    public LocalBattleLinkmon(int linkmonId, int attack, int defense, int speed, int move1Id, int move2Id, int health, String playerName, boolean isPlayerControlled, int targetId) {
        this.id = linkmonId;
        this.attack = attack;
        this.defense = defense;
        this.speed = speed;
        this.move1 = move1Id;
        this.move2 = move2Id;
        this.health = health;
        this.playerName = playerName;
        this.maxHealth = health;
        this.isPlayerControlled = isPlayerControlled;
        this.targetId = targetId;
    }

    public int getLinkmonId() {
        return this.id;
    }

    public LocalBattleLinkmon(GameObject linkmon, boolean isPlayerControlled, int targetId) {
        LinkmonStatsComponent stats = ((LinkmonExtraComponents) linkmon.getExtraComponents()).getStats();
        this.id = linkmon.getId();
        this.health = stats.getHealth();
        this.attack = stats.getAttack();
        this.defense = stats.getDefense();
        this.speed = stats.getSpeed();
        this.move1 = 1;
        this.move2 = 2;
        this.rank = stats.getRank();
        this.playerName = HelpText.MINIGAME_HELP;
        this.eManager = linkmon.getWorld().geteManager();
        this.maxHealth = stats.getHealth();
        this.isPlayerControlled = isPlayerControlled;
        this.targetId = targetId;
    }

    public int getHealth() {
        return this.health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public int getId() {
        return this.id;
    }

    public int getAttack() {
        return this.attack;
    }

    public int getDefense() {
        return this.defense;
    }

    public int getSpeed() {
        return this.speed;
    }

    public int getMove1() {
        return this.move1;
    }

    public int getMove2() {
        return this.move2;
    }

    public String toString() {
        return "Fireboy " + this.id;
    }

    public int getEnergy() {
        return this.energy;
    }

    public void setEnergy(int energy) {
        this.energy = energy;
        if (this.energy > 50) {
            this.energy = 50;
        }
    }

    public boolean checkEnergy(int energy) {
        if (this.energy + energy >= 0) {
            return true;
        }
        this.eManager.notify(new ModelEvent(5));
        return false;
    }

    public int getRank() {
        return this.rank;
    }

    public void setRank(int rank) {
        this.rank = rank;
    }

    public void startOfTurn() {
        setDefending(false);
        setDamageTaken(0);
        setPoisonDamageTaken(0);
        setCurrentMove(null);
        setTarget(null);
    }

    public OneVMove getCurrentMove() {
        return this.currentMove;
    }

    public void setCurrentMove(OneVMove oneVMove) {
        this.currentMove = oneVMove;
    }

    public LocalBattleLinkmon getTarget() {
        return this.target;
    }

    public void setTarget(LocalBattleLinkmon battleLinkmons) {
        this.target = battleLinkmons;
    }

    public boolean isPoisoned() {
        return this.isPoisoned;
    }

    public void setPoisoned(boolean isPoisoned) {
        this.isPoisoned = isPoisoned;
    }

    public int getPoisonDamageTaken() {
        return this.poisonDamageTaken;
    }

    public void setPoisonDamageTaken(int poisonDamageTaken) {
        this.poisonDamageTaken = poisonDamageTaken;
    }

    public int getDamageTaken() {
        return this.damageTaken;
    }

    public void setDamageTaken(int damageTaken) {
        this.damageTaken = damageTaken;
    }

    public boolean isDefending() {
        return this.isDefending;
    }

    public void setDefending(boolean isDefending) {
        this.isDefending = isDefending;
    }

    public boolean isDead() {
        return this.isDead;
    }

    public void setDead(boolean isDead) {
        this.isDead = isDead;
    }

    public int getHealingTaken() {
        return this.healingTaken;
    }

    public void setHealingTaken(int healingTaken) {
        this.healingTaken = healingTaken;
    }

    public int getPoisonTick() {
        return this.poisonTick;
    }

    public void setPoisonTick(int poisonTick) {
        this.poisonTick = poisonTick;
    }

    public boolean isPlayerControlled() {
        return this.isPlayerControlled;
    }

    public void setPlayerControlled(boolean isPlayerControlled) {
        this.isPlayerControlled = isPlayerControlled;
    }

    public String getOwner() {
        return this.owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public int getMaxHealth() {
        return this.maxHealth;
    }

    public boolean isPoisonRemoved() {
        return this.poisonRemoved;
    }

    public void setPoisonRemoved(boolean poisonRemoved) {
        this.poisonRemoved = poisonRemoved;
    }

    public int getTargetId() {
        return this.targetId;
    }

    public int getOpponentTargetId() {
        return this.opponentTargetId;
    }

    public void setOpponentTargetId(int targetId) {
        this.opponentTargetId = targetId;
    }

    public void setTargetId(int targetId) {
        this.targetId = targetId;
    }

    public int getDamageDone() {
        return this.damageDone;
    }

    public void setDamageDone(int damageDone) {
        this.damageDone = damageDone;
    }

    public int getHealingDone() {
        return this.healingDone;
    }

    public void setHealingDone(int healingDone) {
        this.healingDone = healingDone;
    }

    public void setTargeted(boolean targeted) {
    }
}
