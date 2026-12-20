package com.linkmon.model.aonevonebattle.moves;

import com.linkmon.model.aonevonebattle.OneVStatusComponent;
import com.linkmon.model.aonevonebattle.moves.status.IStatusEffect;
import com.linkmon.model.components.libgdx.LibgdxRenderingComponent;
import com.linkmon.model.components.libgdx.LinkmonAnimationComponent;
import com.linkmon.model.gameobject.GameObject;
import com.linkmon.model.linkmon.animations.battle.AnimationStateAttack;

/* JADX INFO: loaded from: classes.dex */
public class OneVMove implements IMove {
    IMoveAction action;
    AnimationStateAttack anim;
    private int damage;
    private int energy;
    private int id;
    GameObject itemObject;
    LinkmonAnimationComponent linkmonAnim;
    private String name;
    private int particleId;
    private GameObject player;
    IStatusEffect statusEffect;
    boolean statusHit = false;
    private GameObject target;
    private int type;

    public OneVMove(int id, int particleId, int moveType, int damage, int energy, String name, IMoveAction action, IStatusEffect statusEffect) {
        this.energy = 5;
        this.id = id;
        this.particleId = particleId;
        this.type = moveType;
        this.damage = damage;
        this.energy = energy;
        this.action = action;
        this.statusEffect = statusEffect;
        this.name = name;
    }

    public void setItemObject(GameObject item) {
        this.itemObject = item;
    }

    @Override // com.linkmon.model.aonevonebattle.moves.IMove
    public void update(GameObject object) {
        if (this.linkmonAnim == null) {
            this.linkmonAnim = (LinkmonAnimationComponent) ((LibgdxRenderingComponent) object.getRenderer()).getAnimationComponent();
        }
        this.action.doAction(object, this.target, this.energy, this.linkmonAnim, this);
    }

    @Override // com.linkmon.model.aonevonebattle.moves.IMove
    public void useMove(GameObject player, GameObject opponent) {
        if (this.linkmonAnim == null) {
            this.linkmonAnim = (LinkmonAnimationComponent) ((LibgdxRenderingComponent) player.getRenderer()).getAnimationComponent();
        }
        this.action.start(player, opponent, this.energy, this.linkmonAnim);
        this.player = player;
        this.target = opponent;
    }

    @Override // com.linkmon.model.aonevonebattle.moves.IMove
    public int getId() {
        return this.id;
    }

    @Override // com.linkmon.model.aonevonebattle.moves.IMove
    public int getParticleId() {
        return this.particleId;
    }

    @Override // com.linkmon.model.aonevonebattle.moves.IMove
    public int getDamage() {
        return this.damage;
    }

    @Override // com.linkmon.model.aonevonebattle.moves.IMove
    public int getType() {
        return this.type;
    }

    @Override // com.linkmon.model.aonevonebattle.moves.IMove
    public String getName() {
        return this.name;
    }

    @Override // com.linkmon.model.aonevonebattle.moves.IMove
    public int getEnergy() {
        return this.energy;
    }

    public GameObject getObject() {
        return this.itemObject;
    }

    @Override // com.linkmon.model.aonevonebattle.moves.IMove
    public void applyStatusEffect(OneVStatusComponent targetStatus) {
        this.statusEffect.setStatus(targetStatus);
    }

    @Override // com.linkmon.model.aonevonebattle.moves.IMove
    public IStatusEffect getStatusEffect() {
        return this.statusEffect;
    }

    @Override // com.linkmon.model.aonevonebattle.moves.IMove
    public void statusSuccess(boolean roll) {
        this.statusHit = roll;
    }
}
