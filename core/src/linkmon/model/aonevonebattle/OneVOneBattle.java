package com.linkmon.model.aonevonebattle;

import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.model.ModelEvent;
import com.linkmon.helpers.Timer;
import com.linkmon.model.CryoLinkmon;
import com.linkmon.model.Player;
import com.linkmon.model.World;
import com.linkmon.model.battles.BattleWorld;
import com.linkmon.model.components.libgdx.LibgdxRenderingComponent;
import com.linkmon.model.gameobject.GameObject;

/* JADX INFO: loaded from: classes.dex */
public class OneVOneBattle implements IBattles {
    protected int opponentBattleId;
    protected OneVOneBattleComponent p1;
    protected OneVOneBattleComponent p2;
    protected Player player;
    protected GameObject player1;
    protected GameObject player2;
    protected OneVOneBattleComponent[] players;
    protected Timer startOfTurnTimer;
    protected BattleWorld world;
    protected int playerCounter = 0;
    protected boolean playingRound = false;
    protected boolean battleEnded = false;
    boolean usingItem = false;

    public void setupBattle(CryoLinkmon player, GameObject opponent, World world, EventManager eManager) {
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
        if (this.p1.getSpeed() > this.p2.getSpeed()) {
            this.players[0] = this.p1;
            this.players[1] = this.p2;
        } else {
            this.players[0] = this.p2;
            this.players[1] = this.p1;
        }
    }

    @Override // com.linkmon.model.aonevonebattle.IBattles
    public void setupBattle(GameObject player, GameObject opponent, World world, EventManager eManager) {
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
        if (this.p1.getSpeed() > this.p2.getSpeed()) {
            this.players[0] = this.p1;
            this.players[1] = this.p2;
        } else {
            this.players[0] = this.p2;
            this.players[1] = this.p1;
        }
    }

    @Override // com.linkmon.model.aonevonebattle.IBattles
    public void playRound() {
        AISetMove();
        if (this.players[0].getCurrentMove().getId() == 9) {
            this.players[0].setDefending(true);
        }
        preCalculateBattle(this.players[0], this.players[1]);
        preCalculateBattle(this.players[1], this.players[0]);
        this.playingRound = true;
        this.p1.setPlayingRound(this.playingRound);
        this.p2.setPlayingRound(this.playingRound);
        this.playerCounter = 0;
        this.startOfTurnTimer.start();
        this.startOfTurnTimer.restart();
    }

    private void preCalculateBattle(OneVOneBattleComponent current, OneVOneBattleComponent target) {
        current.getStatus().preMoveChecks();
        target.setDamage((int) (DamageFormula.damage(1, current.getAttack(), target.getDefense(), current.getCurrentMove().getDamage(), target.isDefending(), target.getType(), current.getCurrentMove().getType()) * current.getStatus().getStunnedPercent()));
        target.setMiss(target.missCheck(current.getSpeed() * current.getStatus().getDarknessPercent()));
        if (current.getCurrentMove().getStatusEffect() != null && !target.missed() && current.getStatus().roll(current.getCurrentMove().getStatusEffect().getChance())) {
            current.getCurrentMove().applyStatusEffect(target.getStatus());
        }
    }

    @Override // com.linkmon.model.aonevonebattle.IBattles
    public void checkWin() {
        if (this.p1.getHealth() < 1) {
            this.battleEnded = true;
            this.world.geteManager().notify(new ModelEvent(41, 1));
        } else if (this.p2.getHealth() < 1) {
            this.battleEnded = true;
            this.world.geteManager().notify(new ModelEvent(41, 0));
            this.player.addBattleTowerFlag(this.opponentBattleId);
        }
    }

    @Override // com.linkmon.model.aonevonebattle.IBattles
    public BattleWorld getWorld() {
        return this.world;
    }

    @Override // com.linkmon.model.aonevonebattle.IBattles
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
                                playTurn(this.p2);
                            } else {
                                playTurn(this.p1);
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

    private void playTurn(OneVOneBattleComponent current) {
        current.setPlayingTurn(true);
        current.setMoveEnded(false);
        if (!current.isMoveEnded()) {
            current.playTurn();
        }
    }

    public void AISetMove() {
        int choice = (int) Math.ceil(Math.random() * 4.0d);
        this.p2.setCurrentMove(choice);
    }

    public GameObject getPlayer() {
        return this.player1;
    }

    public int getOpponentBattleId() {
        return this.opponentBattleId;
    }

    public void setOpponentBattleId(int opponentId) {
        this.opponentBattleId = opponentId;
    }

    public GameObject getOpponent() {
        return this.player2;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public void setupBattle(OnlineBattleLinkmon player, OnlineBattleLinkmon opponent, World world, EventManager eManager) {
    }
}
