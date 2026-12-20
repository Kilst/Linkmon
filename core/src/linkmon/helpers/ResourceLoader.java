package com.linkmon.helpers;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.assets.loaders.TextureLoader;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.utils.Array;
import com.linkmon.game.GameClass;

/* JADX INFO: loaded from: classes.dex */
public class ResourceLoader {
    public static AssetManager assetManager;
    private static GameClass game;
    private static ResourceLoader instance;
    public static boolean loaded = false;
    public static String UIPath = "UI/UI.png";
    public static String UIAtlas = "UI/UI.pack";
    static BitmapFont fontSmall = null;
    static BitmapFont fontMedium = null;
    static BitmapFont fontSmallLarge = null;
    static BitmapFont fontLarge = null;
    static BitmapFont fontSmallSample = null;
    static BitmapFont fontMediumSample = null;
    static BitmapFont fontSmallLargeSample = null;
    static BitmapFont fontLargeSample = null;
    static BitmapFont gillFontSmall = null;
    static BitmapFont gillFontMedium = null;
    static BitmapFont gillFontSmallLarge = null;
    static BitmapFont gillFontLarge = null;

    private ResourceLoader() {
        load();
    }

    public static ResourceLoader getInstance(GameClass game1) {
        game = game1;
        if (assetManager != null) {
            assetManager.dispose();
            assetManager = null;
            loaded = false;
        }
        if (instance == null) {
            instance = new ResourceLoader();
        }
        return instance;
    }

    public static Texture getRegionFromId(int id) {
        switch (id) {
            case 0:
                Texture tex = (Texture) assetManager.get("fire-boy.png", Texture.class);
                return tex;
            case 1:
                Texture tex2 = (Texture) assetManager.get("my-robot.png", Texture.class);
                return tex2;
            case 2:
                Texture tex3 = (Texture) assetManager.get("poop.png", Texture.class);
                return tex3;
            case 3:
                Texture tex4 = (Texture) assetManager.get("meat.png", Texture.class);
                return tex4;
            case 7:
                Texture tex5 = (Texture) assetManager.get("baby-robot.png", Texture.class);
                return tex5;
            case 8:
                Texture tex6 = (Texture) assetManager.get("trainingBag.png", Texture.class);
                return tex6;
            case 11:
                Texture tex7 = (Texture) assetManager.get("ring.png", Texture.class);
                return tex7;
            case 12:
                Texture tex8 = (Texture) assetManager.get("greenPotion.png", Texture.class);
                return tex8;
            case 13:
                Texture tex9 = (Texture) assetManager.get("rainbowPotion.png", Texture.class);
                return tex9;
            case 33:
                Texture tex10 = (Texture) assetManager.get("spottedEgg.png", Texture.class);
                return tex10;
            case 55:
                Texture tex11 = (Texture) assetManager.get("redPotion.png", Texture.class);
                return tex11;
            case 56:
                Texture tex12 = (Texture) assetManager.get("fireBall.png", Texture.class);
                return tex12;
            case 57:
                Texture tex13 = (Texture) assetManager.get("bluePotion.png", Texture.class);
                return tex13;
            case 58:
                Texture tex14 = (Texture) assetManager.get("leafBall.png", Texture.class);
                return tex14;
            case 59:
                Texture tex15 = (Texture) assetManager.get("soap.png", Texture.class);
                return tex15;
            case 60:
                Texture tex16 = (Texture) assetManager.get("hand.png", Texture.class);
                return tex16;
            case 86:
                Texture tex17 = (Texture) assetManager.get("finish_line.png", Texture.class);
                return tex17;
            case 87:
                Texture tex18 = (Texture) assetManager.get("waves.png", Texture.class);
                return tex18;
            case 88:
                Texture tex19 = (Texture) assetManager.get("duck.png", Texture.class);
                return tex19;
            case 100:
                Texture tex20 = (Texture) assetManager.get("attackBeam.png", Texture.class);
                return tex20;
            case 101:
                Texture tex21 = (Texture) assetManager.get("attackBeamTail.png", Texture.class);
                return tex21;
            case 4000:
                Texture tex22 = (Texture) assetManager.get("thoughtBubble(soap).png", Texture.class);
                return tex22;
            case 4001:
                Texture tex23 = (Texture) assetManager.get("thoughtBubble(sleep).png", Texture.class);
                return tex23;
            case 4002:
                Texture tex24 = (Texture) assetManager.get("thoughtBubble(poop).png", Texture.class);
                return tex24;
            case 4003:
                Texture tex25 = (Texture) assetManager.get("thoughtBubble(food).png", Texture.class);
                return tex25;
            default:
                return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static Array<TextureAtlas.AtlasRegion>[] getLinkmonAnimFromId(int id) {
        Array<TextureAtlas.AtlasRegion>[] arrayArr = new Array[11];
        switch (id) {
            case 0:
                if (!assetManager.isLoaded("Animations/fire-baby-idle.pack")) {
                    AnimationTextureManager.loadLinkmonAnimation(0);
                }
                TextureAtlas atlas = (TextureAtlas) assetManager.get("Animations/fire-baby-idle.pack");
                arrayArr[0] = atlas.getRegions();
                TextureAtlas atlas2 = (TextureAtlas) assetManager.get("Animations/fire-baby-walk.pack");
                arrayArr[1] = atlas2.getRegions();
                TextureAtlas atlas3 = (TextureAtlas) assetManager.get("Animations/fire-baby-wave.pack");
                arrayArr[2] = atlas3.getRegions();
                TextureAtlas atlas4 = (TextureAtlas) assetManager.get("Animations/FireBaby/FireBabySleeping.pack");
                arrayArr[3] = atlas4.getRegions();
                TextureAtlas atlas5 = (TextureAtlas) assetManager.get("Animations/FireBaby/FireBabySleeping.pack");
                arrayArr[4] = atlas5.getRegions();
                TextureAtlas atlas6 = (TextureAtlas) assetManager.get("Animations/FireBaby/FireBabySleeping.pack");
                arrayArr[5] = atlas6.getRegions();
                TextureAtlas atlas7 = (TextureAtlas) assetManager.get("Animations/FireBaby/FireBabyCast.pack");
                arrayArr[6] = atlas7.getRegions();
                TextureAtlas atlas8 = (TextureAtlas) assetManager.get("Animations/FireBaby/FireBabyCast.pack");
                arrayArr[7] = atlas8.getRegions();
                TextureAtlas atlas9 = (TextureAtlas) assetManager.get("Animations/FireBaby/FireBabyTakeDamage.pack");
                arrayArr[8] = atlas9.getRegions();
                TextureAtlas atlas10 = (TextureAtlas) assetManager.get("Animations/FireBaby/FireBabyCast.pack");
                arrayArr[9] = atlas10.getRegions();
                TextureAtlas atlas11 = (TextureAtlas) assetManager.get("Animations/FireBaby/FireBabyDodge.pack");
                arrayArr[10] = atlas11.getRegions();
                return arrayArr;
            case 1:
                if (!assetManager.isLoaded("Animations/fire-boy-idle.pack")) {
                    AnimationTextureManager.loadLinkmonAnimation(1);
                }
                TextureAtlas atlas12 = (TextureAtlas) assetManager.get("Animations/fire-boy-idle.pack");
                arrayArr[0] = atlas12.getRegions();
                TextureAtlas atlas13 = (TextureAtlas) assetManager.get("Animations/fire-boy-walk.pack");
                arrayArr[1] = atlas13.getRegions();
                TextureAtlas atlas14 = (TextureAtlas) assetManager.get("Animations/fire-boy-wave.pack");
                arrayArr[2] = atlas14.getRegions();
                TextureAtlas atlas15 = (TextureAtlas) assetManager.get("Animations/FireBoySleeping.pack");
                arrayArr[3] = atlas15.getRegions();
                TextureAtlas atlas16 = (TextureAtlas) assetManager.get("Animations/fire-boy-angry.pack");
                arrayArr[4] = atlas16.getRegions();
                TextureAtlas atlas17 = (TextureAtlas) assetManager.get("Animations/FireBoySleeping.pack");
                arrayArr[5] = atlas17.getRegions();
                TextureAtlas atlas18 = (TextureAtlas) assetManager.get("Animations/FireBoyCast.pack");
                arrayArr[6] = atlas18.getRegions();
                TextureAtlas atlas19 = (TextureAtlas) assetManager.get("Animations/FireBoyCast.pack");
                arrayArr[7] = atlas19.getRegions();
                TextureAtlas atlas20 = (TextureAtlas) assetManager.get("Animations/FireBoyTakeDamage.pack");
                arrayArr[8] = atlas20.getRegions();
                TextureAtlas atlas21 = (TextureAtlas) assetManager.get("Animations/FireBoyCast.pack");
                arrayArr[9] = atlas21.getRegions();
                TextureAtlas atlas22 = (TextureAtlas) assetManager.get("Animations/fire-boy-idle.pack");
                arrayArr[10] = atlas22.getRegions();
                return arrayArr;
            case 2:
                if (!assetManager.isLoaded("Animations/fire-baby-idle.pack")) {
                    AnimationTextureManager.loadLinkmonAnimation(2);
                }
                TextureAtlas atlas23 = (TextureAtlas) assetManager.get("Animations/fire-baby-idle.pack");
                arrayArr[0] = atlas23.getRegions();
                TextureAtlas atlas24 = (TextureAtlas) assetManager.get("Animations/fire-baby-walk.pack");
                arrayArr[1] = atlas24.getRegions();
                TextureAtlas atlas25 = (TextureAtlas) assetManager.get("Animations/fire-baby-wave.pack");
                arrayArr[2] = atlas25.getRegions();
                TextureAtlas atlas26 = (TextureAtlas) assetManager.get("Animations/RedBabySleep.pack");
                arrayArr[3] = atlas26.getRegions();
                TextureAtlas atlas27 = (TextureAtlas) assetManager.get("Animations/RedBaby/RedBabySleeping.pack");
                arrayArr[4] = atlas27.getRegions();
                TextureAtlas atlas28 = (TextureAtlas) assetManager.get("Animations/RedBaby/RedBabySleeping.pack");
                arrayArr[5] = atlas28.getRegions();
                TextureAtlas atlas29 = (TextureAtlas) assetManager.get("Animations/RedBaby/RedBabyBeginCast.pack");
                arrayArr[6] = atlas29.getRegions();
                TextureAtlas atlas30 = (TextureAtlas) assetManager.get("Animations/RedBaby/RedBabyCasting.pack");
                arrayArr[7] = atlas30.getRegions();
                TextureAtlas atlas31 = (TextureAtlas) assetManager.get("Animations/RedBaby/RedBabyTakeDamage.pack");
                arrayArr[8] = atlas31.getRegions();
                TextureAtlas atlas32 = (TextureAtlas) assetManager.get("Animations/RedBaby/RedBabyDeath.pack");
                arrayArr[9] = atlas32.getRegions();
                TextureAtlas atlas33 = (TextureAtlas) assetManager.get("Animations/RedBaby/RedBabyDodge.pack");
                arrayArr[10] = atlas33.getRegions();
                return arrayArr;
            case 3:
            case 4:
            default:
                return arrayArr;
            case 5:
                if (!assetManager.isLoaded("Animations/RedBaby/RedBabyIdle.pack")) {
                    AnimationTextureManager.loadLinkmonAnimation(5);
                }
                TextureAtlas atlas34 = (TextureAtlas) assetManager.get("Animations/RedBaby/RedBabyIdle.pack");
                arrayArr[0] = atlas34.getRegions();
                TextureAtlas atlas35 = (TextureAtlas) assetManager.get("Animations/RedBaby/RedBabyWalk.pack");
                arrayArr[1] = atlas35.getRegions();
                TextureAtlas atlas36 = (TextureAtlas) assetManager.get("Animations/RedBaby/RedBabyWave.pack");
                arrayArr[2] = atlas36.getRegions();
                TextureAtlas atlas37 = (TextureAtlas) assetManager.get("Animations/RedBaby/RedBabySleep.pack");
                arrayArr[3] = atlas37.getRegions();
                TextureAtlas atlas38 = (TextureAtlas) assetManager.get("Animations/RedBaby/RedBabySleeping.pack");
                arrayArr[4] = atlas38.getRegions();
                TextureAtlas atlas39 = (TextureAtlas) assetManager.get("Animations/RedBaby/RedBabySleeping.pack");
                arrayArr[5] = atlas39.getRegions();
                TextureAtlas atlas40 = (TextureAtlas) assetManager.get("Animations/RedBaby/RedBabyBeginCast.pack");
                arrayArr[6] = atlas40.getRegions();
                TextureAtlas atlas41 = (TextureAtlas) assetManager.get("Animations/RedBaby/RedBabyCasting.pack");
                arrayArr[7] = atlas41.getRegions();
                TextureAtlas atlas42 = (TextureAtlas) assetManager.get("Animations/RedBaby/RedBabyTakeDamage.pack");
                arrayArr[8] = atlas42.getRegions();
                TextureAtlas atlas43 = (TextureAtlas) assetManager.get("Animations/RedBaby/RedBabyDeath.pack");
                arrayArr[9] = atlas43.getRegions();
                TextureAtlas atlas44 = (TextureAtlas) assetManager.get("Animations/RedBaby/RedBabyDodge.pack");
                arrayArr[10] = atlas44.getRegions();
                return arrayArr;
            case 6:
                if (!assetManager.isLoaded("Animations/BlueBaby/BlueBabyIdle.pack")) {
                    AnimationTextureManager.loadLinkmonAnimation(6);
                }
                TextureAtlas atlas45 = (TextureAtlas) assetManager.get("Animations/BlueBaby/BlueBabyIdle.pack");
                arrayArr[0] = atlas45.getRegions();
                TextureAtlas atlas46 = (TextureAtlas) assetManager.get("Animations/BlueBaby/BlueBabyWalk.pack");
                arrayArr[1] = atlas46.getRegions();
                TextureAtlas atlas47 = (TextureAtlas) assetManager.get("Animations/BlueBaby/BlueBabyWave.pack");
                arrayArr[2] = atlas47.getRegions();
                TextureAtlas atlas48 = (TextureAtlas) assetManager.get("Animations/BlueBaby/BlueBabySleep.pack");
                arrayArr[3] = atlas48.getRegions();
                TextureAtlas atlas49 = (TextureAtlas) assetManager.get("Animations/BlueBaby/BlueBabySleeping.pack");
                arrayArr[4] = atlas49.getRegions();
                TextureAtlas atlas50 = (TextureAtlas) assetManager.get("Animations/BlueBaby/BlueBabySleeping.pack");
                arrayArr[5] = atlas50.getRegions();
                TextureAtlas atlas51 = (TextureAtlas) assetManager.get("Animations/BlueBaby/BlueBabyBeginCast.pack");
                arrayArr[6] = atlas51.getRegions();
                TextureAtlas atlas52 = (TextureAtlas) assetManager.get("Animations/BlueBaby/BlueBabyCasting.pack");
                arrayArr[7] = atlas52.getRegions();
                TextureAtlas atlas53 = (TextureAtlas) assetManager.get("Animations/BlueBaby/BlueBabyTakeDamage.pack");
                arrayArr[8] = atlas53.getRegions();
                TextureAtlas atlas54 = (TextureAtlas) assetManager.get("Animations/BlueBaby/BlueBabyDeath.pack");
                arrayArr[9] = atlas54.getRegions();
                TextureAtlas atlas55 = (TextureAtlas) assetManager.get("Animations/BlueBaby/BlueBabyDodge.pack");
                arrayArr[10] = atlas55.getRegions();
                return arrayArr;
            case 7:
                if (!assetManager.isLoaded("Animations/GreenBaby/GreenBabyIdle.pack")) {
                    AnimationTextureManager.loadLinkmonAnimation(7);
                }
                TextureAtlas atlas56 = (TextureAtlas) assetManager.get("Animations/GreenBaby/GreenBabyIdle.pack");
                arrayArr[0] = atlas56.getRegions();
                TextureAtlas atlas57 = (TextureAtlas) assetManager.get("Animations/GreenBaby/GreenBabyWalk.pack");
                arrayArr[1] = atlas57.getRegions();
                TextureAtlas atlas58 = (TextureAtlas) assetManager.get("Animations/GreenBaby/GreenBabyWave.pack");
                arrayArr[2] = atlas58.getRegions();
                TextureAtlas atlas59 = (TextureAtlas) assetManager.get("Animations/GreenBaby/GreenBabySleep.pack");
                arrayArr[3] = atlas59.getRegions();
                TextureAtlas atlas60 = (TextureAtlas) assetManager.get("Animations/GreenBaby/GreenBabySleeping.pack");
                arrayArr[4] = atlas60.getRegions();
                TextureAtlas atlas61 = (TextureAtlas) assetManager.get("Animations/GreenBaby/GreenBabySleeping.pack");
                arrayArr[5] = atlas61.getRegions();
                TextureAtlas atlas62 = (TextureAtlas) assetManager.get("Animations/GreenBaby/GreenBabyBeginCast.pack");
                arrayArr[6] = atlas62.getRegions();
                TextureAtlas atlas63 = (TextureAtlas) assetManager.get("Animations/GreenBaby/GreenBabyCasting.pack");
                arrayArr[7] = atlas63.getRegions();
                TextureAtlas atlas64 = (TextureAtlas) assetManager.get("Animations/GreenBaby/GreenBabyTakeDamage.pack");
                arrayArr[8] = atlas64.getRegions();
                TextureAtlas atlas65 = (TextureAtlas) assetManager.get("Animations/GreenBaby/GreenBabyDeath.pack");
                arrayArr[9] = atlas65.getRegions();
                TextureAtlas atlas66 = (TextureAtlas) assetManager.get("Animations/GreenBaby/GreenBabyDodge.pack");
                arrayArr[10] = atlas66.getRegions();
                return arrayArr;
            case 8:
                if (!assetManager.isLoaded("Animations/EyeGuyGreen/EyeGuyIdle.pack")) {
                    AnimationTextureManager.loadLinkmonAnimation(8);
                }
                TextureAtlas atlas67 = (TextureAtlas) assetManager.get("Animations/EyeGuyGreen/EyeGuyIdle.pack");
                arrayArr[0] = atlas67.getRegions();
                TextureAtlas atlas68 = (TextureAtlas) assetManager.get("Animations/EyeGuyGreen/EyeGuyWalk.pack");
                arrayArr[1] = atlas68.getRegions();
                TextureAtlas atlas69 = (TextureAtlas) assetManager.get("Animations/EyeGuyGreen/EyeGuyWave.pack");
                arrayArr[2] = atlas69.getRegions();
                TextureAtlas atlas70 = (TextureAtlas) assetManager.get("Animations/EyeGuyGreen/EyeGuySleeping.pack");
                arrayArr[3] = atlas70.getRegions();
                TextureAtlas atlas71 = (TextureAtlas) assetManager.get("Animations/EyeGuyGreen/EyeGuySleeping.pack");
                arrayArr[4] = atlas71.getRegions();
                TextureAtlas atlas72 = (TextureAtlas) assetManager.get("Animations/EyeGuyGreen/EyeGuySleeping.pack");
                arrayArr[5] = atlas72.getRegions();
                TextureAtlas atlas73 = (TextureAtlas) assetManager.get("Animations/EyeGuyGreen/EyeGuyCast.pack");
                arrayArr[6] = atlas73.getRegions();
                TextureAtlas atlas74 = (TextureAtlas) assetManager.get("Animations/EyeGuyGreen/EyeGuyCast.pack");
                arrayArr[7] = atlas74.getRegions();
                TextureAtlas atlas75 = (TextureAtlas) assetManager.get("Animations/EyeGuyGreen/EyeGuyTakeDamage.pack");
                arrayArr[8] = atlas75.getRegions();
                TextureAtlas atlas76 = (TextureAtlas) assetManager.get("Animations/EyeGuyGreen/EyeGuySleeping.pack");
                arrayArr[9] = atlas76.getRegions();
                TextureAtlas atlas77 = (TextureAtlas) assetManager.get("Animations/EyeGuyGreen/EyeGuyDodge.pack");
                arrayArr[10] = atlas77.getRegions();
                return arrayArr;
            case 9:
                if (!assetManager.isLoaded("Animations/Worm/WormIdle.pack")) {
                    AnimationTextureManager.loadLinkmonAnimation(9);
                    Gdx.app.log("ResourceLoader", "Loading WormRed animations");
                }
                TextureAtlas atlas78 = (TextureAtlas) assetManager.get("Animations/Worm/WormIdle.pack");
                arrayArr[0] = atlas78.getRegions();
                TextureAtlas atlas79 = (TextureAtlas) assetManager.get("Animations/Worm/WormWalk.pack");
                arrayArr[1] = atlas79.getRegions();
                TextureAtlas atlas80 = (TextureAtlas) assetManager.get("Animations/Worm/WormWave.pack");
                arrayArr[2] = atlas80.getRegions();
                TextureAtlas atlas81 = (TextureAtlas) assetManager.get("Animations/Worm/WormSleeping.pack");
                arrayArr[3] = atlas81.getRegions();
                TextureAtlas atlas82 = (TextureAtlas) assetManager.get("Animations/Worm/WormSleeping.pack");
                arrayArr[4] = atlas82.getRegions();
                TextureAtlas atlas83 = (TextureAtlas) assetManager.get("Animations/Worm/WormSleeping.pack");
                arrayArr[5] = atlas83.getRegions();
                TextureAtlas atlas84 = (TextureAtlas) assetManager.get("Animations/Worm/WormCast.pack");
                arrayArr[6] = atlas84.getRegions();
                TextureAtlas atlas85 = (TextureAtlas) assetManager.get("Animations/Worm/WormCast.pack");
                arrayArr[7] = atlas85.getRegions();
                TextureAtlas atlas86 = (TextureAtlas) assetManager.get("Animations/Worm/WormTakeDamage.pack");
                arrayArr[8] = atlas86.getRegions();
                TextureAtlas atlas87 = (TextureAtlas) assetManager.get("Animations/Worm/WormSleeping.pack");
                arrayArr[9] = atlas87.getRegions();
                TextureAtlas atlas88 = (TextureAtlas) assetManager.get("Animations/Worm/WormDodge.pack");
                arrayArr[10] = atlas88.getRegions();
                return arrayArr;
            case 10:
                if (!assetManager.isLoaded("Animations/BabyRobot/BabyRobotIdle.pack")) {
                    AnimationTextureManager.loadLinkmonAnimation(10);
                }
                TextureAtlas atlas89 = (TextureAtlas) assetManager.get("Animations/BabyRobot/BabyRobotIdle.pack");
                arrayArr[0] = atlas89.getRegions();
                TextureAtlas atlas90 = (TextureAtlas) assetManager.get("Animations/BabyRobot/BabyRobotWalk.pack");
                arrayArr[1] = atlas90.getRegions();
                TextureAtlas atlas91 = (TextureAtlas) assetManager.get("Animations/BabyRobot/BabyRobotWave.pack");
                arrayArr[2] = atlas91.getRegions();
                TextureAtlas atlas92 = (TextureAtlas) assetManager.get("Animations/BabyRobot/BabyRobotSleeping.pack");
                arrayArr[3] = atlas92.getRegions();
                TextureAtlas atlas93 = (TextureAtlas) assetManager.get("Animations/BabyRobot/BabyRobotSleeping.pack");
                arrayArr[4] = atlas93.getRegions();
                TextureAtlas atlas94 = (TextureAtlas) assetManager.get("Animations/BabyRobot/BabyRobotSleeping.pack");
                arrayArr[5] = atlas94.getRegions();
                TextureAtlas atlas95 = (TextureAtlas) assetManager.get("Animations/BabyRobot/BabyRobotCast.pack");
                arrayArr[6] = atlas95.getRegions();
                TextureAtlas atlas96 = (TextureAtlas) assetManager.get("Animations/BabyRobot/BabyRobotCast.pack");
                arrayArr[7] = atlas96.getRegions();
                TextureAtlas atlas97 = (TextureAtlas) assetManager.get("Animations/BabyRobot/BabyRobotTakeDamage.pack");
                arrayArr[8] = atlas97.getRegions();
                TextureAtlas atlas98 = (TextureAtlas) assetManager.get("Animations/BabyRobot/BabyRobotSleeping.pack");
                arrayArr[9] = atlas98.getRegions();
                TextureAtlas atlas99 = (TextureAtlas) assetManager.get("Animations/BabyRobot/BabyRobotDodge.pack");
                arrayArr[10] = atlas99.getRegions();
                return arrayArr;
            case 11:
                if (!assetManager.isLoaded("Animations/RedBlob/RedBlobIdle.pack")) {
                    AnimationTextureManager.loadLinkmonAnimation(11);
                }
                TextureAtlas atlas100 = (TextureAtlas) assetManager.get("Animations/RedBlob/RedBlobIdle.pack");
                arrayArr[0] = atlas100.getRegions();
                TextureAtlas atlas101 = (TextureAtlas) assetManager.get("Animations/RedBlob/RedBlobWalk.pack");
                arrayArr[1] = atlas101.getRegions();
                TextureAtlas atlas102 = (TextureAtlas) assetManager.get("Animations/RedBlob/RedBlobWave.pack");
                arrayArr[2] = atlas102.getRegions();
                TextureAtlas atlas103 = (TextureAtlas) assetManager.get("Animations/RedBlob/RedBlobSleeping.pack");
                arrayArr[3] = atlas103.getRegions();
                TextureAtlas atlas104 = (TextureAtlas) assetManager.get("Animations/RedBlob/RedBlobSleeping.pack");
                arrayArr[4] = atlas104.getRegions();
                TextureAtlas atlas105 = (TextureAtlas) assetManager.get("Animations/RedBlob/RedBlobSleeping.pack");
                arrayArr[5] = atlas105.getRegions();
                TextureAtlas atlas106 = (TextureAtlas) assetManager.get("Animations/RedBlob/RedBlobCast.pack");
                arrayArr[6] = atlas106.getRegions();
                TextureAtlas atlas107 = (TextureAtlas) assetManager.get("Animations/RedBlob/RedBlobCast.pack");
                arrayArr[7] = atlas107.getRegions();
                TextureAtlas atlas108 = (TextureAtlas) assetManager.get("Animations/RedBlob/RedBlobTakeDamage.pack");
                arrayArr[8] = atlas108.getRegions();
                TextureAtlas atlas109 = (TextureAtlas) assetManager.get("Animations/RedBlob/RedBlobSleeping.pack");
                arrayArr[9] = atlas109.getRegions();
                TextureAtlas atlas110 = (TextureAtlas) assetManager.get("Animations/RedBlob/RedBlobDodge.pack");
                arrayArr[10] = atlas110.getRegions();
                return arrayArr;
        }
    }

    public static void load() {
        if (assetManager == null) {
            assetManager = new AssetManager();
            TextureLoader.TextureParameter param = new TextureLoader.TextureParameter();
            param.minFilter = Texture.TextureFilter.MipMapLinearLinear;
            param.magFilter = Texture.TextureFilter.Linear;
            assetManager.load("soap.png", Texture.class);
            assetManager.load("hand.png", Texture.class);
            assetManager.load("background.png", Texture.class);
            assetManager.load("battleBackground.png", Texture.class);
            assetManager.load("battleIntroBackground.png", Texture.class);
            assetManager.load("battleTowerBackgroundClouds.png", Texture.class);
            assetManager.load("battleTowerBackgroundSky.png", Texture.class);
            assetManager.load("battleTowerBackgroundTower.png", Texture.class);
            assetManager.load("bigContainer.png", Texture.class);
            assetManager.load("bigContainerBlue.png", Texture.class);
            assetManager.load("blueContainer.png", Texture.class);
            assetManager.load("evolutionBackground.png", Texture.class);
            assetManager.load("feedBackground.png", Texture.class);
            assetManager.load("greenContainer.png", Texture.class);
            assetManager.load("shopBackground.png", Texture.class);
            assetManager.load("statsBackground.png", Texture.class);
            assetManager.load("trainingBackground.png", Texture.class);
            assetManager.load("UI/statsBackground.png", Texture.class);
            assetManager.load("UI/ringGrabBackground.png", Texture.class);
            assetManager.load("leafBall.png", Texture.class);
            assetManager.load("whitePotion.png", Texture.class);
            assetManager.load("redPotion.png", Texture.class);
            assetManager.load("bluePotion.png", Texture.class);
            assetManager.load("greenPotion.png", Texture.class);
            assetManager.load("rainbowPotion.png", Texture.class);
            assetManager.load("ring.png", Texture.class);
            assetManager.load("fireBall.png", Texture.class);
            assetManager.load("duck.png", Texture.class);
            assetManager.load("finish_line.png", Texture.class);
            assetManager.load("waves.png", Texture.class);
            assetManager.load("attackBeam.png", Texture.class);
            assetManager.load("attackBeamTail.png", Texture.class);
            assetManager.load("trainingBag.png", Texture.class);
            assetManager.load("spottedEgg.png", Texture.class);
            assetManager.load("baby-robot.png", Texture.class);
            assetManager.load("my-robot.png", Texture.class);
            assetManager.load("fire-boy.png", Texture.class);
            assetManager.load("meat.png", Texture.class);
            assetManager.load("starBall.png", Texture.class);
            assetManager.load("poopaScoopa.png", Texture.class);
            assetManager.load("syringe.png", Texture.class);
            assetManager.load("poop.png", Texture.class);
            assetManager.load("thoughtBubble(food).png", Texture.class);
            assetManager.load("thoughtBubble(poop).png", Texture.class);
            assetManager.load("thoughtBubble(sleep).png", Texture.class);
            assetManager.load("thoughtBubble(soap).png", Texture.class);
            assetManager.load("Animations/PoopaScoopa/PoopaScoopa.pack", TextureAtlas.class);
            assetManager.load(UIPath, Texture.class);
            assetManager.load(UIAtlas, TextureAtlas.class);
            assetManager.load(SoundFilePath.BUTTON_ACCEPT, Sound.class);
            assetManager.load(SoundFilePath.BUTTON_DECLINE, Sound.class);
            assetManager.load(SoundFilePath.DING, Sound.class);
            assetManager.load(SoundFilePath.BEEP, Sound.class);
            assetManager.load(SoundFilePath.BEEP_FINAL, Sound.class);
            assetManager.load("Sounds/UI/textTick.wav", Sound.class);
            assetManager.load(SoundFilePath.HAPPY, Sound.class);
            assetManager.load(SoundFilePath.SOAP, Sound.class);
            assetManager.load(SoundFilePath.PAT, Sound.class);
            assetManager.load(SoundFilePath.RING_COLLECT, Sound.class);
            FileHandle exoFile = Gdx.files.internal("UI/lut.ttf");
            fontSmall = createFont(exoFile, 18, 1);
            fontMedium = createFont(exoFile, 36, 2);
            fontSmallLarge = createFont(exoFile, 46, 3);
            fontLarge = createFont(exoFile, 48, 3);
            FileHandle sample = Gdx.files.internal("UI/samplefont.ttf");
            fontSmallSample = createFont(sample, 18, 1);
            fontMediumSample = createFont(sample, 36, 2);
            fontLargeSample = createFont(sample, 48, 3);
            FileHandle gillSans = Gdx.files.internal("UI/gill-sans-ultra-bold.ttf");
            gillFontSmall = createFont(gillSans, 18, 1);
            gillFontMedium = createFont(gillSans, 36, 2);
            gillFontSmallLarge = createFont(gillSans, 48, 5);
            gillFontLarge = createFont(gillSans, 64, 6);
        }
        loaded = true;
    }

    private static BitmapFont createFont(FileHandle fileHandle, int size, int borderWidth) {
        FreeTypeFontGenerator generator = new FreeTypeFontGenerator(fileHandle);
        FreeTypeFontGenerator.FreeTypeFontParameter parameter = new FreeTypeFontGenerator.FreeTypeFontParameter();
        parameter.size = size;
        parameter.borderWidth = borderWidth;
        BitmapFont font = generator.generateFont(parameter);
        generator.dispose();
        return font;
    }

    public static void dispose() {
        assetManager.unload("hand.png");
        assetManager.unload("soap.png");
        assetManager.unload("background.png");
        assetManager.unload("battleBackground.png");
        assetManager.unload("battleIntroBackground.png");
        assetManager.unload("battleTowerBackgroundClouds.png");
        assetManager.unload("battleTowerBackgroundSky.png");
        assetManager.unload("battleTowerBackgroundTower.png");
        assetManager.unload("bigContainer.png");
        assetManager.unload("bigContainerBlue.png");
        assetManager.unload("blueContainer.png");
        assetManager.unload("evolutionBackground.png");
        assetManager.unload("feedBackground.png");
        assetManager.unload("greenContainer.png");
        assetManager.unload("shopBackground.png");
        assetManager.unload("statsBackground.png");
        assetManager.unload("trainingBackground.png");
        assetManager.unload("UI/statsBackground.png");
        assetManager.unload("UI/ringGrabBackground.png");
        assetManager.unload("leafBall.png");
        assetManager.unload("whitePotion.png");
        assetManager.unload("redPotion.png");
        assetManager.unload("bluePotion.png");
        assetManager.unload("greenPotion.png");
        assetManager.unload("rainbowPotion.png");
        assetManager.unload("ring.png");
        assetManager.unload("fireBall.png");
        assetManager.unload("duck.png");
        assetManager.unload("finish_line.png");
        assetManager.unload("waves.png");
        assetManager.unload("attackBeam.png");
        assetManager.unload("attackBeamTail.png");
        assetManager.unload("trainingBag.png");
        assetManager.unload("spottedEgg.png");
        assetManager.unload("baby-robot.png");
        assetManager.unload("my-robot.png");
        assetManager.unload("fire-boy.png");
        assetManager.unload("meat.png");
        assetManager.unload("starBall.png");
        assetManager.unload("poopaScoopa.png");
        assetManager.unload("syringe.png");
        assetManager.unload("poop.png");
        assetManager.unload("thoughtBubble(food).png");
        assetManager.unload("thoughtBubble(poop).png");
        assetManager.unload("thoughtBubble(sleep).png");
        assetManager.unload("thoughtBubble(soap).png");
        assetManager.unload("Animations/fire-baby-idle.pack");
        assetManager.unload("Animations/fire-baby-walk.pack");
        assetManager.unload("Animations/fire-baby-wave.pack");
        assetManager.unload("Animations/fire-boy-idle.pack");
        assetManager.unload("Animations/fire-boy-walk.pack");
        assetManager.unload("Animations/fire-boy-wave.pack");
        assetManager.unload("Animations/fire-boy-sleep.pack");
        assetManager.unload("Animations/fire-boy-angry.pack");
        assetManager.unload("Animations/eyeGuy-walk.pack");
        assetManager.unload("Animations/eyeGuy-idle.pack");
        assetManager.unload("Animations/RedBaby/RedBabyIdle.pack");
        assetManager.unload("Animations/RedBaby/RedBabyWalk.pack");
        assetManager.unload("Animations/RedBaby/RedBabyWave.pack");
        assetManager.unload("Animations/RedBaby/RedBabySleep.pack");
        assetManager.unload("Animations/RedBaby/RedBabyTakeDamage.pack");
        assetManager.unload("Animations/RedBaby/RedBabyDodge.pack");
        assetManager.unload("Animations/RedBaby/RedBabyDeath.pack");
        assetManager.unload("Animations/RedBaby/RedBabySleep.pack");
        assetManager.unload("Animations/RedBaby/RedBabyBeginCast.pack");
        assetManager.unload("Animations/RedBaby/RedBabyCasting.pack");
        assetManager.unload("Animations/GreenBaby/GreenBabyIdle.pack");
        assetManager.unload("Animations/GreenBaby/GreenBabyWalk.pack");
        assetManager.unload("Animations/GreenBaby/GreenBabyWave.pack");
        assetManager.unload("Animations/GreenBaby/GreenBabySleeping.pack");
        assetManager.unload("Animations/GreenBaby/GreenBabyTakeDamage.pack");
        assetManager.unload("Animations/GreenBaby/GreenBabyDodge.pack");
        assetManager.unload("Animations/GreenBaby/GreenBabyDeath.pack");
        assetManager.unload("Animations/GreenBaby/GreenBabySleep.pack");
        assetManager.unload("Animations/GreenBaby/GreenBabyBeginCast.pack");
        assetManager.unload("Animations/GreenBaby/GreenBabyCasting.pack");
        assetManager.unload("Animations/BlueBaby/BlueBabyIdle.pack");
        assetManager.unload("Animations/BlueBaby/BlueBabyWalk.pack");
        assetManager.unload("Animations/BlueBaby/BlueBabyWave.pack");
        assetManager.unload("Animations/BlueBaby/BlueBabySleeping.pack");
        assetManager.unload("Animations/BlueBaby/BlueBabyTakeDamage.pack");
        assetManager.unload("Animations/BlueBaby/BlueBabyDodge.pack");
        assetManager.unload("Animations/BlueBaby/BlueBabyDeath.pack");
        assetManager.unload("Animations/BlueBaby/BlueBabySleep.pack");
        assetManager.unload("Animations/BlueBaby/BlueBabyBeginCast.pack");
        assetManager.unload("Animations/BlueBaby/BlueBabyCasting.pack");
        assetManager.unload("Animations/EyeGuyGreen/EyeGuyIdle.pack");
        assetManager.unload("Animations/EyeGuyGreen/EyeGuyWalk.pack");
        assetManager.unload("Animations/EyeGuyGreen/EyeGuyWave.pack");
        assetManager.unload("Animations/EyeGuyGreen/EyeGuySleeping.pack");
        assetManager.unload("Animations/EyeGuyGreen/EyeGuyTakeDamage.pack");
        assetManager.unload("Animations/EyeGuyGreen/EyeGuyDodge.pack");
        assetManager.unload("Animations/EyeGuyGreen/EyeGuyCast.pack");
        assetManager.unload("Animations/Worm/WormIdle.pack");
        assetManager.unload("Animations/Worm/WormWalk.pack");
        assetManager.unload("Animations/Worm/WormWave.pack");
        assetManager.unload("Animations/Worm/WormSleeping.pack");
        assetManager.unload("Animations/Worm/WormTakeDamage.pack");
        assetManager.unload("Animations/Worm/WormDodge.pack");
        assetManager.unload("Animations/Worm/WormCast.pack");
        assetManager.unload("Animations/BabyRobot/BabyRobotIdle.pack");
        assetManager.unload("Animations/BabyRobot/BabyRobotWalk.pack");
        assetManager.unload("Animations/BabyRobot/BabyRobotWave.pack");
        assetManager.unload("Animations/BabyRobot/BabyRobotSleeping.pack");
        assetManager.unload("Animations/BabyRobot/BabyRobotTakeDamage.pack");
        assetManager.unload("Animations/BabyRobot/BabyRobotDodge.pack");
        assetManager.unload("Animations/BabyRobot/BabyRobotCast.pack");
        assetManager.unload("Animations/PoopaScoopa/PoopaScoopa.pack");
        assetManager.unload(UIPath);
        assetManager.unload(UIAtlas);
        assetManager.unload(SoundFilePath.BUTTON_ACCEPT);
        assetManager.unload(SoundFilePath.BUTTON_DECLINE);
        assetManager.unload(SoundFilePath.DING);
        assetManager.unload(SoundFilePath.BEEP);
        assetManager.unload(SoundFilePath.BEEP_FINAL);
        assetManager.unload("Sounds/UI/textTick.wav");
        assetManager.unload(SoundFilePath.HAPPY);
        assetManager.unload(SoundFilePath.SOAP);
        assetManager.unload(SoundFilePath.PAT);
        assetManager.unload(SoundFilePath.RING_COLLECT);
        loaded = false;
    }

    public static Array<TextureAtlas.AtlasRegion> getAnimationFromId(int id) {
        switch (id) {
            case 5:
                TextureAtlas atlas = new TextureAtlas("Animations/PoopaScoopa/PoopaScoopa.pack");
                Array<TextureAtlas.AtlasRegion> region = atlas.getRegions();
                return region;
            default:
                return null;
        }
    }

    public static Texture getItemRegionFromId(int id) {
        switch (id) {
            case 3:
                Texture tex = (Texture) assetManager.get("meat.png", Texture.class);
                return tex;
            case 4:
                Texture tex2 = (Texture) assetManager.get("meat.png", Texture.class);
                return tex2;
            case 5:
                Texture tex3 = (Texture) assetManager.get("poopaScoopa.png", Texture.class);
                return tex3;
            case 6:
                Texture tex4 = (Texture) assetManager.get("rainbowPotion.png", Texture.class);
                return tex4;
            case 7:
                Texture tex5 = (Texture) assetManager.get("syringe.png", Texture.class);
                return tex5;
            case 12:
                Texture tex6 = (Texture) assetManager.get("greenPotion.png", Texture.class);
                return tex6;
            case 13:
                Texture tex7 = (Texture) assetManager.get("rainbowPotion.png", Texture.class);
                return tex7;
            case 55:
                Texture tex8 = (Texture) assetManager.get("redPotion.png", Texture.class);
                return tex8;
            case 57:
                Texture tex9 = (Texture) assetManager.get("bluePotion.png", Texture.class);
                return tex9;
            default:
                return null;
        }
    }

    public static BitmapFont getSampleFont(String size) {
        if (size.matches("small")) {
            return fontSmallSample;
        }
        if (size.matches("medium")) {
            return fontMediumSample;
        }
        return fontLargeSample;
    }

    public static BitmapFont getLutFont(String size) {
        if (size.matches("small")) {
            return fontSmall;
        }
        if (size.matches("medium")) {
            return fontMedium;
        }
        if (size.matches("smallLarge")) {
            return fontSmallLarge;
        }
        return fontLarge;
    }

    public static BitmapFont getGillFont(String size) {
        if (size.matches("small")) {
            return gillFontSmall;
        }
        if (size.matches("medium")) {
            return gillFontMedium;
        }
        if (size.matches("smallLarge")) {
            return gillFontSmallLarge;
        }
        return gillFontLarge;
    }
}
