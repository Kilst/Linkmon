package com.linkmon.model.aonevonebattle.moves;

import com.linkmon.controller.services.particlesystem.ParticleIds;
import com.linkmon.model.aonevonebattle.moves.status.DarknessStatus;
import com.linkmon.model.aonevonebattle.moves.status.NoStatus;
import com.linkmon.model.aonevonebattle.moves.status.SleepStatus;
import com.linkmon.model.aonevonebattle.moves.status.StunnedStatus;

/* JADX INFO: loaded from: classes.dex */
public class MoveFactory {
    public static OneVMove getMoveFromId(int id) {
        switch (id) {
            case 9:
                return new OneVMove(58, 1, 0, 0, 10, "Defend", new DefendMoveAction(), new NoStatus());
            case 51:
                return new OneVMove(51, 1, 5, 3, 5, "Flame", new FlameMoveAction(), new NoStatus());
            case 52:
                return new OneVMove(52, 101, 5, 3, 5, "Flame Thrower", new BeamAttackMoveAction(), new NoStatus());
            case 53:
                return new OneVMove(53, -1, 7, 3, 5, "Leaf Bomb", new TrajectoryMoveAction(ParticleIds.LEAF_BOMB, 58), new DarknessStatus());
            case 54:
                return new OneVMove(54, ParticleIds.BUBBLES, 6, 3, 5, "Bubble", new ThrowObjectMoveAction(), new SleepStatus());
            case 55:
                return new OneVMove(55, ParticleIds.FAST_ICE, 6, 3, -15, "Frost", new BeamAttackMoveAction(), new NoStatus());
            case 56:
                return new OneVMove(56, ParticleIds.WATER_JET, 6, 5, -15, "Water Jet", new BeamAttackMoveAction(), new SleepStatus());
            case 57:
                return new OneVMove(57, ParticleIds.SEED_CANNON, 7, 5, -15, "Seed Cannon", new BeamAttackMoveAction(), new NoStatus());
            case 58:
                return new OneVMove(58, ParticleIds.FIREBALL, 5, 3, 5, "Fireball", new ThrowObjectMoveAction(), new StunnedStatus());
            case 200:
                return new OneVMove(200, ParticleIds.SLEEP, 4, 0, 10, "Sleeping", new SleepMoveAction(), new NoStatus());
            default:
                return null;
        }
    }
}
