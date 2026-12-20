package com.linkmon.controller;

import com.badlogic.gdx.scenes.scene2d.Group;
import com.linkmon.controller.services.ShopService;
import com.linkmon.controller.services.notifcationsystem.NotificationService;
import com.linkmon.controller.services.savesystem.SettingsSaveService;
import com.linkmon.eventmanager.EventManager;
import com.linkmon.game.GameClass;
import com.linkmon.model.MService;
import com.linkmon.model.gameobject.LibgdxObjectFactory;
import com.linkmon.model.gameobject.ObjectFactory;

/* JADX INFO: loaded from: classes.dex */
public class ControllerService {
    private EventManager eManager;
    private GameClass game;
    private LibgdxInputController inputController;
    private LinkmonController linkmonController;
    private LocalBattleController localBattleController;
    private MService mService;
    private MiniGameController miniGameController;
    private NetworkController networkController;
    private NotificationService notificationService;
    private OnlineBattleController onlineBattleController;
    private LibgdxParticleController particleController;
    private PlayerController playerController;
    private LibgdxScreenController screenController;
    private SettingsSaveService settingsController;
    private ShopService shopController;
    private SoundController soundController;
    private WorldController worldController;

    public ControllerService(GameClass game, Group ui, EventManager eManager, SoundController sound, SettingsSaveService settings, NotificationService notificationService) {
        ObjectFactory.init(new LibgdxObjectFactory(), eManager);
        this.eManager = eManager;
        this.game = game;
        this.settingsController = settings;
        this.soundController = sound;
        this.screenController = new LibgdxScreenController(game, ui, eManager, this);
        this.inputController = new LibgdxInputController(eManager, game);
        this.particleController = new LibgdxParticleController(eManager);
        eManager.addScreenListener(this.screenController);
        eManager.addScreenListener(this.soundController);
        this.mService = new MService(eManager);
        this.notificationService = notificationService;
        notificationService.addControllerService(this);
    }

    public void create() {
        this.playerController = new PlayerController(this.mService);
        this.linkmonController = new LinkmonController(this.mService.getPlayer().getLinkmon());
        this.playerController.addLinkmonController(this.linkmonController);
        this.shopController = new ShopService(this.mService.getShop(), this.mService.getPlayer());
        this.worldController = new WorldController(this.mService.getWorld(), this.eManager);
        this.onlineBattleController = new OnlineBattleController(this.mService.getPlayer(), this.eManager, this.worldController);
        this.networkController = new NetworkController(this.eManager, this.mService.getPlayer(), this.onlineBattleController);
        this.localBattleController = new LocalBattleController(this.mService.getPlayer(), this.eManager, this.playerController, this.worldController);
        this.miniGameController = new MiniGameController(this.eManager, this.worldController);
        this.eManager.addScreenListener(this.playerController);
        this.eManager.addScreenListener(this.linkmonController);
        this.eManager.addScreenListener(this.shopController);
        this.eManager.addScreenListener(this.worldController);
        this.eManager.addScreenListener(this.networkController);
        this.eManager.addNetworkListener(this.networkController);
        this.eManager.addScreenListener(this.localBattleController);
    }

    public void update() {
        this.screenController.update();
        this.worldController.update();
        this.playerController.update();
        this.localBattleController.update();
        this.onlineBattleController.update();
        this.miniGameController.update();
        this.soundController.update();
    }

    public LibgdxParticleController getParticleController() {
        return this.particleController;
    }

    public LibgdxInputController getInputController() {
        return this.inputController;
    }

    public WorldController getWorldController() {
        return this.worldController;
    }

    public void saveGame() {
        this.mService.saveGame();
    }

    public void close() {
        this.networkController.close();
    }

    public LocalBattleController getLocalBattleController() {
        return this.localBattleController;
    }

    public PlayerController getPlayerController() {
        return this.playerController;
    }

    public LinkmonController getLinkmonController() {
        return this.linkmonController;
    }

    public SoundController getSoundController() {
        return this.soundController;
    }

    public SettingsSaveService getSettingsController() {
        return this.settingsController;
    }

    public LibgdxScreenController getScreenController() {
        return this.screenController;
    }

    public OnlineBattleController getOnlineBattleController() {
        return this.onlineBattleController;
    }

    public NotificationService getNotificationService() {
        return this.notificationService;
    }

    public void newGame(int choice) {
        this.mService.newGame(choice);
    }
}
