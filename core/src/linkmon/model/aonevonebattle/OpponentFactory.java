package com.linkmon.model.aonevonebattle;

import com.badlogic.gdx.net.HttpStatus;
import com.linkmon.model.gameobject.GameObject;
import com.linkmon.model.linkmon.LinkmonExtraComponents;

/* JADX INFO: loaded from: classes.dex */
public class OpponentFactory {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static int[] getIds(int id) {
        int[] ids = new int[4];
        switch (id) {
            case 100:
                ids[0] = 0;
                ids[1] = 1;
                ids[2] = 2;
                ids[3] = 3;
                return ids;
            case 101:
                ids[0] = 4;
                ids[1] = 5;
                ids[2] = 6;
                ids[3] = 7;
                return ids;
            case 102:
                ids[0] = 8;
                ids[1] = 9;
                ids[2] = 10;
                ids[3] = 11;
                return ids;
            case 103:
                ids[0] = 12;
                ids[1] = 13;
                ids[2] = 14;
                ids[3] = 15;
                return ids;
            case 104:
                ids[0] = 16;
                ids[1] = 17;
                ids[2] = 18;
                ids[3] = 19;
                return ids;
            case 105:
                ids[0] = 20;
                ids[1] = 21;
                ids[2] = 22;
                ids[3] = 23;
                return ids;
            case 106:
                ids[0] = 24;
                ids[1] = 25;
                ids[2] = 26;
                ids[3] = 27;
                return ids;
            case 107:
                ids[0] = 28;
                ids[1] = 29;
                ids[2] = 30;
                ids[3] = 31;
                return ids;
            case 108:
                ids[0] = 32;
                ids[1] = 33;
                ids[2] = 34;
                ids[3] = 35;
                return ids;
            case 109:
                ids[0] = 36;
                ids[1] = 37;
                ids[2] = 38;
                ids[3] = 39;
                return ids;
            default:
                return ids;
        }
    }

    public static GameObject getOpponentFromId(int id) {
        switch (id) {
            case 0:
                GameObject opponent = new GameObject(1, 1, null, null, null, new LinkmonExtraComponents());
                ((LinkmonExtraComponents) opponent.getExtraComponents()).getStats().setHealth(100);
                ((LinkmonExtraComponents) opponent.getExtraComponents()).getStats().setAttack(10);
                ((LinkmonExtraComponents) opponent.getExtraComponents()).getStats().setDefense(10);
                ((LinkmonExtraComponents) opponent.getExtraComponents()).getStats().setSpeed(10);
                return opponent;
            case 1:
                GameObject opponent2 = new GameObject(8, 1, null, null, null, new LinkmonExtraComponents());
                ((LinkmonExtraComponents) opponent2.getExtraComponents()).getStats().setHealth(100);
                ((LinkmonExtraComponents) opponent2.getExtraComponents()).getStats().setAttack(11);
                ((LinkmonExtraComponents) opponent2.getExtraComponents()).getStats().setDefense(13);
                ((LinkmonExtraComponents) opponent2.getExtraComponents()).getStats().setSpeed(11);
                return opponent2;
            case 2:
                GameObject opponent3 = new GameObject(7, 1, null, null, null, new LinkmonExtraComponents());
                ((LinkmonExtraComponents) opponent3.getExtraComponents()).getStats().setHealth(110);
                ((LinkmonExtraComponents) opponent3.getExtraComponents()).getStats().setAttack(10);
                ((LinkmonExtraComponents) opponent3.getExtraComponents()).getStats().setDefense(17);
                ((LinkmonExtraComponents) opponent3.getExtraComponents()).getStats().setSpeed(10);
                return opponent3;
            case 3:
                GameObject opponent4 = new GameObject(10, 1, null, null, null, new LinkmonExtraComponents());
                ((LinkmonExtraComponents) opponent4.getExtraComponents()).getStats().setHealth(100);
                ((LinkmonExtraComponents) opponent4.getExtraComponents()).getStats().setAttack(13);
                ((LinkmonExtraComponents) opponent4.getExtraComponents()).getStats().setDefense(13);
                ((LinkmonExtraComponents) opponent4.getExtraComponents()).getStats().setSpeed(13);
                return opponent4;
            case 4:
                GameObject opponent5 = new GameObject(6, 1, null, null, null, new LinkmonExtraComponents());
                ((LinkmonExtraComponents) opponent5.getExtraComponents()).getStats().setHealth(200);
                ((LinkmonExtraComponents) opponent5.getExtraComponents()).getStats().setAttack(20);
                ((LinkmonExtraComponents) opponent5.getExtraComponents()).getStats().setDefense(20);
                ((LinkmonExtraComponents) opponent5.getExtraComponents()).getStats().setSpeed(20);
                return opponent5;
            case 5:
                GameObject opponent6 = new GameObject(5, 1, null, null, null, new LinkmonExtraComponents());
                ((LinkmonExtraComponents) opponent6.getExtraComponents()).getStats().setHealth(200);
                ((LinkmonExtraComponents) opponent6.getExtraComponents()).getStats().setAttack(22);
                ((LinkmonExtraComponents) opponent6.getExtraComponents()).getStats().setDefense(16);
                ((LinkmonExtraComponents) opponent6.getExtraComponents()).getStats().setSpeed(33);
                return opponent6;
            case 6:
                GameObject opponent7 = new GameObject(9, 1, null, null, null, new LinkmonExtraComponents());
                ((LinkmonExtraComponents) opponent7.getExtraComponents()).getStats().setHealth(200);
                ((LinkmonExtraComponents) opponent7.getExtraComponents()).getStats().setAttack(20);
                ((LinkmonExtraComponents) opponent7.getExtraComponents()).getStats().setDefense(30);
                ((LinkmonExtraComponents) opponent7.getExtraComponents()).getStats().setSpeed(29);
                return opponent7;
            case 7:
                GameObject opponent8 = new GameObject(10, 1, null, null, null, new LinkmonExtraComponents());
                ((LinkmonExtraComponents) opponent8.getExtraComponents()).getStats().setHealth(HttpStatus.SC_MULTIPLE_CHOICES);
                ((LinkmonExtraComponents) opponent8.getExtraComponents()).getStats().setAttack(30);
                ((LinkmonExtraComponents) opponent8.getExtraComponents()).getStats().setDefense(30);
                ((LinkmonExtraComponents) opponent8.getExtraComponents()).getStats().setSpeed(36);
                return opponent8;
            case 8:
                GameObject opponent9 = new GameObject(8, 1, null, null, null, new LinkmonExtraComponents());
                ((LinkmonExtraComponents) opponent9.getExtraComponents()).getStats().setHealth(HttpStatus.SC_MULTIPLE_CHOICES);
                ((LinkmonExtraComponents) opponent9.getExtraComponents()).getStats().setAttack(30);
                ((LinkmonExtraComponents) opponent9.getExtraComponents()).getStats().setDefense(30);
                ((LinkmonExtraComponents) opponent9.getExtraComponents()).getStats().setSpeed(30);
                return opponent9;
            case 9:
                GameObject opponent10 = new GameObject(8, 1, null, null, null, new LinkmonExtraComponents());
                ((LinkmonExtraComponents) opponent10.getExtraComponents()).getStats().setHealth(HttpStatus.SC_MULTIPLE_CHOICES);
                ((LinkmonExtraComponents) opponent10.getExtraComponents()).getStats().setAttack(30);
                ((LinkmonExtraComponents) opponent10.getExtraComponents()).getStats().setDefense(30);
                ((LinkmonExtraComponents) opponent10.getExtraComponents()).getStats().setSpeed(30);
                return opponent10;
            case 10:
                GameObject opponent11 = new GameObject(8, 1, null, null, null, new LinkmonExtraComponents());
                ((LinkmonExtraComponents) opponent11.getExtraComponents()).getStats().setHealth(HttpStatus.SC_MULTIPLE_CHOICES);
                ((LinkmonExtraComponents) opponent11.getExtraComponents()).getStats().setAttack(30);
                ((LinkmonExtraComponents) opponent11.getExtraComponents()).getStats().setDefense(30);
                ((LinkmonExtraComponents) opponent11.getExtraComponents()).getStats().setSpeed(30);
                return opponent11;
            case 11:
                GameObject opponent12 = new GameObject(8, 1, null, null, null, new LinkmonExtraComponents());
                ((LinkmonExtraComponents) opponent12.getExtraComponents()).getStats().setHealth(HttpStatus.SC_MULTIPLE_CHOICES);
                ((LinkmonExtraComponents) opponent12.getExtraComponents()).getStats().setAttack(30);
                ((LinkmonExtraComponents) opponent12.getExtraComponents()).getStats().setDefense(30);
                ((LinkmonExtraComponents) opponent12.getExtraComponents()).getStats().setSpeed(30);
                return opponent12;
            case 12:
                GameObject opponent13 = new GameObject(8, 1, null, null, null, new LinkmonExtraComponents());
                ((LinkmonExtraComponents) opponent13.getExtraComponents()).getStats().setHealth(400);
                ((LinkmonExtraComponents) opponent13.getExtraComponents()).getStats().setAttack(40);
                ((LinkmonExtraComponents) opponent13.getExtraComponents()).getStats().setDefense(40);
                ((LinkmonExtraComponents) opponent13.getExtraComponents()).getStats().setSpeed(40);
                return opponent13;
            case 13:
                GameObject opponent14 = new GameObject(8, 1, null, null, null, new LinkmonExtraComponents());
                ((LinkmonExtraComponents) opponent14.getExtraComponents()).getStats().setHealth(400);
                ((LinkmonExtraComponents) opponent14.getExtraComponents()).getStats().setAttack(40);
                ((LinkmonExtraComponents) opponent14.getExtraComponents()).getStats().setDefense(40);
                ((LinkmonExtraComponents) opponent14.getExtraComponents()).getStats().setSpeed(40);
                return opponent14;
            case 14:
                GameObject opponent15 = new GameObject(8, 1, null, null, null, new LinkmonExtraComponents());
                ((LinkmonExtraComponents) opponent15.getExtraComponents()).getStats().setHealth(400);
                ((LinkmonExtraComponents) opponent15.getExtraComponents()).getStats().setAttack(40);
                ((LinkmonExtraComponents) opponent15.getExtraComponents()).getStats().setDefense(40);
                ((LinkmonExtraComponents) opponent15.getExtraComponents()).getStats().setSpeed(40);
                return opponent15;
            case 15:
                GameObject opponent16 = new GameObject(8, 1, null, null, null, new LinkmonExtraComponents());
                ((LinkmonExtraComponents) opponent16.getExtraComponents()).getStats().setHealth(400);
                ((LinkmonExtraComponents) opponent16.getExtraComponents()).getStats().setAttack(40);
                ((LinkmonExtraComponents) opponent16.getExtraComponents()).getStats().setDefense(40);
                ((LinkmonExtraComponents) opponent16.getExtraComponents()).getStats().setSpeed(40);
                return opponent16;
            case 16:
                GameObject opponent17 = new GameObject(8, 1, null, null, null, new LinkmonExtraComponents());
                ((LinkmonExtraComponents) opponent17.getExtraComponents()).getStats().setHealth(500);
                ((LinkmonExtraComponents) opponent17.getExtraComponents()).getStats().setAttack(50);
                ((LinkmonExtraComponents) opponent17.getExtraComponents()).getStats().setDefense(50);
                ((LinkmonExtraComponents) opponent17.getExtraComponents()).getStats().setSpeed(50);
                return opponent17;
            case 17:
                GameObject opponent18 = new GameObject(8, 1, null, null, null, new LinkmonExtraComponents());
                ((LinkmonExtraComponents) opponent18.getExtraComponents()).getStats().setHealth(500);
                ((LinkmonExtraComponents) opponent18.getExtraComponents()).getStats().setAttack(50);
                ((LinkmonExtraComponents) opponent18.getExtraComponents()).getStats().setDefense(50);
                ((LinkmonExtraComponents) opponent18.getExtraComponents()).getStats().setSpeed(50);
                return opponent18;
            case 18:
                GameObject opponent19 = new GameObject(8, 1, null, null, null, new LinkmonExtraComponents());
                ((LinkmonExtraComponents) opponent19.getExtraComponents()).getStats().setHealth(500);
                ((LinkmonExtraComponents) opponent19.getExtraComponents()).getStats().setAttack(50);
                ((LinkmonExtraComponents) opponent19.getExtraComponents()).getStats().setDefense(50);
                ((LinkmonExtraComponents) opponent19.getExtraComponents()).getStats().setSpeed(50);
                return opponent19;
            case 19:
                GameObject opponent20 = new GameObject(8, 1, null, null, null, new LinkmonExtraComponents());
                ((LinkmonExtraComponents) opponent20.getExtraComponents()).getStats().setHealth(500);
                ((LinkmonExtraComponents) opponent20.getExtraComponents()).getStats().setAttack(50);
                ((LinkmonExtraComponents) opponent20.getExtraComponents()).getStats().setDefense(50);
                ((LinkmonExtraComponents) opponent20.getExtraComponents()).getStats().setSpeed(50);
                return opponent20;
            case 20:
                GameObject opponent21 = new GameObject(8, 1, null, null, null, new LinkmonExtraComponents());
                ((LinkmonExtraComponents) opponent21.getExtraComponents()).getStats().setHealth(600);
                ((LinkmonExtraComponents) opponent21.getExtraComponents()).getStats().setAttack(60);
                ((LinkmonExtraComponents) opponent21.getExtraComponents()).getStats().setDefense(60);
                ((LinkmonExtraComponents) opponent21.getExtraComponents()).getStats().setSpeed(60);
                return opponent21;
            case 21:
                GameObject opponent22 = new GameObject(8, 1, null, null, null, new LinkmonExtraComponents());
                ((LinkmonExtraComponents) opponent22.getExtraComponents()).getStats().setHealth(600);
                ((LinkmonExtraComponents) opponent22.getExtraComponents()).getStats().setAttack(60);
                ((LinkmonExtraComponents) opponent22.getExtraComponents()).getStats().setDefense(60);
                ((LinkmonExtraComponents) opponent22.getExtraComponents()).getStats().setSpeed(60);
                return opponent22;
            case 22:
                GameObject opponent23 = new GameObject(8, 1, null, null, null, new LinkmonExtraComponents());
                ((LinkmonExtraComponents) opponent23.getExtraComponents()).getStats().setHealth(600);
                ((LinkmonExtraComponents) opponent23.getExtraComponents()).getStats().setAttack(60);
                ((LinkmonExtraComponents) opponent23.getExtraComponents()).getStats().setDefense(60);
                ((LinkmonExtraComponents) opponent23.getExtraComponents()).getStats().setSpeed(60);
                return opponent23;
            case 23:
                GameObject opponent24 = new GameObject(8, 1, null, null, null, new LinkmonExtraComponents());
                ((LinkmonExtraComponents) opponent24.getExtraComponents()).getStats().setHealth(600);
                ((LinkmonExtraComponents) opponent24.getExtraComponents()).getStats().setAttack(60);
                ((LinkmonExtraComponents) opponent24.getExtraComponents()).getStats().setDefense(60);
                ((LinkmonExtraComponents) opponent24.getExtraComponents()).getStats().setSpeed(60);
                return opponent24;
            case 24:
                GameObject opponent25 = new GameObject(8, 1, null, null, null, new LinkmonExtraComponents());
                ((LinkmonExtraComponents) opponent25.getExtraComponents()).getStats().setHealth(700);
                ((LinkmonExtraComponents) opponent25.getExtraComponents()).getStats().setAttack(70);
                ((LinkmonExtraComponents) opponent25.getExtraComponents()).getStats().setDefense(70);
                ((LinkmonExtraComponents) opponent25.getExtraComponents()).getStats().setSpeed(70);
                return opponent25;
            case 25:
                GameObject opponent26 = new GameObject(8, 1, null, null, null, new LinkmonExtraComponents());
                ((LinkmonExtraComponents) opponent26.getExtraComponents()).getStats().setHealth(700);
                ((LinkmonExtraComponents) opponent26.getExtraComponents()).getStats().setAttack(70);
                ((LinkmonExtraComponents) opponent26.getExtraComponents()).getStats().setDefense(70);
                ((LinkmonExtraComponents) opponent26.getExtraComponents()).getStats().setSpeed(70);
                return opponent26;
            case 26:
                GameObject opponent27 = new GameObject(8, 1, null, null, null, new LinkmonExtraComponents());
                ((LinkmonExtraComponents) opponent27.getExtraComponents()).getStats().setHealth(700);
                ((LinkmonExtraComponents) opponent27.getExtraComponents()).getStats().setAttack(70);
                ((LinkmonExtraComponents) opponent27.getExtraComponents()).getStats().setDefense(70);
                ((LinkmonExtraComponents) opponent27.getExtraComponents()).getStats().setSpeed(70);
                return opponent27;
            case 27:
                GameObject opponent28 = new GameObject(8, 1, null, null, null, new LinkmonExtraComponents());
                ((LinkmonExtraComponents) opponent28.getExtraComponents()).getStats().setHealth(700);
                ((LinkmonExtraComponents) opponent28.getExtraComponents()).getStats().setAttack(70);
                ((LinkmonExtraComponents) opponent28.getExtraComponents()).getStats().setDefense(70);
                ((LinkmonExtraComponents) opponent28.getExtraComponents()).getStats().setSpeed(70);
                return opponent28;
            case 28:
                GameObject opponent29 = new GameObject(8, 1, null, null, null, new LinkmonExtraComponents());
                ((LinkmonExtraComponents) opponent29.getExtraComponents()).getStats().setHealth(800);
                ((LinkmonExtraComponents) opponent29.getExtraComponents()).getStats().setAttack(80);
                ((LinkmonExtraComponents) opponent29.getExtraComponents()).getStats().setDefense(80);
                ((LinkmonExtraComponents) opponent29.getExtraComponents()).getStats().setSpeed(80);
                return opponent29;
            case 29:
                GameObject opponent30 = new GameObject(8, 1, null, null, null, new LinkmonExtraComponents());
                ((LinkmonExtraComponents) opponent30.getExtraComponents()).getStats().setHealth(800);
                ((LinkmonExtraComponents) opponent30.getExtraComponents()).getStats().setAttack(80);
                ((LinkmonExtraComponents) opponent30.getExtraComponents()).getStats().setDefense(80);
                ((LinkmonExtraComponents) opponent30.getExtraComponents()).getStats().setSpeed(80);
                return opponent30;
            case 30:
                GameObject opponent31 = new GameObject(8, 1, null, null, null, new LinkmonExtraComponents());
                ((LinkmonExtraComponents) opponent31.getExtraComponents()).getStats().setHealth(800);
                ((LinkmonExtraComponents) opponent31.getExtraComponents()).getStats().setAttack(80);
                ((LinkmonExtraComponents) opponent31.getExtraComponents()).getStats().setDefense(80);
                ((LinkmonExtraComponents) opponent31.getExtraComponents()).getStats().setSpeed(80);
                return opponent31;
            case 31:
                GameObject opponent32 = new GameObject(8, 1, null, null, null, new LinkmonExtraComponents());
                ((LinkmonExtraComponents) opponent32.getExtraComponents()).getStats().setHealth(800);
                ((LinkmonExtraComponents) opponent32.getExtraComponents()).getStats().setAttack(80);
                ((LinkmonExtraComponents) opponent32.getExtraComponents()).getStats().setDefense(80);
                ((LinkmonExtraComponents) opponent32.getExtraComponents()).getStats().setSpeed(80);
                return opponent32;
            case 32:
                GameObject opponent33 = new GameObject(8, 1, null, null, null, new LinkmonExtraComponents());
                ((LinkmonExtraComponents) opponent33.getExtraComponents()).getStats().setHealth(900);
                ((LinkmonExtraComponents) opponent33.getExtraComponents()).getStats().setAttack(90);
                ((LinkmonExtraComponents) opponent33.getExtraComponents()).getStats().setDefense(90);
                ((LinkmonExtraComponents) opponent33.getExtraComponents()).getStats().setSpeed(90);
                return opponent33;
            case 33:
                GameObject opponent34 = new GameObject(8, 1, null, null, null, new LinkmonExtraComponents());
                ((LinkmonExtraComponents) opponent34.getExtraComponents()).getStats().setHealth(900);
                ((LinkmonExtraComponents) opponent34.getExtraComponents()).getStats().setAttack(90);
                ((LinkmonExtraComponents) opponent34.getExtraComponents()).getStats().setDefense(90);
                ((LinkmonExtraComponents) opponent34.getExtraComponents()).getStats().setSpeed(90);
                return opponent34;
            case 34:
                GameObject opponent35 = new GameObject(8, 1, null, null, null, new LinkmonExtraComponents());
                ((LinkmonExtraComponents) opponent35.getExtraComponents()).getStats().setHealth(900);
                ((LinkmonExtraComponents) opponent35.getExtraComponents()).getStats().setAttack(90);
                ((LinkmonExtraComponents) opponent35.getExtraComponents()).getStats().setDefense(90);
                ((LinkmonExtraComponents) opponent35.getExtraComponents()).getStats().setSpeed(90);
                return opponent35;
            case 35:
                GameObject opponent36 = new GameObject(8, 1, null, null, null, new LinkmonExtraComponents());
                ((LinkmonExtraComponents) opponent36.getExtraComponents()).getStats().setHealth(900);
                ((LinkmonExtraComponents) opponent36.getExtraComponents()).getStats().setAttack(90);
                ((LinkmonExtraComponents) opponent36.getExtraComponents()).getStats().setDefense(90);
                ((LinkmonExtraComponents) opponent36.getExtraComponents()).getStats().setSpeed(90);
                return opponent36;
            case 36:
                GameObject opponent37 = new GameObject(8, 1, null, null, null, new LinkmonExtraComponents());
                ((LinkmonExtraComponents) opponent37.getExtraComponents()).getStats().setHealth(999);
                ((LinkmonExtraComponents) opponent37.getExtraComponents()).getStats().setAttack(99);
                ((LinkmonExtraComponents) opponent37.getExtraComponents()).getStats().setDefense(99);
                ((LinkmonExtraComponents) opponent37.getExtraComponents()).getStats().setSpeed(99);
                return opponent37;
            case 37:
                GameObject opponent38 = new GameObject(8, 1, null, null, null, new LinkmonExtraComponents());
                ((LinkmonExtraComponents) opponent38.getExtraComponents()).getStats().setHealth(999);
                ((LinkmonExtraComponents) opponent38.getExtraComponents()).getStats().setAttack(99);
                ((LinkmonExtraComponents) opponent38.getExtraComponents()).getStats().setDefense(99);
                ((LinkmonExtraComponents) opponent38.getExtraComponents()).getStats().setSpeed(99);
                return opponent38;
            case 38:
                GameObject opponent39 = new GameObject(8, 1, null, null, null, new LinkmonExtraComponents());
                ((LinkmonExtraComponents) opponent39.getExtraComponents()).getStats().setHealth(999);
                ((LinkmonExtraComponents) opponent39.getExtraComponents()).getStats().setAttack(99);
                ((LinkmonExtraComponents) opponent39.getExtraComponents()).getStats().setDefense(99);
                ((LinkmonExtraComponents) opponent39.getExtraComponents()).getStats().setSpeed(99);
                return opponent39;
            case 39:
                GameObject opponent40 = new GameObject(8, 1, null, null, null, new LinkmonExtraComponents());
                ((LinkmonExtraComponents) opponent40.getExtraComponents()).getStats().setHealth(999);
                ((LinkmonExtraComponents) opponent40.getExtraComponents()).getStats().setAttack(99);
                ((LinkmonExtraComponents) opponent40.getExtraComponents()).getStats().setDefense(99);
                ((LinkmonExtraComponents) opponent40.getExtraComponents()).getStats().setSpeed(99);
                return opponent40;
            default:
                return null;
        }
    }
}
