package com.linkmon.controller;

import com.badlogic.gdx.input.GestureDetector;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.Vector3;
import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.input.InputEvent;
import com.linkmon.game.GameClass;
import com.linkmon.model.MyVector2;

/* JADX INFO: loaded from: classes.dex */
public class LibgdxInputController implements GestureDetector.GestureListener {
    private EventManager eManager;
    private GameClass game;
    public GestureDetector gd = new GestureDetector(this);

    public LibgdxInputController(EventManager eManager, GameClass game) {
        this.eManager = eManager;
        this.game = game;
    }

    @Override // com.badlogic.gdx.input.GestureDetector.GestureListener
    public boolean touchDown(float x, float y, int pointer, int button) {
        Vector3 point = this.game.viewport.unproject(new Vector3(x, y, 0.0f));
        this.eManager.notify(new InputEvent(0, new MyVector2(point.x, point.y)));
        return false;
    }

    @Override // com.badlogic.gdx.input.GestureDetector.GestureListener
    public boolean tap(float x, float y, int count, int button) {
        return false;
    }

    @Override // com.badlogic.gdx.input.GestureDetector.GestureListener
    public boolean longPress(float x, float y) {
        return false;
    }

    @Override // com.badlogic.gdx.input.GestureDetector.GestureListener
    public boolean fling(float velocityX, float velocityY, int button) {
        return false;
    }

    @Override // com.badlogic.gdx.input.GestureDetector.GestureListener
    public boolean pan(float x, float y, float deltaX, float deltaY) {
        Vector3 point = this.game.viewport.unproject(new Vector3(x, y, 0.0f));
        this.eManager.notify(new InputEvent(1, new MyVector2(point.x, point.y)));
        return false;
    }

    @Override // com.badlogic.gdx.input.GestureDetector.GestureListener
    public boolean panStop(float x, float y, int pointer, int button) {
        Vector3 point = this.game.viewport.unproject(new Vector3(x, y, 0.0f));
        this.eManager.notify(new InputEvent(3, new MyVector2(point.x, point.y)));
        return false;
    }

    @Override // com.badlogic.gdx.input.GestureDetector.GestureListener
    public boolean zoom(float initialDistance, float distance) {
        return false;
    }

    @Override // com.badlogic.gdx.input.GestureDetector.GestureListener
    public boolean pinch(Vector2 initialPointer1, Vector2 initialPointer2, Vector2 pointer1, Vector2 pointer2) {
        return false;
    }
}
