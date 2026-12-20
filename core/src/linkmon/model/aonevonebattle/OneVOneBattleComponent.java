package com.linkmon.model.aonevonebattle;

import com.badlogic.gdx.Gdx;
import com.linkmon.controller.services.particlesystem.ParticleIds;
import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.model.ModelEvent;
import com.linkmon.helpers.Timer;
import com.linkmon.model.CryoLinkmon;
import com.linkmon.model.aonevonebattle.moves.DefendMoveAction;
import com.linkmon.model.aonevonebattle.moves.IMove;
import com.linkmon.model.aonevonebattle.moves.MoveFactory;
import com.linkmon.model.aonevonebattle.moves.OneVMove;
import com.linkmon.model.components.IExtraComponents;
import com.linkmon.model.gameobject.GameObject;
import com.linkmon.model.gameobject.textobject.TextPhysicsComponent;
import com.linkmon.model.gameobject.textobject.TextRenderingComponent;
import com.linkmon.model.linkmon.LinkmonElementalType;
import com.linkmon.model.linkmon.LinkmonExtraComponents;
import com.linkmon.model.linkmon.LinkmonMoveComponent;
import com.linkmon.model.linkmon.LinkmonStatsComponent;
import com.linkmon.model.linkmon.animations.AnimationStateDodge;
import com.linkmon.model.linkmon.animations.AnimationStateSleeping;
import com.linkmon.model.linkmon.animations.AnimationStateTakeDamage;
import com.linkmon.view.HelpText;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class OneVOneBattleComponent implements IExtraComponents {
    private int attack;
    private IMove currentMove;
    private boolean cycleMessages;
    private boolean cycleWornOffMessages;
    private int damageTaken;
    private IMove defend;
    private int defense;
    EventManager eManager;
    private List<String> effectAppliedMessages;
    private List<String> effectWornOffMessages;
    private int energy;
    private boolean healing;
    private int healingTaken;
    private int health;
    private int id;
    private boolean isDefending;
    private List<GameObject> items;
    private int maxEnergy;
    private int maxHealth;
    private Timer messageTimer;
    private boolean missed;
    private IMove move1;
    private IMove move2;
    private IMove move3;
    private boolean moveEnded;
    private GameObject opponent;
    private GameObject player;
    private String playerName;
    private boolean playingRound;
    private boolean playingTurn;
    private int rank;
    private int speed;
    private OneVStatusComponent status;
    private boolean turnEnded;
    private int type;

    public OneVOneBattleComponent(GameObject linkmon, EventManager eManager) {
        this.energy = 25;
        this.maxEnergy = 50;
        this.isDefending = false;
        this.healing = false;
        this.damageTaken = 0;
        this.healingTaken = 0;
        this.missed = false;
        this.playingTurn = false;
        this.moveEnded = true;
        this.turnEnded = true;
        this.playingRound = false;
        LinkmonStatsComponent stats = ((LinkmonExtraComponents) linkmon.getExtraComponents()).getStats();
        LinkmonMoveComponent moves = ((LinkmonExtraComponents) linkmon.getExtraComponents()).getMoves();
        this.id = linkmon.getId();
        this.health = stats.getHealth();
        this.attack = stats.getAttack();
        this.defense = stats.getDefense();
        this.speed = stats.getSpeed();
        this.move1 = MoveFactory.getMoveFromId(moves.getMove1());
        this.move2 = MoveFactory.getMoveFromId(moves.getMove2());
        this.move3 = MoveFactory.getMoveFromId(moves.getMove3());
        this.defend = new OneVMove(9, 1, 0, 0, 10, "Defend", new DefendMoveAction(), null);
        this.rank = stats.getRank();
        this.playerName = HelpText.MINIGAME_HELP;
        this.eManager = eManager;
        this.type = LinkmonElementalType.getType(this.id);
        this.maxHealth = stats.getHealth();
        this.items = new ArrayList();
        this.currentMove = this.move1;
        this.status = new OneVStatusComponent(this);
        this.effectAppliedMessages = new ArrayList();
        this.effectWornOffMessages = new ArrayList();
        this.messageTimer = new Timer(1L, false);
        this.messageTimer.start();
    }

    public OneVOneBattleComponent(CryoLinkmon linkmon, EventManager eManager) {
        this.energy = 25;
        this.maxEnergy = 50;
        this.isDefending = false;
        this.healing = false;
        this.damageTaken = 0;
        this.healingTaken = 0;
        this.missed = false;
        this.playingTurn = false;
        this.moveEnded = true;
        this.turnEnded = true;
        this.playingRound = false;
        this.id = linkmon.getId();
        this.health = linkmon.getHealth();
        this.attack = linkmon.getAttack();
        this.defense = linkmon.getDefense();
        this.speed = linkmon.getSpeed();
        this.move1 = MoveFactory.getMoveFromId(linkmon.getMove1());
        this.move2 = MoveFactory.getMoveFromId(linkmon.getMove2());
        this.move3 = MoveFactory.getMoveFromId(linkmon.getMove3());
        this.defend = new OneVMove(9, 1, 0, 0, 10, "Defend", new DefendMoveAction(), null);
        this.rank = linkmon.getRank();
        this.playerName = HelpText.MINIGAME_HELP;
        this.eManager = eManager;
        this.type = LinkmonElementalType.getType(this.id);
        this.maxHealth = linkmon.getHealth();
        this.items = new ArrayList();
        this.currentMove = this.move1;
        this.status = new OneVStatusComponent(this);
        this.effectAppliedMessages = new ArrayList();
        this.effectWornOffMessages = new ArrayList();
        this.messageTimer = new Timer(1L, false);
        this.messageTimer.start();
    }

    public OneVOneBattleComponent(OnlineBattleLinkmon linkmon, EventManager eManager) {
        this.energy = 25;
        this.maxEnergy = 50;
        this.isDefending = false;
        this.healing = false;
        this.damageTaken = 0;
        this.healingTaken = 0;
        this.missed = false;
        this.playingTurn = false;
        this.moveEnded = true;
        this.turnEnded = true;
        this.playingRound = false;
        this.id = linkmon.getId();
        this.health = linkmon.getHealth();
        this.attack = linkmon.getAttack();
        this.defense = linkmon.getDefense();
        this.speed = linkmon.getSpeed();
        this.move1 = MoveFactory.getMoveFromId(linkmon.getMove1());
        this.move2 = MoveFactory.getMoveFromId(linkmon.getMove2());
        this.move3 = MoveFactory.getMoveFromId(linkmon.getMove3());
        this.defend = new OneVMove(9, 1, 0, 0, 10, "Defend", new DefendMoveAction(), null);
        this.playerName = HelpText.MINIGAME_HELP;
        this.eManager = eManager;
        this.type = LinkmonElementalType.getType(this.id);
        this.maxHealth = linkmon.getHealth();
        this.items = new ArrayList();
        this.currentMove = this.move1;
        this.status = new OneVStatusComponent(this);
        this.effectAppliedMessages = new ArrayList();
        this.effectWornOffMessages = new ArrayList();
        this.messageTimer = new Timer(1L, false);
        this.messageTimer.start();
    }

    public GameObject getPlayer() {
        return this.player;
    }

    public void setPlayer(GameObject object) {
        this.player = object;
    }

    public void setOpponent(GameObject object) {
        this.opponent = object;
    }

    public void updateHealth() {
        if (this.missed) {
            addTextObject("Miss", "White");
            this.damageTaken = 0;
            this.missed = false;
            if (!(((OneVBattleRenderingComponent) this.player.getRenderer()).getAnimationComponent().getState() instanceof AnimationStateDodge)) {
                ((OneVBattleRenderingComponent) this.player.getRenderer()).getAnimationComponent().setState(new AnimationStateDodge(((OneVBattleRenderingComponent) this.player.getRenderer()).getAnimationComponent()));
            }
        } else if (this.damageTaken > 0) {
            if (this.isDefending) {
                addTextObject("-" + this.damageTaken + "(" + this.damageTaken + ")", "Red");
                this.eManager.notify(new ModelEvent(100, ParticleIds.BOUNCE, this.player.getX() + this.player.getHalfWidth(), this.player.getY() + this.player.getHalfHeight()));
            } else {
                addTextObject("-" + this.damageTaken, "Red");
            }
            this.health -= this.damageTaken;
            this.damageTaken = 0;
            if (this.health < 0) {
                this.health = 0;
            }
            if (!(((OneVBattleRenderingComponent) this.player.getRenderer()).getAnimationComponent().getState() instanceof AnimationStateTakeDamage)) {
                ((OneVBattleRenderingComponent) this.player.getRenderer()).getAnimationComponent().setState(new AnimationStateTakeDamage(((OneVBattleRenderingComponent) this.player.getRenderer()).getAnimationComponent()));
            }
        }
        this.eManager.notify(new ModelEvent(44));
    }

    public void updateHealing() {
        if (this.healingTaken > 0) {
            addTextObject("+" + this.healingTaken, "Green");
            this.health += this.healingTaken;
            this.healingTaken = 0;
            if (this.health > this.maxHealth) {
                this.health = this.maxHealth;
            }
        }
        this.eManager.notify(new ModelEvent(44));
    }

    private void addTextObject(String text, String color) {
        GameObject textObject = new GameObject(0, 0, new TextRenderingComponent(), null, new TextPhysicsComponent(), null);
        textObject.setPosition(this.player.getX() + this.player.getHalfWidth(), this.player.getY() + this.player.getHeight());
        ((TextRenderingComponent) textObject.getRenderer()).setColor(color);
        ((TextRenderingComponent) textObject.getRenderer()).setText(text);
        textObject.getPhysicsComponent().setMoveTo(textObject.getX(), textObject.getY() + 50.0f);
        this.player.getWorld().addObjectToWorld(textObject);
    }

    public void addEnergy(int energy) {
        setEnergy(energy);
    }

    public void setDamage(int damage) {
        this.damageTaken = damage;
    }

    public boolean missCheck(float oppSpeed) {
        return Math.random() <= ((double) (0.1f * (((float) this.speed) / oppSpeed)));
    }

    public void setMiss(boolean missed) {
        this.missed = missed;
    }

    public void playTurn() {
        this.isDefending = false;
        this.moveEnded = false;
        this.turnEnded = false;
        if (this.currentMove.getId() == 9) {
            this.isDefending = true;
        }
        this.currentMove.useMove(this.player, this.opponent);
    }

    public boolean isDefending() {
        return this.isDefending;
    }

    public void setDefending(boolean isDefending) {
        this.isDefending = isDefending;
    }

    public int getHealth() {
        return this.health;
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

    public IMove getCurrentMove() {
        return this.currentMove;
    }

    public IMove getMove1() {
        return this.move1;
    }

    public IMove getMove2() {
        return this.move2;
    }

    public IMove getMove3() {
        return this.move3;
    }

    public boolean setCurrentMove(int choice) {
        if (choice == 1) {
            this.currentMove = this.move1;
        } else if (choice == 2) {
            this.currentMove = this.move2;
        } else if (choice == 3) {
            this.currentMove = this.move3;
        } else if (choice == 4) {
            this.currentMove = this.defend;
        }
        return checkEnergy(this.currentMove.getEnergy());
    }

    public void setCurrentMove(OneVMove oneVMove) {
        this.currentMove = oneVMove;
    }

    public boolean checkEnergy(int energy) {
        return this.energy + energy >= 0;
    }

    @Override // com.linkmon.model.components.IExtraComponents
    public void update(GameObject object) {
        if (this.playingTurn && !this.moveEnded) {
            this.currentMove.update(object);
            if (!getStatus().isDarkness()) {
                ((OneVBattleRenderingComponent) getPlayer().getRenderer()).clearContinuousEffect();
            }
        } else if (this.playingTurn && !this.turnEnded && this.moveEnded) {
            this.turnEnded = true;
            ((OneVOneBattleComponent) this.opponent.getExtraComponents()).setCycleMessages(true);
            if (((OneVOneBattleComponent) this.opponent.getExtraComponents()).getStatus().isDarkness()) {
                ((OneVBattleRenderingComponent) this.opponent.getRenderer()).setContinuousParticleEffect(ParticleIds.DARKNESS, this.opponent.getX() + this.opponent.getHalfWidth(), this.opponent.getY() + (this.opponent.getHalfHeight() / 2.0f));
            }
            if (((OneVOneBattleComponent) this.opponent.getExtraComponents()).getStatus().isAsleep()) {
                Gdx.app.log("OneVOneBattleComp", "Setting opponent SLEEP");
                if (!(((OneVBattleRenderingComponent) this.opponent.getRenderer()).getAnimationComponent().getState() instanceof AnimationStateSleeping)) {
                    ((OneVBattleRenderingComponent) this.opponent.getRenderer()).getAnimationComponent().setState(new AnimationStateSleeping(((OneVBattleRenderingComponent) this.opponent.getRenderer()).getAnimationComponent()));
                }
            }
        }
        this.cycleMessages = cycleEffectMessages(this.effectAppliedMessages, this.cycleMessages);
        this.cycleWornOffMessages = cycleEffectMessages(this.effectWornOffMessages, this.cycleWornOffMessages);
    }

    public void addWornOffMessage(String message) {
        this.effectWornOffMessages.add(message);
    }

    public void setCycleWornOffMessages(boolean cycleWornOffMessages) {
        this.cycleWornOffMessages = cycleWornOffMessages;
    }

    private boolean cycleEffectMessages(List<String> messages, boolean cycleMessages) {
        if (!cycleMessages) {
            return false;
        }
        if (messages.isEmpty() || !this.messageTimer.checkTimer()) {
            return false;
        }
        addTextObject(messages.get(0), "None");
        messages.remove(0);
        this.messageTimer.restart();
        return true;
    }

    public void addEffectAppliedMessage(String message) {
        this.effectAppliedMessages.add(message);
    }

    public void setCycleMessages(boolean cycleMessages) {
        this.cycleMessages = cycleMessages;
    }

    public void setPlayingTurn(boolean value) {
        this.playingTurn = value;
    }

    public boolean isPlayingTurn() {
        return this.playingTurn;
    }

    public int getEnergy() {
        return this.energy;
    }

    public void setEnergy(int energy) {
        if (energy > 0) {
            addTextObject("Energy +" + energy, "Green");
        }
        this.energy += energy;
        if (this.energy > this.maxEnergy) {
            this.energy = this.maxEnergy;
        }
        this.eManager.notify(new ModelEvent(44));
    }

    public boolean isMoveEnded() {
        return this.moveEnded;
    }

    public void setMoveEnded(boolean moveEnded) {
        this.moveEnded = moveEnded;
    }

    public void setHealing(int healAmount) {
        this.healingTaken = healAmount;
        this.healing = true;
    }

    public OneVStatusComponent getStatus() {
        return this.status;
    }

    public boolean missed() {
        return this.missed;
    }

    public void setPlayingRound(boolean playing) {
        this.playingRound = playing;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int type) {
        this.type = type;
    }
}
