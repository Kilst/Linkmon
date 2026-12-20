package com.linkmon.game;

import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputMultiplexer;
import com.badlogic.gdx.InputProcessor;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.input.GestureDetector;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.linkmon.controller.ControllerService;
import com.linkmon.controller.MiniGameController;
import com.linkmon.controller.SoundController;
import com.linkmon.controller.services.messagesystem.LibgdxMessageService;
import com.linkmon.controller.services.notifcationsystem.INotifications;
import com.linkmon.controller.services.notifcationsystem.NotificationService;
import com.linkmon.controller.services.savesystem.SettingsSaveService;
import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.screen.ScreenEvent;
import com.linkmon.eventmanager.screen.ScreenEvents;
import com.linkmon.helpers.AnimationTextureManager;
import com.linkmon.helpers.HelpMessages;
import com.linkmon.helpers.ResourceLoader;
import com.linkmon.view.LibgdxWorldRenderer;
import com.linkmon.view.UIRenderer;
import com.linkmon.view.screens.LoadingScreen;
import com.linkmon.view.screens.TransitionalLoadingScreen;
import com.linkmon.view.screens.widgets.LocalMessageBox;

/* JADX INFO: loaded from: classes.dex */
public class GameClass extends Game implements ApplicationListener, InputProcessor {
    SpriteBatch batch;
    public OrthographicCamera camera;
    private ControllerService controllerService;
    Screen currentScreen;
    private EventManager eManager;
    MiniGameController game;
    GestureDetector gd;
    private HelpMessages help;
    InputMultiplexer im;
    Screen loadingScreen;
    LibgdxMessageService messages;
    private INotifications nHandler;
    NotificationService notificationService;
    private ControllerService service;
    SettingsSaveService settings;
    SoundController sound;
    public UIRenderer uiRenderer;
    public FitViewport viewport;
    private LibgdxWorldRenderer worldRenderer;
    private boolean saveLoaded = true;
    public boolean gameLoaded = false;
    LocalMessageBox quit = null;

    public GameClass() {
    }

    public GameClass(INotifications nHandler) {
        try {
            this.nHandler = nHandler;
            nHandler.clearNotification();
        } catch (Exception e) {
        }
    }

    @Override // com.badlogic.gdx.Game, com.badlogic.gdx.ApplicationListener
    public void pause() {
        if (this.gameLoaded) {
            this.service.getNotificationService().setNotifications();
            this.service.saveGame();
            this.settings.save();
            this.gameLoaded = false;
        }
        Gdx.app.exit();
    }

    @Override // com.badlogic.gdx.Game, com.badlogic.gdx.ApplicationListener
    public void resume() {
        try {
            this.nHandler.clearNotification();
        } catch (Exception e) {
        }
    }

    @Override // com.badlogic.gdx.ApplicationListener
    public void create() {
        try {
            this.nHandler.clearNotification();
        } catch (Exception e) {
        }
        Gdx.input.setCatchBackKey(true);
        this.eManager = new EventManager();
        this.batch = new SpriteBatch();
        this.camera = new OrthographicCamera();
        this.camera.setToOrtho(false, 1280.0f, 720.0f);
        this.viewport = new FitViewport(1280.0f, 720.0f, this.camera);
        this.viewport.apply();
        this.uiRenderer = new UIRenderer(this, this.eManager);
        this.messages = new LibgdxMessageService(this.eManager, this.uiRenderer.ui);
        AnimationTextureManager.addeManager(this.eManager);
        AnimationTextureManager.addUiGroup(this.uiRenderer.ui);
        ResourceLoader.getInstance(this);
        this.sound = new SoundController();
        this.notificationService = new NotificationService(this.nHandler);
        this.settings = new SettingsSaveService(this.sound, this.notificationService);
        this.sound.onNotify(new ScreenEvent(ScreenEvents.PLAY_THEME_MUSIC));
        setScreen(new LoadingScreen(this, this.uiRenderer.ui, this.eManager, this.sound));
        ResourceLoader.load();
    }

    public void loadGame() {
        System.gc();
        this.service = new ControllerService(this, this.uiRenderer.ui, this.eManager, this.sound, this.settings, this.notificationService);
        FileHandle file = null;
        try {
            file = Gdx.files.local("playerSave.sav");
            this.saveLoaded = true;
        } catch (Exception e) {
        }
        if (file.exists()) {
            this.service.create();
            startGame(this.service.getPlayerController().getLinkmonId());
        } else {
            this.service.getScreenController().swapScreen(13);
        }
        this.uiRenderer.addParticleLoader(this.service.getParticleController().getUILoader());
        TopLayerInput input = new TopLayerInput(this.eManager, this);
        this.im = new InputMultiplexer();
        this.im.addProcessor(input.gd);
        this.im.addProcessor(this.uiRenderer.stage);
        this.im.addProcessor(this.service.getInputController().gd);
        this.im.addProcessor(this);
        Gdx.input.setInputProcessor(this.im);
    }

    public void startGame(int linkmonId) {
        AnimationTextureManager.loadLinkmonAnimation(linkmonId);
        this.service.getScreenController().swapScreen(0);
        this.worldRenderer = new LibgdxWorldRenderer(this.service.getWorldController().getWorld());
        this.worldRenderer.addParticleLoader(this.service.getParticleController().getWorldLoader());
        this.gameLoaded = true;
    }

    @Override // com.badlogic.gdx.Game, com.badlogic.gdx.ApplicationListener
    public void render() {
        this.camera.update();
        Gdx.gl.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        this.uiRenderer.stage.getBatch().setProjectionMatrix(this.camera.projection);
        this.batch.setProjectionMatrix(this.camera.combined);
        if (!ResourceLoader.assetManager.update() && !(getScreen() instanceof TransitionalLoadingScreen) && this.service != null) {
            this.service.getScreenController().swapScreen(81);
        }
        if (this.gameLoaded && ResourceLoader.assetManager.update()) {
            if (this.worldRenderer.getWorld() != this.service.getWorldController().getWorld()) {
                this.worldRenderer.setWorld(this.service.getWorldController().getWorld());
            }
            this.service.update();
            this.batch.begin();
            this.worldRenderer.render(this.batch);
            this.batch.end();
        }
        this.messages.update();
        this.uiRenderer.render();
        getScreen().render(Gdx.graphics.getDeltaTime());
    }

    @Override // com.badlogic.gdx.Game, com.badlogic.gdx.ApplicationListener
    public void resize(int width, int height) {
        this.viewport.update(width, height, true);
        this.uiRenderer.resize(width, height);
    }

    @Override // com.badlogic.gdx.InputProcessor
    public boolean keyDown(int keycode) {
        if (keycode == 4 && this.quit == null) {
            this.quit = new LocalMessageBox(true, "Quit", "Really quit the game?", this.uiRenderer.ui) { // from class: com.linkmon.game.GameClass.1
                @Override // com.linkmon.view.screens.widgets.LocalMessageBox
                public void onOkay() {
                    if (GameClass.this.gameLoaded) {
                        GameClass.this.service.getNotificationService().setNotifications();
                        GameClass.this.service.saveGame();
                        GameClass.this.settings.save();
                        GameClass.this.gameLoaded = false;
                    }
                    Gdx.app.exit();
                }

                @Override // com.linkmon.view.screens.widgets.LocalMessageBox
                public void onBack() {
                    GameClass.this.quit = null;
                }
            };
            return false;
        }
        return false;
    }

    @Override // com.badlogic.gdx.InputProcessor
    public boolean keyUp(int keycode) {
        return false;
    }

    @Override // com.badlogic.gdx.InputProcessor
    public boolean keyTyped(char character) {
        return false;
    }

    @Override // com.badlogic.gdx.InputProcessor
    public boolean touchDown(int screenX, int screenY, int pointer, int button) {
        return false;
    }

    @Override // com.badlogic.gdx.InputProcessor
    public boolean touchUp(int screenX, int screenY, int pointer, int button) {
        return false;
    }

    @Override // com.badlogic.gdx.InputProcessor
    public boolean touchDragged(int screenX, int screenY, int pointer) {
        return false;
    }

    @Override // com.badlogic.gdx.InputProcessor
    public boolean mouseMoved(int screenX, int screenY) {
        return false;
    }

    @Override // com.badlogic.gdx.InputProcessor
    public boolean scrolled(int amount) {
        return false;
    }
}
