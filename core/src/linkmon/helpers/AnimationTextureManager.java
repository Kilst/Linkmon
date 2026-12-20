package com.linkmon.helpers;

import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.linkmon.eventmanager.EventManager;

/* JADX INFO: loaded from: classes.dex */
public class AnimationTextureManager {
    private static EventManager eManager;
    private static Group ui;

    public static void addeManager(EventManager eManager1) {
        eManager = eManager1;
    }

    public static void addUiGroup(Group ui1) {
        ui = ui1;
    }

    public static void loadLinkmonAnimation(int id) {
        switch (id) {
            case 0:
                ResourceLoader.assetManager.load("Animations/fire-baby-idle.pack", TextureAtlas.class);
                ResourceLoader.assetManager.load("Animations/fire-baby-walk.pack", TextureAtlas.class);
                ResourceLoader.assetManager.load("Animations/fire-baby-wave.pack", TextureAtlas.class);
                ResourceLoader.assetManager.load("Animations/FireBaby/FireBabySleeping.pack", TextureAtlas.class);
                ResourceLoader.assetManager.load("Animations/FireBaby/FireBabyTakeDamage.pack", TextureAtlas.class);
                ResourceLoader.assetManager.load("Animations/FireBaby/FireBabyDodge.pack", TextureAtlas.class);
                ResourceLoader.assetManager.load("Animations/FireBaby/FireBabyCast.pack", TextureAtlas.class);
                break;
            case 1:
                ResourceLoader.assetManager.load("Animations/fire-boy-idle.pack", TextureAtlas.class);
                ResourceLoader.assetManager.load("Animations/fire-boy-walk.pack", TextureAtlas.class);
                ResourceLoader.assetManager.load("Animations/fire-boy-wave.pack", TextureAtlas.class);
                ResourceLoader.assetManager.load("Animations/fire-boy-sleep.pack", TextureAtlas.class);
                ResourceLoader.assetManager.load("Animations/fire-boy-angry.pack", TextureAtlas.class);
                ResourceLoader.assetManager.load("Animations/FireBoySleeping.pack", TextureAtlas.class);
                ResourceLoader.assetManager.load("Animations/FireBoyTakeDamage.pack", TextureAtlas.class);
                ResourceLoader.assetManager.load("Animations/FireBoyDodge.pack", TextureAtlas.class);
                ResourceLoader.assetManager.load("Animations/FireBoyCast.pack", TextureAtlas.class);
                break;
            case 5:
                ResourceLoader.assetManager.load("Animations/RedBaby/RedBabyIdle.pack", TextureAtlas.class);
                ResourceLoader.assetManager.load("Animations/RedBaby/RedBabyWalk.pack", TextureAtlas.class);
                ResourceLoader.assetManager.load("Animations/RedBaby/RedBabyWave.pack", TextureAtlas.class);
                ResourceLoader.assetManager.load("Animations/RedBaby/RedBabySleeping.pack", TextureAtlas.class);
                ResourceLoader.assetManager.load("Animations/RedBaby/RedBabyTakeDamage.pack", TextureAtlas.class);
                ResourceLoader.assetManager.load("Animations/RedBaby/RedBabyDodge.pack", TextureAtlas.class);
                ResourceLoader.assetManager.load("Animations/RedBaby/RedBabyDeath.pack", TextureAtlas.class);
                ResourceLoader.assetManager.load("Animations/RedBaby/RedBabySleep.pack", TextureAtlas.class);
                ResourceLoader.assetManager.load("Animations/RedBaby/RedBabyBeginCast.pack", TextureAtlas.class);
                ResourceLoader.assetManager.load("Animations/RedBaby/RedBabyCasting.pack", TextureAtlas.class);
                break;
            case 6:
                ResourceLoader.assetManager.load("Animations/BlueBaby/BlueBabyIdle.pack", TextureAtlas.class);
                ResourceLoader.assetManager.load("Animations/BlueBaby/BlueBabyWalk.pack", TextureAtlas.class);
                ResourceLoader.assetManager.load("Animations/BlueBaby/BlueBabyWave.pack", TextureAtlas.class);
                ResourceLoader.assetManager.load("Animations/BlueBaby/BlueBabySleeping.pack", TextureAtlas.class);
                ResourceLoader.assetManager.load("Animations/BlueBaby/BlueBabyTakeDamage.pack", TextureAtlas.class);
                ResourceLoader.assetManager.load("Animations/BlueBaby/BlueBabyDodge.pack", TextureAtlas.class);
                ResourceLoader.assetManager.load("Animations/BlueBaby/BlueBabyDeath.pack", TextureAtlas.class);
                ResourceLoader.assetManager.load("Animations/BlueBaby/BlueBabySleep.pack", TextureAtlas.class);
                ResourceLoader.assetManager.load("Animations/BlueBaby/BlueBabyBeginCast.pack", TextureAtlas.class);
                ResourceLoader.assetManager.load("Animations/BlueBaby/BlueBabyCasting.pack", TextureAtlas.class);
                break;
            case 7:
                ResourceLoader.assetManager.load("Animations/GreenBaby/GreenBabyIdle.pack", TextureAtlas.class);
                ResourceLoader.assetManager.load("Animations/GreenBaby/GreenBabyWalk.pack", TextureAtlas.class);
                ResourceLoader.assetManager.load("Animations/GreenBaby/GreenBabyWave.pack", TextureAtlas.class);
                ResourceLoader.assetManager.load("Animations/GreenBaby/GreenBabySleeping.pack", TextureAtlas.class);
                ResourceLoader.assetManager.load("Animations/GreenBaby/GreenBabyTakeDamage.pack", TextureAtlas.class);
                ResourceLoader.assetManager.load("Animations/GreenBaby/GreenBabyDodge.pack", TextureAtlas.class);
                ResourceLoader.assetManager.load("Animations/GreenBaby/GreenBabyDeath.pack", TextureAtlas.class);
                ResourceLoader.assetManager.load("Animations/GreenBaby/GreenBabySleep.pack", TextureAtlas.class);
                ResourceLoader.assetManager.load("Animations/GreenBaby/GreenBabyBeginCast.pack", TextureAtlas.class);
                ResourceLoader.assetManager.load("Animations/GreenBaby/GreenBabyCasting.pack", TextureAtlas.class);
                break;
            case 8:
                ResourceLoader.assetManager.load("Animations/EyeGuyGreen/EyeGuyIdle.pack", TextureAtlas.class);
                ResourceLoader.assetManager.load("Animations/EyeGuyGreen/EyeGuyWalk.pack", TextureAtlas.class);
                ResourceLoader.assetManager.load("Animations/EyeGuyGreen/EyeGuyWave.pack", TextureAtlas.class);
                ResourceLoader.assetManager.load("Animations/EyeGuyGreen/EyeGuySleeping.pack", TextureAtlas.class);
                ResourceLoader.assetManager.load("Animations/EyeGuyGreen/EyeGuyTakeDamage.pack", TextureAtlas.class);
                ResourceLoader.assetManager.load("Animations/EyeGuyGreen/EyeGuyDodge.pack", TextureAtlas.class);
                ResourceLoader.assetManager.load("Animations/EyeGuyGreen/EyeGuyCast.pack", TextureAtlas.class);
                break;
            case 9:
                if (!ResourceLoader.assetManager.isLoaded("Animations/Worm/WormIdle.pack")) {
                    ResourceLoader.assetManager.load("Animations/Worm/WormIdle.pack", TextureAtlas.class);
                    ResourceLoader.assetManager.load("Animations/Worm/WormWalk.pack", TextureAtlas.class);
                    ResourceLoader.assetManager.load("Animations/Worm/WormWave.pack", TextureAtlas.class);
                    ResourceLoader.assetManager.load("Animations/Worm/WormSleeping.pack", TextureAtlas.class);
                    ResourceLoader.assetManager.load("Animations/Worm/WormTakeDamage.pack", TextureAtlas.class);
                    ResourceLoader.assetManager.load("Animations/Worm/WormDodge.pack", TextureAtlas.class);
                    ResourceLoader.assetManager.load("Animations/Worm/WormCast.pack", TextureAtlas.class);
                }
                break;
            case 10:
                if (!ResourceLoader.assetManager.isLoaded("Animations/BabyRobot/BabyRobotIdle.pack")) {
                    ResourceLoader.assetManager.load("Animations/BabyRobot/BabyRobotIdle.pack", TextureAtlas.class);
                    ResourceLoader.assetManager.load("Animations/BabyRobot/BabyRobotWalk.pack", TextureAtlas.class);
                    ResourceLoader.assetManager.load("Animations/BabyRobot/BabyRobotWave.pack", TextureAtlas.class);
                    ResourceLoader.assetManager.load("Animations/BabyRobot/BabyRobotSleeping.pack", TextureAtlas.class);
                    ResourceLoader.assetManager.load("Animations/BabyRobot/BabyRobotTakeDamage.pack", TextureAtlas.class);
                    ResourceLoader.assetManager.load("Animations/BabyRobot/BabyRobotDodge.pack", TextureAtlas.class);
                    ResourceLoader.assetManager.load("Animations/BabyRobot/BabyRobotCast.pack", TextureAtlas.class);
                }
                break;
            case 11:
                if (!ResourceLoader.assetManager.isLoaded("Animations/RedBlob/RedBlobIdle.pack")) {
                    ResourceLoader.assetManager.load("Animations/RedBlob/RedBlobIdle.pack", TextureAtlas.class);
                    ResourceLoader.assetManager.load("Animations/RedBlob/RedBlobWalk.pack", TextureAtlas.class);
                    ResourceLoader.assetManager.load("Animations/RedBlob/RedBlobWave.pack", TextureAtlas.class);
                    ResourceLoader.assetManager.load("Animations/RedBlob/RedBlobSleeping.pack", TextureAtlas.class);
                    ResourceLoader.assetManager.load("Animations/RedBlob/RedBlobTakeDamage.pack", TextureAtlas.class);
                    ResourceLoader.assetManager.load("Animations/RedBlob/RedBlobDodge.pack", TextureAtlas.class);
                    ResourceLoader.assetManager.load("Animations/RedBlob/RedBlobCast.pack", TextureAtlas.class);
                }
                break;
        }
    }

    public static void unLoadLinkmonAnimation(int id) {
        switch (id) {
            case 0:
                ResourceLoader.assetManager.unload("Animations/fire-baby-idle.pack");
                ResourceLoader.assetManager.unload("Animations/fire-baby-walk.pack");
                ResourceLoader.assetManager.unload("Animations/fire-baby-wave.pack");
                ResourceLoader.assetManager.unload("Animations/FireBaby/FireBabySleeping.pack");
                ResourceLoader.assetManager.unload("Animations/FireBaby/FireBabyTakeDamage.pack");
                ResourceLoader.assetManager.unload("Animations/FireBaby/FireBabyDodge.pack");
                break;
            case 1:
                ResourceLoader.assetManager.unload("Animations/fire-boy-idle.pack");
                ResourceLoader.assetManager.unload("Animations/fire-boy-walk.pack");
                ResourceLoader.assetManager.unload("Animations/fire-boy-wave.pack");
                ResourceLoader.assetManager.unload("Animations/fire-boy-sleep.pack");
                ResourceLoader.assetManager.unload("Animations/fire-boy-angry.pack");
                ResourceLoader.assetManager.unload("Animations/FireBoySleeping.pack");
                ResourceLoader.assetManager.unload("Animations/FireBoyTakeDamage.pack");
                ResourceLoader.assetManager.unload("Animations/FireBoyDodge.pack");
                break;
            case 5:
                ResourceLoader.assetManager.unload("Animations/RedBaby/RedBabyIdle.pack");
                ResourceLoader.assetManager.unload("Animations/RedBaby/RedBabyWalk.pack");
                ResourceLoader.assetManager.unload("Animations/RedBaby/RedBabyWave.pack");
                ResourceLoader.assetManager.unload("Animations/RedBaby/RedBabySleeping.pack");
                ResourceLoader.assetManager.unload("Animations/RedBaby/RedBabyTakeDamage.pack");
                ResourceLoader.assetManager.unload("Animations/RedBaby/RedBabyDodge.pack");
                ResourceLoader.assetManager.unload("Animations/RedBaby/RedBabyDeath.pack");
                ResourceLoader.assetManager.unload("Animations/RedBaby/RedBabySleep.pack");
                ResourceLoader.assetManager.unload("Animations/RedBaby/RedBabyBeginCast.pack");
                ResourceLoader.assetManager.unload("Animations/RedBaby/RedBabyCasting.pack");
                break;
            case 6:
                ResourceLoader.assetManager.unload("Animations/BlueBaby/BlueBabyIdle.pack");
                ResourceLoader.assetManager.unload("Animations/BlueBaby/BlueBabyWalk.pack");
                ResourceLoader.assetManager.unload("Animations/BlueBaby/BlueBabyWave.pack");
                ResourceLoader.assetManager.unload("Animations/BlueBaby/BlueBabySleeping.pack");
                ResourceLoader.assetManager.unload("Animations/BlueBaby/BlueBabyTakeDamage.pack");
                ResourceLoader.assetManager.unload("Animations/BlueBaby/BlueBabyDodge.pack");
                ResourceLoader.assetManager.unload("Animations/BlueBaby/BlueBabyDeath.pack");
                ResourceLoader.assetManager.unload("Animations/BlueBaby/BlueBabySleep.pack");
                ResourceLoader.assetManager.unload("Animations/BlueBaby/BlueBabyBeginCast.pack");
                ResourceLoader.assetManager.unload("Animations/BlueBaby/BlueBabyCasting.pack");
                break;
            case 7:
                ResourceLoader.assetManager.unload("Animations/GreenBaby/GreenBabyIdle.pack");
                ResourceLoader.assetManager.unload("Animations/GreenBaby/GreenBabyWalk.pack");
                ResourceLoader.assetManager.unload("Animations/GreenBaby/GreenBabyWave.pack");
                ResourceLoader.assetManager.unload("Animations/GreenBaby/GreenBabySleeping.pack");
                ResourceLoader.assetManager.unload("Animations/GreenBaby/GreenBabyTakeDamage.pack");
                ResourceLoader.assetManager.unload("Animations/GreenBaby/GreenBabyDodge.pack");
                ResourceLoader.assetManager.unload("Animations/GreenBaby/GreenBabyDeath.pack");
                ResourceLoader.assetManager.unload("Animations/GreenBaby/GreenBabySleep.pack");
                ResourceLoader.assetManager.unload("Animations/GreenBaby/GreenBabyBeginCast.pack");
                ResourceLoader.assetManager.unload("Animations/GreenBaby/GreenBabyCasting.pack");
                break;
            case 8:
                ResourceLoader.assetManager.unload("Animations/EyeGuyGreen/EyeGuyIdle.pack");
                ResourceLoader.assetManager.unload("Animations/EyeGuyGreen/EyeGuyWalk.pack");
                ResourceLoader.assetManager.unload("Animations/EyeGuyGreen/EyeGuyWave.pack");
                ResourceLoader.assetManager.unload("Animations/EyeGuyGreen/EyeGuySleeping.pack");
                ResourceLoader.assetManager.unload("Animations/EyeGuyGreen/EyeGuyTakeDamage.pack");
                ResourceLoader.assetManager.unload("Animations/EyeGuyGreen/EyeGuyDodge.pack");
                ResourceLoader.assetManager.unload("Animations/EyeGuyGreen/EyeGuyCast.pack");
                break;
            case 9:
                ResourceLoader.assetManager.unload("Animations/Worm/WormIdle.pack");
                ResourceLoader.assetManager.unload("Animations/Worm/WormWalk.pack");
                ResourceLoader.assetManager.unload("Animations/Worm/WormWave.pack");
                ResourceLoader.assetManager.unload("Animations/Worm/WormSleeping.pack");
                ResourceLoader.assetManager.unload("Animations/Worm/WormTakeDamage.pack");
                ResourceLoader.assetManager.unload("Animations/Worm/WormDodge.pack");
                ResourceLoader.assetManager.unload("Animations/Worm/WormCast.pack");
                break;
            case 10:
                ResourceLoader.assetManager.unload("Animations/BabyRobot/BabyRobotIdle.pack");
                ResourceLoader.assetManager.unload("Animations/BabyRobot/BabyRobotWalk.pack");
                ResourceLoader.assetManager.unload("Animations/BabyRobot/BabyRobotWave.pack");
                ResourceLoader.assetManager.unload("Animations/BabyRobot/BabyRobotSleeping.pack");
                ResourceLoader.assetManager.unload("Animations/BabyRobot/BabyRobotTakeDamage.pack");
                ResourceLoader.assetManager.unload("Animations/BabyRobot/BabyRobotDodge.pack");
                ResourceLoader.assetManager.unload("Animations/BabyRobot/BabyRobotCast.pack");
                break;
            case 11:
                ResourceLoader.assetManager.unload("Animations/RedBlob/RedBlobIdle.pack");
                ResourceLoader.assetManager.unload("Animations/RedBlob/RedBlobWalk.pack");
                ResourceLoader.assetManager.unload("Animations/RedBlob/RedBlobWave.pack");
                ResourceLoader.assetManager.unload("Animations/RedBlob/RedBlobSleeping.pack");
                ResourceLoader.assetManager.unload("Animations/RedBlob/RedBlobTakeDamage.pack");
                ResourceLoader.assetManager.unload("Animations/RedBlob/RedBlobDodge.pack");
                ResourceLoader.assetManager.unload("Animations/RedBlob/RedBlobCast.pack");
                break;
        }
    }
}
