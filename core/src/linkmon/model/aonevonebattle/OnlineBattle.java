package com.linkmon.model.aonevonebattle;

import com.badlogic.gdx.Gdx;
import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.model.ModelEvent;
import com.linkmon.helpers.Timer;
import com.linkmon.model.Player;
import com.linkmon.model.World;
import com.linkmon.model.aonevonebattle.moves.MoveFactory;
import com.linkmon.model.battles.BattleWorld;
import com.linkmon.model.components.libgdx.LibgdxRenderingComponent;
import com.linkmon.model.gameobject.GameObject;

/* JADX INFO: loaded from: classes.dex */
public class OnlineBattle extends OneVOneBattle {
    int playerHealth = 0;
    int opponentHealth = 0;
    int playerEnergy = 25;
    int opponentEnergy = 25;
    int playerDamage = 0;
    int opponentDamage = 0;
    int playerHealing = 0;
    int opponentHealing = 0;
    boolean playerSleep = false;
    boolean opponentSleep = false;
    boolean playerDarkness = false;
    boolean opponentDarkness = false;
    boolean playerStunned = false;
    boolean opponentStunned = false;
    boolean playerMissed = false;
    boolean opponentMissed = false;
    int playerMove = 0;
    int opponentMove = 0;
    int playerMoveId = 0;
    int opponentMoveId = 0;
    int playerFirst = 0;
    boolean win = false;

    public void updateBattle(int myHealth, int mydamage, int myMove, int myMiss, int myEnergy, int myHealing, int mySleep, int myDarkness, int myStun, int oppHealth, int oppDamage, int oppMove, int oppMiss, int oppEnergy, int oppHealing, int oppSleep, int oppDarkness, int oppStun, int playerFirst) {
        Gdx.app.log("OnlineBattle", "updateBattle");
        this.playerHealth = myHealth;
        this.opponentHealth = oppHealth;
        this.playerEnergy = myEnergy;
        this.opponentEnergy = oppEnergy;
        this.playerDamage = mydamage;
        this.opponentDamage = oppDamage;
        this.playerHealing = myHealing;
        this.opponentHealing = oppHealing;
        this.playerMove = myMove;
        this.opponentMove = oppMove;
        this.playerFirst = playerFirst;
        if (mySleep == 1) {
            this.playerSleep = true;
        } else {
            this.playerSleep = false;
        }
        if (oppSleep == 1) {
            this.opponentSleep = true;
        } else {
            this.opponentSleep = false;
        }
        if (myDarkness == 1) {
            this.playerDarkness = true;
        } else {
            this.playerDarkness = false;
        }
        if (oppDarkness == 1) {
            this.opponentDarkness = true;
        } else {
            this.opponentDarkness = false;
        }
        if (myStun == 1) {
            this.playerStunned = true;
        } else {
            this.playerStunned = false;
        }
        if (oppStun == 1) {
            this.opponentStunned = true;
        } else {
            this.opponentStunned = false;
        }
        if (myMiss == 1) {
            this.playerMissed = true;
        } else {
            this.playerMissed = false;
        }
        if (oppMiss == 1) {
            this.opponentMissed = true;
        } else {
            this.opponentMissed = false;
        }
        playRound();
    }

    @Override // com.linkmon.model.aonevonebattle.OneVOneBattle
    public void setupBattle(OnlineBattleLinkmon player, OnlineBattleLinkmon opponent, World world, EventManager eManager) {
        this.startOfTurnTimer = new Timer(1L, false);
        this.world = (BattleWorld) world;
        this.battleEnded = false;
        this.playingRound = false;
        this.p1 = new OneVOneBattleComponent(player, eManager);
        this.p2 = new OneVOneBattleComponent(opponent, eManager);
        this.player1 = new GameObject(player.getId(), 1, new OneVBattleRenderingComponent(), null, new OneVBattlePhysicsComponent(), this.p1);
        this.player1.setPosition(110.0f, 180.0f);
        this.player1.direction = 1;
        ((OneVBattlePhysicsComponent) this.player1.getPhysicsComponent()).setHomePositions(this.player1);
        ((LibgdxRenderingComponent) this.player1.getRenderer()).setUpdated(true);
        this.player2 = new GameObject(opponent.getId(), 1, new OneVBattleRenderingComponent(), null, new OneVBattlePhysicsComponent(), this.p2);
        this.player2.setPosition(1010.0f, 180.0f);
        this.player2.direction = -1;
        ((OneVBattlePhysicsComponent) this.player2.getPhysicsComponent()).setHomePositions(this.player2);
        ((LibgdxRenderingComponent) this.player2.getRenderer()).setUpdated(true);
        this.p1.setPlayer(this.player1);
        this.p1.setOpponent(this.player2);
        this.p2.setPlayer(this.player2);
        this.p2.setOpponent(this.player1);
        world.addObjectToWorld(this.player1);
        world.addObjectToWorld(this.player2);
        this.players = new OneVOneBattleComponent[2];
    }

    @Override // com.linkmon.model.aonevonebattle.OneVOneBattle, com.linkmon.model.aonevonebattle.IBattles
    public void playRound() {
        Gdx.app.log("OnlineBattle", "playRound - begin   PlayerFirst: " + this.playerFirst);
        if (this.playerFirst == 1) {
            this.players[0] = this.p1;
            this.players[1] = this.p2;
            preCalculateBattlePlayer(this.p1, this.p2);
            preCalculateBattleOpponent(this.p2, this.p1);
        } else {
            this.players[0] = this.p2;
            this.players[1] = this.p1;
            preCalculateBattleOpponent(this.p2, this.p1);
            preCalculateBattlePlayer(this.p1, this.p2);
        }
        this.playingRound = true;
        this.p1.setPlayingRound(this.playingRound);
        this.p2.setPlayingRound(this.playingRound);
        this.playerCounter = 0;
        this.startOfTurnTimer.start();
        this.startOfTurnTimer.restart();
    }

    private void preCalculateBattlePlayer(OneVOneBattleComponent current, OneVOneBattleComponent target) {
        current.setCurrentMove(MoveFactory.getMoveFromId(this.playerMove));
        current.getStatus().setDarkness(this.playerDarkness);
        current.getStatus().setAsleep(this.playerSleep);
        current.getStatus().setStunned(this.playerStunned);
        target.setDamage(this.playerDamage);
        Gdx.app.log("OnlineBattle", "playerDamage: " + this.playerDamage);
        target.setMiss(this.playerMissed);
    }

    private void preCalculateBattleOpponent(OneVOneBattleComponent current, OneVOneBattleComponent target) {
        current.setCurrentMove(MoveFactory.getMoveFromId(this.opponentMove));
        current.getStatus().setDarkness(this.opponentDarkness);
        current.getStatus().setAsleep(this.opponentSleep);
        current.getStatus().setStunned(this.opponentStunned);
        target.setDamage(this.opponentDamage);
        Gdx.app.log("OnlineBattle", "opponentDamage: " + this.opponentDamage);
        target.setMiss(this.opponentMissed);
    }

    @Override // com.linkmon.model.aonevonebattle.OneVOneBattle, com.linkmon.model.aonevonebattle.IBattles
    public void checkWin() {
        if (this.p1.getHealth() < 1) {
            this.battleEnded = true;
            this.world.geteManager().notify(new ModelEvent(41, 1));
            this.win = false;
        } else if (this.p2.getHealth() < 1) {
            this.battleEnded = true;
            this.world.geteManager().notify(new ModelEvent(41, 0));
            this.win = true;
        }
    }

    @Override // com.linkmon.model.aonevonebattle.OneVOneBattle, com.linkmon.model.aonevonebattle.IBattles
    public BattleWorld getWorld() {
        return this.world;
    }

    @Override // com.linkmon.model.aonevonebattle.OneVOneBattle, com.linkmon.model.aonevonebattle.IBattles
    public void update() {
        if (!this.battleEnded) {
            if (this.p1 != null) {
                this.p1.update(this.player1);
                this.p2.update(this.player2);
            }
            if (this.playingRound) {
                checkWin();
                if (this.playerCounter < 2) {
                    if (this.startOfTurnTimer.checkTimer() || this.playerCounter == 0) {
                        if (!this.players[this.playerCounter].isPlayingTurn()) {
                            this.players[this.playerCounter].setCycleWornOffMessages(true);
                            if (this.players[this.playerCounter] == this.p2) {
                                playTurn(this.p2, this.p1);
                            } else {
                                playTurn(this.p1, this.p2);
                            }
                        } else if (this.players[this.playerCounter].isMoveEnded() && this.players[this.playerCounter].isPlayingTurn()) {
                            this.players[this.playerCounter].setPlayingTurn(false);
                            this.startOfTurnTimer.restart();
                            this.playerCounter++;
                        }
                        if (this.playerCounter == 2) {
                            this.playingRound = false;
                            this.p1.setPlayingRound(this.playingRound);
                            this.p2.setPlayingRound(this.playingRound);
                            this.world.geteManager().notify(new ModelEvent(43));
                        }
                    }
                }
            }
        }
    }

    private void playTurn(OneVOneBattleComponent current, OneVOneBattleComponent target) {
        current.setPlayingTurn(true);
        current.setMoveEnded(false);
        if (!current.isMoveEnded()) {
            current.playTurn();
        }
    }

    @Override // com.linkmon.model.aonevonebattle.OneVOneBattle
    public void AISetMove() {
        int choice = (int) Math.ceil(Math.random() * 4.0d);
        this.p2.setCurrentMove(choice);
    }

    @Override // com.linkmon.model.aonevonebattle.OneVOneBattle
    public GameObject getPlayer() {
        return this.player1;
    }

    @Override // com.linkmon.model.aonevonebattle.OneVOneBattle
    public int getOpponentBattleId() {
        return this.opponentBattleId;
    }

    @Override // com.linkmon.model.aonevonebattle.OneVOneBattle
    public void setOpponentBattleId(int opponentId) {
        this.opponentBattleId = opponentId;
    }

    @Override // com.linkmon.model.aonevonebattle.OneVOneBattle
    public GameObject getOpponent() {
        return this.player2;
    }

    @Override // com.linkmon.model.aonevonebattle.OneVOneBattle
    public void setPlayer(Player player) {
        this.player = player;
    }

    public boolean getWin() {
        return this.win;
    }
}
