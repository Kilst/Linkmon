package com.linkmon.model.linkmon;

/* JADX INFO: loaded from: classes.dex */
public class LinkmonMoveComponent {
    private int basicAttack = 58;
    private int mediumAttack1 = 53;
    private int mediumAttack2 = 56;

    public int getMove1() {
        return this.basicAttack;
    }

    public void setMove1(int basicAttack) {
        this.basicAttack = basicAttack;
    }

    public int getMove2() {
        return this.mediumAttack1;
    }

    public void setMove2(int mediumAttack1) {
        this.mediumAttack1 = mediumAttack1;
    }

    public int getMove3() {
        return this.mediumAttack2;
    }

    public void setMove3(int mediumAttack2) {
        this.mediumAttack2 = mediumAttack2;
    }

    public void swapMove(int oldMove, int newMove) {
        if (this.basicAttack == oldMove) {
            this.basicAttack = newMove;
        }
        if (this.mediumAttack1 == oldMove) {
            this.mediumAttack1 = newMove;
        }
        if (this.mediumAttack2 == oldMove) {
            this.mediumAttack2 = newMove;
        }
    }
}
