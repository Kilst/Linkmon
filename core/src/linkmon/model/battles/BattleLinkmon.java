package com.linkmon.model.battles;

import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.model.ModelEvent;
import com.linkmon.model.aonevonebattle.DamageFormula;
import com.linkmon.model.gameobject.GameObject;
import com.linkmon.model.linkmon.LinkmonExtraComponents;
import com.linkmon.model.linkmon.LinkmonMoveComponent;
import com.linkmon.model.linkmon.LinkmonStatsComponent;
import com.linkmon.model.linkmon.Move;
import com.linkmon.view.HelpText;

/* JADX INFO: loaded from: classes.dex */
public class BattleLinkmon {
    private int attack;
    private IBattle battle;
    private Move currentMove;
    private int damageTaken;
    private int defense;
    private EventManager eManager;
    private int health;
    private int id;
    private boolean isDead;
    private boolean isDefending;
    private boolean isPlayerControlled;
    private boolean isPoisoned;
    private int maxHealth;
    private int move1;
    private int move2;
    private int move3;
    private String owner;
    private String playerName;
    private int poisonDamageTaken;
    private boolean poisonRemoved;
    private int poisonTick;
    private int rank;
    private int speed;
    private BattleLinkmon target;
    public boolean updated;
    private int energy = 25;
    private final int maxEnergy = 50;

    public BattleLinkmon(int linkmonId, int attack, int defense, int speed, int move1Id, int move2Id, int health, String playerName) {
        this.id = linkmonId;
        this.attack = attack;
        this.defense = defense;
        this.speed = speed;
        this.move1 = move1Id;
        this.move2 = move2Id;
        this.health = health;
        this.playerName = playerName;
        this.maxHealth = health;
    }

    public int getLinkmonId() {
        return this.id;
    }

    public BattleLinkmon(GameObject linkmon) {
        LinkmonStatsComponent stats = ((LinkmonExtraComponents) linkmon.getExtraComponents()).getStats();
        LinkmonMoveComponent moves = ((LinkmonExtraComponents) linkmon.getExtraComponents()).getMoves();
        this.id = linkmon.getId();
        this.health = stats.getHealth();
        this.attack = stats.getAttack();
        this.defense = stats.getDefense();
        this.speed = stats.getSpeed();
        this.move1 = moves.getMove1();
        this.move2 = moves.getMove2();
        this.move3 = moves.getMove3();
        this.rank = stats.getRank();
        this.playerName = HelpText.MINIGAME_HELP;
        this.eManager = linkmon.getWorld().geteManager();
        this.maxHealth = stats.getHealth();
    }

    public int getHealth() {
        return this.health;
    }

    public void setHealth(int health) {
        this.health = health;
        if (this.health < 0) {
            this.health = 0;
        }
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

    public int getMove3() {
        return this.move3;
    }

    public String toString() {
        return "Fireboy " + this.id;
    }

    public int getEnergy() {
        return this.energy;
    }

    public void setEnergy(int energy) {
        this.energy = energy;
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
    }

    public Move getCurrentMove() {
        return this.currentMove;
    }

    public void setCurrentMove(Move currentMove) {
        this.currentMove = currentMove;
    }

    public BattleLinkmon getTarget() {
        return this.target;
    }

    public void setTarget(BattleLinkmon target) {
        this.target = target;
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

    public void playTurn() {
        if (!isDead()) {
            setDefending(false);
            if (isPoisoned()) {
                if ((Math.random() * 50.0d) + ((double) (getPoisonTick() * 10)) > 80) {
                    setPoisoned(false);
                    this.poisonRemoved = true;
                } else {
                    setPoisonDamageTaken(DamageFormula.poisonDamage(1, getPoisonTick(), 30));
                    setPoisonTick(getPoisonTick() + 1);
                }
            }
            if (getCurrentMove().getType() == 0) {
                setDefending(true);
            } else if (getCurrentMove().getType() == 3) {
                this.target.setPoisoned(true);
            }
            this.target.setHealth(this.target.getHealth() - this.target.getDamageTaken());
            if (this.isPoisoned) {
                setHealth(getHealth() - getPoisonDamageTaken());
            }
        }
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
}
