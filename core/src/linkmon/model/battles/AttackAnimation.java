package com.linkmon.model.battles;

import com.badlogic.gdx.Input;
import com.linkmon.model.MyVector2;
import com.linkmon.model.components.libgdx.LibgdxRenderingComponent;
import com.linkmon.model.components.libgdx.LinkmonAnimationComponent;
import com.linkmon.model.gameobject.GameObject;
import com.linkmon.model.linkmon.animations.battle.AnimationStateAttack;
import com.linkmon.model.linkmon.animations.battle.AnimationStateWalkTo;

/* JADX INFO: loaded from: classes.dex */
public class AttackAnimation {
    int direction;
    boolean isFinished;
    boolean isPlaying;
    GameObject linkmon;
    MyVector2 linkmonMoveBy;
    MyVector2 startPos;
    GameObject target;
    long time;
    boolean walkToIsFinished = true;
    boolean castIsFinished = true;
    boolean attackIsFinished = true;
    boolean walkHomeIsFinished = true;
    private boolean takenDamage = false;

    public AttackAnimation(GameObject linkmon, GameObject target) {
        this.isPlaying = false;
        this.isFinished = false;
        this.direction = 1;
        this.linkmon = linkmon;
        this.target = target;
        this.isPlaying = true;
        this.isFinished = false;
        this.direction = linkmon.direction;
        this.linkmonMoveBy = new MyVector2(this.direction * Input.Keys.NUMPAD_6, 0.0f);
        this.startPos = new MyVector2(linkmon.getX(), linkmon.getY());
        this.linkmon.getPhysicsComponent().setMoveTo(linkmon.getX() + this.linkmonMoveBy.x, linkmon.getY() + this.linkmonMoveBy.y);
        linkmon.isMoving = true;
        this.time = System.currentTimeMillis();
        LinkmonAnimationComponent linkmonAnim = (LinkmonAnimationComponent) ((LibgdxRenderingComponent) this.linkmon.getRenderer()).getAnimationComponent();
        linkmonAnim.setState(new AnimationStateWalkTo(linkmonAnim, linkmon.getX() + this.linkmonMoveBy.x, linkmon.getY() + this.linkmonMoveBy.y, false));
    }

    public void update() {
        if (this.isPlaying && this.walkToIsFinished) {
            LinkmonAnimationComponent linkmonAnim = (LinkmonAnimationComponent) ((LibgdxRenderingComponent) this.linkmon.getRenderer()).getAnimationComponent();
            linkmonAnim.setState(new AnimationStateAttack(linkmonAnim));
        }
        if (this.isPlaying) {
        }
        if (this.isPlaying) {
        }
        if (this.isPlaying && this.walkHomeIsFinished) {
            this.isPlaying = false;
            this.isFinished = true;
            this.linkmon.direction = this.direction;
        }
    }
}
