package com.linkmon.controller;

import com.badlogic.gdx.Gdx;
import com.linkmon.eventmanager.screen.ScreenEvent;
import com.linkmon.eventmanager.screen.ScreenListener;
import com.linkmon.model.aonevonebattle.moves.MoveFactory;
import com.linkmon.model.aonevonebattle.moves.OneVMove;
import com.linkmon.model.gameobject.GameObject;
import com.linkmon.model.linkmon.LinkmonExtraComponents;
import com.linkmon.model.linkmon.LinkmonMoveComponent;
import com.linkmon.model.linkmon.LinkmonStatsComponent;
import com.linkmon.model.linkmon.LinkmonStatusComponent;
import com.linkmon.view.screens.interfaces.ILinkmonStats;
import com.linkmon.view.screens.interfaces.IMovesScreen;

/* JADX INFO: loaded from: classes.dex */
public class LinkmonController implements ScreenListener {
    private GameObject linkmon;

    public LinkmonController(GameObject linkmon) {
        this.linkmon = linkmon;
    }

    public void getLinkmonMoves(IMovesScreen window) {
        LinkmonMoveComponent moves = ((LinkmonExtraComponents) this.linkmon.getExtraComponents()).getMoves();
        OneVMove move1 = MoveFactory.getMoveFromId(moves.getMove1());
        OneVMove move2 = MoveFactory.getMoveFromId(moves.getMove2());
        OneVMove move3 = MoveFactory.getMoveFromId(moves.getMove3());
        window.setLinkmonMoves(move1.getId(), move1.getName(), move1.getType(), 0, move1.getDamage(), 0, move1.getEnergy(), move1.getStatusEffect().toString());
        window.setLinkmonMoves(move2.getId(), move2.getName(), move2.getType(), 0, move2.getDamage(), 0, move2.getEnergy(), move2.getStatusEffect().toString());
        window.setLinkmonMoves(move3.getId(), move3.getName(), move3.getType(), 0, move3.getDamage(), 0, move3.getEnergy(), move3.getStatusEffect().toString());
    }

    public void getChoosableMoves(IMovesScreen window, float id) {
        for (int i = 51; i < 59; i++) {
            OneVMove move = MoveFactory.getMoveFromId(i);
            if (move != null) {
                window.setChoosableMoves(move.getId(), move.getName(), move.getType(), 0, move.getDamage(), 0, move.getEnergy(), move.getStatusEffect().toString());
            }
        }
    }

    public void getChoosableMoves(IMovesScreen window, int slot) {
        Gdx.app.log("LINKMONCONTROLLER", "Getting Moves");
        for (int i = 51; i < 88; i++) {
            OneVMove move = MoveFactory.getMoveFromId(i);
            if (move != null) {
                window.setChoosableMoves(move.getId(), move.getName(), move.getType(), 0, move.getDamage(), 0, move.getEnergy(), move.getStatusEffect().toString());
            }
        }
    }

    public void swapMove(int oldMove, int newMove) {
        LinkmonMoveComponent moves = ((LinkmonExtraComponents) this.linkmon.getExtraComponents()).getMoves();
        moves.swapMove(oldMove, newMove);
    }

    public void getLinkmonStats(ILinkmonStats window) {
        LinkmonStatsComponent stats = ((LinkmonExtraComponents) this.linkmon.getExtraComponents()).getStats();
        LinkmonStatusComponent status = ((LinkmonExtraComponents) this.linkmon.getExtraComponents()).getStatus();
        window.getLinkmonStats(this.linkmon.getId(), stats.getHealth(), stats.getAttack(), stats.getDefense(), stats.getSpeed(), 0, status.getBirthDate(), stats.getRank());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.linkmon.eventmanager.screen.ScreenListener
    public boolean onNotify(ScreenEvent event) {
        switch (event.eventId) {
            case 2:
                getLinkmonStats((ILinkmonStats) event.screen);
                return false;
            case 7:
            default:
                return false;
            case 11:
                getLinkmonMoves((IMovesScreen) event.screen);
                return false;
            case 12:
                getChoosableMoves((IMovesScreen) event.screen, event.value);
                return false;
            case 13:
                swapMove(event.value, event.value2);
                return false;
        }
    }

    public int getHungerLevel() {
        return ((LinkmonExtraComponents) this.linkmon.getExtraComponents()).getStatus().getHungerLevel();
    }

    public int getHappyLevel() {
        return ((LinkmonExtraComponents) this.linkmon.getExtraComponents()).getStatus().getHappyLevel();
    }

    public void evolve() {
        ((LinkmonExtraComponents) this.linkmon.getExtraComponents()).getEvolutionComponent().evolve(this.linkmon);
    }

    public void setLinkmon(GameObject linkmon) {
        this.linkmon = linkmon;
    }

    public long getLastPoop() {
        return ((LinkmonExtraComponents) this.linkmon.getExtraComponents()).getPoopComponent().getLastPooped();
    }

    public void setHungerLevel(int hungerLevel) {
        ((LinkmonExtraComponents) this.linkmon.getExtraComponents()).getStatus().setHungerLevel(hungerLevel);
    }

    public void setDirtyLevel(int level) {
        ((LinkmonExtraComponents) this.linkmon.getExtraComponents()).getStatus().setDirtyLevel(level);
    }

    public boolean isAsleep() {
        return ((LinkmonExtraComponents) this.linkmon.getExtraComponents()).getStatus().isAsleep();
    }

    public void setLastPooped(long newLastPooped) {
        ((LinkmonExtraComponents) this.linkmon.getExtraComponents()).getPoopComponent().setLastPooped(newLastPooped);
    }

    public int getPoopCount() {
        return ((LinkmonExtraComponents) this.linkmon.getExtraComponents()).getPoopComponent().getPoopList().size();
    }

    public long getLastHappy() {
        return ((LinkmonExtraComponents) this.linkmon.getExtraComponents()).getStatus().getLastHappyTime();
    }

    public long getLastHunger() {
        return ((LinkmonExtraComponents) this.linkmon.getExtraComponents()).getStatus().getLastHungerTime();
    }

    public long getBirthNano() {
        return ((LinkmonExtraComponents) this.linkmon.getExtraComponents()).getStatus().getBirthDate().getNano();
    }

    public long getLastDirty() {
        return ((LinkmonExtraComponents) this.linkmon.getExtraComponents()).getStatus().getLastDirtyTime();
    }

    public int getTotalCareMistakes() {
        return ((LinkmonExtraComponents) this.linkmon.getExtraComponents()).getStatus().getTotalCareMistakes();
    }

    public boolean isDead() {
        return ((LinkmonExtraComponents) this.linkmon.getExtraComponents()).getStatus().isDead();
    }
}
