package com.linkmon.model.items.actions;

import com.linkmon.helpers.CompleteMessage;
import com.linkmon.helpers.CompleteMessageFactory;
import com.linkmon.model.World;
import com.linkmon.model.aonevonebattle.OneVOneBattleComponent;
import com.linkmon.model.aonevonebattle.moves.ItemMoveAction;
import com.linkmon.model.aonevonebattle.moves.OneVMove;
import com.linkmon.model.gameobject.GameObject;

/* JADX INFO: loaded from: classes.dex */
public class EnergyPotionItemAction implements IItemAction {
    int healAmount;

    public EnergyPotionItemAction(int healAmount) {
        this.healAmount = healAmount;
    }

    @Override // com.linkmon.model.items.actions.IItemAction
    public CompleteMessage use(GameObject item, GameObject linkmon, World world) {
        try {
            OneVMove move = new OneVMove(2, 2, this.healAmount, 4, 0, "Energy+", new ItemMoveAction(), null);
            move.setItemObject(item);
            ((OneVOneBattleComponent) linkmon.getExtraComponents()).setCurrentMove(move);
            return null;
        } catch (Exception e) {
            return CompleteMessageFactory.getMessageFromId(1);
        }
    }
}
