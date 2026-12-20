package com.linkmon.controller;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.model.ModelEvent;
import com.linkmon.eventmanager.model.ModelListener;
import com.linkmon.eventmanager.screen.ScreenEvent;
import com.linkmon.eventmanager.screen.ScreenListener;
import com.linkmon.game.GameClass;
import com.linkmon.view.screens.AlphaTesters;
import com.linkmon.view.screens.BattleTowerMenu;
import com.linkmon.view.screens.CryoScreen;
import com.linkmon.view.screens.DeathScreen;
import com.linkmon.view.screens.DebuggingScreen;
import com.linkmon.view.screens.EvolutionScreen;
import com.linkmon.view.screens.FeedWindow;
import com.linkmon.view.screens.GameUi;
import com.linkmon.view.screens.HelpScreen;
import com.linkmon.view.screens.Item;
import com.linkmon.view.screens.ItemWindow;
import com.linkmon.view.screens.Menu;
import com.linkmon.view.screens.MenuScreen;
import com.linkmon.view.screens.MiniGameSelectScreen;
import com.linkmon.view.screens.Move;
import com.linkmon.view.screens.MoveSwap;
import com.linkmon.view.screens.MovesScreen;
import com.linkmon.view.screens.NewGame;
import com.linkmon.view.screens.SettingsScreen;
import com.linkmon.view.screens.Shop;
import com.linkmon.view.screens.ShopWindow;
import com.linkmon.view.screens.StatsWindow;
import com.linkmon.view.screens.TrainWindow;
import com.linkmon.view.screens.TransitionalLoadingScreen;
import com.linkmon.view.screens.localbattle.ConnectScreen;
import com.linkmon.view.screens.localbattle.LocalBattleScreen;
import com.linkmon.view.screens.localbattle.OnlineBattleScreen;
import com.linkmon.view.screens.localbattle.OnlineScreen;
import com.linkmon.view.screens.minigames.CoinRollUI;
import com.linkmon.view.screens.minigames.DuckRacingUI;
import com.linkmon.view.screens.minigames.MiniGameRewardScreen;
import com.linkmon.view.screens.newgame.IntroScreen;
import com.linkmon.view.screens.traingames.StatIncreaseWindow;
import java.util.Stack;

/* JADX INFO: loaded from: classes.dex */
public class LibgdxScreenController implements ScreenListener, ModelListener {
    private EventManager eManager;
    private GameClass game;
    private GameUi gameUi;
    private Stack<Screen> screenStack;
    private int screenType;
    public boolean screenUpdated = false;
    ControllerService service;
    private Group uiGroup;
    private int value;

    public LibgdxScreenController(GameClass game, Group uiGroup, EventManager eManager, ControllerService service) {
        this.game = game;
        this.uiGroup = uiGroup;
        this.eManager = eManager;
        this.service = service;
        eManager.addModelListener(this);
        this.screenStack = new Stack<>();
        this.screenStack.push(this.gameUi);
    }

    public void swapScreen(int screenType) {
        this.uiGroup.clear();
        switch (screenType) {
            case 0:
                this.service.getWorldController().getGameWorld().setActive(true);
                this.gameUi = new GameUi(this.uiGroup, this.game, this.eManager, this.service.getPlayerController(), this.service.getWorldController(), this.service.getLinkmonController(), this.service);
                this.screenStack.clear();
                this.game.setScreen(this.gameUi);
                this.screenStack.push(this.gameUi);
                break;
            case 1:
                this.game.setScreen(new ConnectScreen(this.uiGroup, this.eManager));
                break;
            case 2:
                this.game.setScreen(new OnlineBattleScreen(this.uiGroup, this.eManager, this.service.getOnlineBattleController(), this.service.getPlayerController()));
                break;
            case 3:
                Screen screen = new OnlineScreen(this.uiGroup, this.eManager, this.service.getPlayerController());
                this.game.setScreen(screen);
                this.screenStack.push(screen);
                break;
            case 4:
                Screen screen2 = new StatsWindow(this.uiGroup, this.eManager, this.service.getLinkmonController());
                this.game.setScreen(screen2);
                this.screenStack.push(screen2);
                break;
            case 5:
                Screen screen3 = new TrainWindow(this.uiGroup, this.eManager, this.service.getPlayerController());
                this.game.setScreen(screen3);
                this.screenStack.push(screen3);
                break;
            case 6:
                Screen screen4 = new FeedWindow(this.uiGroup, this.eManager);
                this.game.setScreen(screen4);
                this.screenStack.push(screen4);
                break;
            case 11:
                this.game.setScreen(new StatIncreaseWindow(this.uiGroup, this.eManager));
                break;
            case 12:
                this.game.setScreen(new IntroScreen(this.game, this.uiGroup, this.eManager));
                break;
            case 13:
                this.game.setScreen(new NewGame(this.uiGroup, this.eManager, this.service, this.game));
                break;
            case 16:
                Screen screen5 = new ShopWindow(this.uiGroup, this.eManager);
                this.game.setScreen(screen5);
                this.screenStack.push(screen5);
                break;
            case 19:
                this.game.setScreen(new DebuggingScreen(this.uiGroup, this.eManager, this.service));
                break;
            case 20:
                Screen screen6 = new ItemWindow(this.uiGroup, this.eManager);
                this.game.setScreen(screen6);
                this.screenStack.push(screen6);
                break;
            case 21:
                Screen screen7 = new CryoScreen(this.uiGroup, this.eManager, this.service.getPlayerController(), this.service.getLinkmonController());
                this.game.setScreen(screen7);
                this.screenStack.push(screen7);
                break;
            case 22:
                Screen screen8 = new MovesScreen(this.uiGroup, this.eManager);
                this.game.setScreen(screen8);
                this.screenStack.push(screen8);
                break;
            case 23:
                Screen screen9 = new MenuScreen(this.uiGroup, this.eManager);
                this.game.setScreen(screen9);
                this.screenStack.push(screen9);
                break;
            case 24:
                this.screenStack.pop();
                this.game.setScreen(this.screenStack.peek());
                break;
            case 25:
                Screen screen10 = new MiniGameRewardScreen(this.uiGroup, this.eManager, this.value);
                this.game.setScreen(screen10);
                this.screenStack.push(screen10);
                break;
            case 26:
                Screen screen11 = new DuckRacingUI(this.eManager, this.uiGroup);
                this.game.setScreen(screen11);
                this.screenStack.push(screen11);
                break;
            case 27:
                Screen screen12 = new CoinRollUI(this.eManager, this.uiGroup);
                this.game.setScreen(screen12);
                this.screenStack.push(screen12);
                break;
            case 71:
                this.service.getWorldController().getGameWorld().setActive(false);
                Screen screen13 = new Menu(this.uiGroup, this.eManager, this.service);
                this.game.setScreen(screen13);
                this.screenStack.push(screen13);
                break;
            case 72:
                Screen screen14 = new Move(this.uiGroup, this.eManager, this.service.getLinkmonController());
                this.game.setScreen(screen14);
                this.screenStack.push(screen14);
                break;
            case 73:
                Screen screen15 = new Shop(this.uiGroup, this.eManager, this.service.getPlayerController());
                this.game.setScreen(screen15);
                this.screenStack.push(screen15);
                break;
            case 74:
                Screen screen16 = new MoveSwap(this.uiGroup, this.eManager, this.value);
                this.game.setScreen(screen16);
                this.screenStack.push(screen16);
                break;
            case 75:
                Screen screen17 = new Item(this.uiGroup, this.eManager, this.service.getPlayerController());
                this.game.setScreen(screen17);
                this.screenStack.push(screen17);
                break;
            case 76:
                Screen screen18 = new LocalBattleScreen(this.uiGroup, this.eManager, this.service.getLocalBattleController(), this.service.getPlayerController());
                this.game.setScreen(screen18);
                this.screenStack.push(screen18);
                break;
            case 77:
                Screen screen19 = new BattleTowerMenu(this.uiGroup, this.eManager, this.service.getPlayerController(), this.service.getLocalBattleController());
                this.game.setScreen(screen19);
                this.screenStack.push(screen19);
                break;
            case 78:
                Screen screen20 = new MiniGameSelectScreen(this.uiGroup, this.eManager);
                this.game.setScreen(screen20);
                this.screenStack.push(screen20);
                break;
            case 79:
                Screen screen21 = new SettingsScreen(this.uiGroup, this.eManager, this.service.getSettingsController(), this.service.getPlayerController());
                this.game.setScreen(screen21);
                this.screenStack.push(screen21);
                break;
            case 80:
                Screen screen22 = new AlphaTesters(this.uiGroup, this.eManager, this.service.getPlayerController(), this.service.getLinkmonController());
                this.game.setScreen(screen22);
                this.screenStack.push(screen22);
                break;
            case 81:
                Screen screen23 = new TransitionalLoadingScreen(this.uiGroup, this.eManager, this);
                this.game.setScreen(screen23);
                this.screenStack.push(screen23);
                break;
            case 82:
                Screen screen24 = new HelpScreen(this.uiGroup, this.eManager);
                this.game.setScreen(screen24);
                this.screenStack.push(screen24);
                break;
            case 83:
                Screen screen25 = new DeathScreen(this.uiGroup, this.eManager, this.service, this.game);
                this.game.setScreen(screen25);
                this.screenStack.push(screen25);
                break;
        }
    }

    public void update() {
        if (this.screenUpdated) {
            swapScreen(this.screenType);
            this.screenUpdated = false;
        }
    }

    @Override // com.linkmon.eventmanager.screen.ScreenListener
    public boolean onNotify(ScreenEvent event) {
        switch (event.eventId) {
            case 0:
                this.screenType = event.value;
                this.screenUpdated = true;
                this.value = event.value2;
                try {
                    swapScreen(this.screenType);
                    this.screenUpdated = false;
                    break;
                } catch (Exception e) {
                }
                Gdx.app.log("ScreenController", "onNotify");
            default:
                return false;
        }
    }

    @Override // com.linkmon.eventmanager.model.ModelListener
    public void onNotify(ModelEvent event) {
        switch (event.eventId) {
            case 3:
                if (this.game.getScreen() instanceof GameUi) {
                    Screen screen = new EvolutionScreen(this.uiGroup, this.eManager, event.value, event.value2, this.service.getLinkmonController());
                    this.game.setScreen(screen);
                    this.screenStack.push(screen);
                }
                break;
        }
    }
}
