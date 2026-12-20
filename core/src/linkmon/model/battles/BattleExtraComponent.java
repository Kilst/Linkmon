package com.linkmon.model.battles;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.linkmon.eventmanager.model.ModelEvent;
import com.linkmon.model.MyVector2;
import com.linkmon.model.aonevonebattle.moves.OneVMove;
import com.linkmon.model.components.IExtraComponents;
import com.linkmon.model.components.libgdx.LibgdxRenderingComponent;
import com.linkmon.model.components.libgdx.LinkmonAnimationComponent;
import com.linkmon.model.gameobject.GameObject;
import com.linkmon.model.linkmon.LinkmonStatsComponent;
import com.linkmon.model.linkmon.Move;
import com.linkmon.model.linkmon.animations.battle.AnimationStateDamaged;
import com.linkmon.model.linkmon.animations.battle.AnimationStateDefend;
import com.linkmon.model.linkmon.animations.battle.AnimationStateHealed;
import com.linkmon.model.linkmon.animations.battle.AnimationStateWalkTo;

/* JADX INFO: loaded from: classes.dex */
public class BattleExtraComponent implements IExtraComponents {
    IBattle battle;
    LocalBattleLinkmon battleLinkmon;
    OneVMove currentMove;
    private int damageTaken;
    Move defend;
    private int healingTaken;
    boolean isPlayerControlled;
    private boolean isTargeted;
    GameObject linkmon;
    Move move1;
    Move move2;
    String owner;
    private boolean playingTurn;
    private int poisonDamageTaken;
    private float startX;
    private float startY;
    private BattleStatus status;
    GameObject target;
    private int energy = 15;
    public final int maxEnergy = 50;
    private boolean returnHome = false;
    LinkmonStatsComponent stats = new LinkmonStatsComponent();

    public BattleExtraComponent(LocalBattleLinkmon linkmon, boolean isPlayerControlled, IBattle battle) {
        this.stats.setHealth(linkmon.getHealth());
        this.stats.setMaxHealth(linkmon.getMaxHealth());
        this.stats.setAttack(linkmon.getAttack());
        this.stats.setDefense(linkmon.getDefense());
        this.stats.setSpeed(linkmon.getSpeed());
        this.isPlayerControlled = isPlayerControlled;
        this.battle = battle;
        this.status = new BattleStatus();
        this.battleLinkmon = linkmon;
    }

    public void playTurn() {
        Gdx.app.log("BattleExtraComponent", "Starting turn");
        this.battle.playTurn(this.battleLinkmon);
        if (isDead()) {
            Gdx.app.log("BattleExtraComponent", "Linkmon dead");
            setPlayingTurn(false);
            return;
        }
        Gdx.app.log("BattleExtraComponent", "Calculations finished!");
        this.target = this.battle.getLinkmonArray()[this.battleLinkmon.getOpponentTargetId()];
        Gdx.app.log("BattleExtraComponent", "TargetID: " + this.battleLinkmon.getOpponentTargetId() + "   " + this.target.getX());
        this.currentMove = this.battleLinkmon.getCurrentMove();
        setPlayingTurn(true);
        setDefending(false);
        this.status.setDefending(false);
        this.status.setAttacking(false);
        this.status.setCasting(false);
        if (isPoisoned()) {
            if (this.battleLinkmon.isPoisonRemoved()) {
                setPoisoned(this.battleLinkmon.isPoisoned());
                this.battleLinkmon.setPoisonRemoved(false);
                ((BattleLinkmonRenderingComponent) this.linkmon.getRenderer()).setParticleEffect(0, this.linkmon.getX() + (this.linkmon.getWidth() / 2.0f), this.linkmon.getY() + (this.linkmon.getHeight() / 2.0f));
            } else {
                ((BattleLinkmonRenderingComponent) this.linkmon.getRenderer()).setParticleEffect(112, this.linkmon.getX() + (this.linkmon.getWidth() / 2.0f), this.linkmon.getY() + (this.linkmon.getHeight() / 2.0f));
                setPoisonDamageTaken(this.battleLinkmon.getPoisonDamageTaken());
                setPoisonTick(this.battleLinkmon.getPoisonTick());
            }
        }
        if (this.battleLinkmon.getCurrentMove().getType() == 0) {
            setDefending(this.battleLinkmon.isDefending());
            LinkmonAnimationComponent linkmonAnim = (LinkmonAnimationComponent) ((LibgdxRenderingComponent) this.linkmon.getRenderer()).getAnimationComponent();
            linkmonAnim.setState(new AnimationStateDefend(linkmonAnim));
            return;
        }
        if (this.battleLinkmon.getCurrentMove().getType() == 3) {
            ((BattleExtraComponent) getTarget().getExtraComponents()).setPoisoned(this.battleLinkmon.getTarget().isPoisoned());
            this.status.setAttacking(true);
        } else if (this.battleLinkmon.getCurrentMove().getType() == 1) {
            this.status.setCasting(true);
            if (this.battleLinkmon.getCurrentMove().getId() == 1) {
                ((BattleExtraComponent) getTarget().getExtraComponents()).setHealingTaken(this.battleLinkmon.getTarget().getHealingTaken());
                Gdx.app.log("BattleExtraComponent", "HealingTaken: " + this.battleLinkmon.getTarget().getHealingTaken());
            } else {
                ((BattleExtraComponent) getTarget().getExtraComponents()).setDamageTaken(this.battleLinkmon.getTarget().getDamageTaken());
            }
        } else {
            this.status.setAttacking(true);
            ((BattleExtraComponent) getTarget().getExtraComponents()).setDamageTaken(this.battleLinkmon.getTarget().getDamageTaken());
        }
        LinkmonAnimationComponent linkmonAnim2 = (LinkmonAnimationComponent) ((LibgdxRenderingComponent) this.linkmon.getRenderer()).getAnimationComponent();
        MyVector2 linkmonMoveBy = new MyVector2(this.linkmon.direction * Input.Keys.NUMPAD_6, 0.0f);
        linkmonAnim2.setState(new AnimationStateWalkTo(linkmonAnim2, this.linkmon.getX() + linkmonMoveBy.x, this.linkmon.getY() + linkmonMoveBy.y, false));
        ((BattlePhysicsComponent) this.linkmon.getPhysicsComponent()).setMoveTo(this.linkmon.getX() + linkmonMoveBy.x, this.linkmon.getY() + linkmonMoveBy.y);
    }

    public void setLinkmon(GameObject object) {
        this.linkmon = object;
        setStartX(this.linkmon.getX());
        setStartY(this.linkmon.getY());
    }

    @Override // com.linkmon.model.components.IExtraComponents
    public void update(GameObject object) {
    }

    public boolean isPlayerControlled() {
        return this.isPlayerControlled;
    }

    public void setCurrentMove(OneVMove move) {
        this.currentMove = move;
    }

    public void setTarget(GameObject target) {
        this.target = target;
    }

    public boolean isDead() {
        this.stats.setHealth(this.battleLinkmon.getHealth());
        if (this.stats.getHealth() < 1 && !this.status.isDead()) {
            this.linkmon.getWorld().geteManager().notify(new ModelEvent(100, 103, this.linkmon.getX() + (this.linkmon.getWidth() / 2.0f), this.linkmon.getY()));
            this.status.setDead(true);
            this.linkmon.getWorld().removeObjectFromWorld(this.linkmon);
        }
        return this.status.isDead();
    }

    public String getOwner() {
        return this.owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public LinkmonStatsComponent getStats() {
        return this.stats;
    }

    public void setDefending(boolean defend) {
        this.status.setDefending(defend);
        if (defend) {
            ((BattleLinkmonRenderingComponent) this.linkmon.getRenderer()).setParticleEffect(107, this.linkmon.getX() + (this.linkmon.getWidth() / 2.0f), this.linkmon.getY());
        }
    }

    public boolean isPoisoned() {
        return this.status.isPoisoned();
    }

    public void setPoisoned(boolean poisoned) {
        this.status.setPoisoned(poisoned);
        this.status.setPoisonTick(1);
        if (poisoned) {
            ((BattleLinkmonRenderingComponent) this.linkmon.getRenderer()).setParticleEffect(112, this.linkmon.getX() + (this.linkmon.getWidth() / 2.0f), this.linkmon.getY() + (this.linkmon.getHeight() / 2.0f));
        }
    }

    public int getPoisonTick() {
        return this.status.getPoisonTick();
    }

    public void setPoisonTick(int poisonTick) {
        this.status.setPoisonTick(poisonTick);
    }

    public OneVMove getCurrentMove() {
        return this.currentMove;
    }

    public GameObject getTarget() {
        return this.target;
    }

    public boolean isDefending() {
        return this.status.isDefending();
    }

    public void setDamageTaken(int damage) {
        this.damageTaken = damage;
    }

    public int getDamageTaken() {
        return this.damageTaken;
    }

    public void setPoisonDamageTaken(int poisonDamage) {
        this.poisonDamageTaken = poisonDamage;
        setPoisonTick(this.status.getPoisonTick() + 1);
    }

    public void updatePoisonDamage() {
        if (this.poisonDamageTaken > 0) {
            ((BattleLinkmonRenderingComponent) this.linkmon.getRenderer()).setParticleEffect(112, this.linkmon.getX() + (this.linkmon.getWidth() / 2.0f), this.linkmon.getY() + (this.linkmon.getHeight() / 2.0f));
            ((LibgdxRenderingComponent) this.linkmon.getRenderer()).getAnimationComponent().setState(new AnimationStateDamaged(((LibgdxRenderingComponent) this.linkmon.getRenderer()).getAnimationComponent()));
            ((BattleLinkmonRenderingComponent) this.linkmon.getRenderer()).setDamage("-" + this.poisonDamageTaken);
            this.poisonDamageTaken = 0;
        }
        isDead();
        healthCheck();
    }

    public void updatePoison() {
        if (getBattleLinkmon().isPoisoned()) {
            getStats().setHealth(getStats().getHealth() - getPoisonDamageTaken());
            getBattleLinkmon().setPoisonDamageTaken(0);
        }
        isDead();
        healthCheck();
        this.linkmon.getWorld().geteManager().notify(new ModelEvent(44));
    }

    public void updateHealing() {
        getStats().setHealth(getStats().getHealth() + getHealingTaken());
        if (this.healingTaken > 0) {
            this.linkmon.getWorld().geteManager().notify(new ModelEvent(100, 105, this.linkmon.getX() + (this.linkmon.getWidth() / 2.0f), this.linkmon.getY() + (this.linkmon.getHeight() / 2.0f)));
            ((LibgdxRenderingComponent) this.linkmon.getRenderer()).getAnimationComponent().setState(new AnimationStateHealed(((LibgdxRenderingComponent) this.linkmon.getRenderer()).getAnimationComponent()));
            ((BattleLinkmonRenderingComponent) this.linkmon.getRenderer()).setDamage("+" + this.healingTaken);
            this.healingTaken = 0;
        }
        isDead();
        healthCheck();
        this.linkmon.getWorld().geteManager().notify(new ModelEvent(44));
    }

    private void healthCheck() {
        if (getStats().getHealth() > getStats().getMaxHealth()) {
            getStats().setHealth(getStats().getMaxHealth());
        } else if (getStats().getHealth() < 0) {
            getStats().setHealth(0);
        }
    }

    public void updateDamage() {
        getStats().setHealth(getStats().getHealth() - getDamageTaken());
        if (this.damageTaken > 0) {
            ((BattleLinkmonRenderingComponent) this.linkmon.getRenderer()).setParticleEffect(109, this.linkmon.getX() + (this.linkmon.getWidth() / 2.0f), this.linkmon.getY() + (this.linkmon.getHeight() / 2.0f));
            ((LibgdxRenderingComponent) this.linkmon.getRenderer()).getAnimationComponent().setState(new AnimationStateDamaged(((LibgdxRenderingComponent) this.linkmon.getRenderer()).getAnimationComponent()));
            ((BattleLinkmonRenderingComponent) this.linkmon.getRenderer()).setDamage("-" + this.damageTaken);
            this.damageTaken = 0;
        }
        isDead();
        healthCheck();
        this.linkmon.getWorld().geteManager().notify(new ModelEvent(44));
    }

    public boolean isPlayingTurn() {
        return this.playingTurn;
    }

    public void setPlayingTurn(boolean playingTurn) {
        this.playingTurn = playingTurn;
    }

    public BattleStatus getStatus() {
        return this.status;
    }

    public float getStartX() {
        return this.startX;
    }

    public void setStartX(float startX) {
        this.startX = startX;
    }

    public float getStartY() {
        return this.startY;
    }

    public void setStartY(float startY) {
        this.startY = startY;
    }

    public boolean isReturnHome() {
        return this.returnHome;
    }

    public void setReturnHome(boolean returnHome) {
        this.returnHome = returnHome;
    }

    public int getEnergy() {
        return this.energy;
    }

    public void updateEnergy(int energy) {
        this.energy = energy;
    }

    public LocalBattleLinkmon getBattleLinkmon() {
        return this.battleLinkmon;
    }

    public int getPoisonDamageTaken() {
        return this.poisonDamageTaken;
    }

    public IBattle getBattle() {
        return this.battle;
    }

    public int getHealingTaken() {
        return this.healingTaken;
    }

    public void setHealingTaken(int healingTaken) {
        this.healingTaken = healingTaken;
    }

    public boolean isTargeted() {
        return this.isTargeted;
    }

    public void setTargeted(boolean isTargeted) {
        this.isTargeted = isTargeted;
    }
}
