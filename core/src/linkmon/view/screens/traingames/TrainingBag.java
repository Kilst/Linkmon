package com.linkmon.view.screens.traingames;

import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.linkmon.helpers.ResourceLoader;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public class TrainingBag extends Actor {
    private float boundsHeight;
    private float boundsWidth;
    private float height;
    private float veloX;
    private float veloY;
    private float width;
    private int health = 20;
    private float maxVelo = 15.0f;
    private float friction = 0.03f;
    private Sprite sprite = new Sprite(ResourceLoader.getRegionFromId(8));

    public TrainingBag(float width, float height) {
        this.width = width;
        this.height = height;
        setBounds(getX(), getY(), this.sprite.getWidth() * 3.0f, this.sprite.getHeight() * 1.5f);
        this.boundsWidth = this.sprite.getWidth() * 3.0f;
        this.boundsHeight = this.sprite.getHeight() * 1.5f;
        debug();
        addListener(new ClickListener() { // from class: com.linkmon.view.screens.traingames.TrainingBag.1
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener, com.badlogic.gdx.scenes.scene2d.InputListener
            public boolean touchDown(InputEvent event, float x, float y, int pointer, int button) {
                Random rnd = new Random();
                int direction = rnd.nextInt(2);
                if (direction == 0) {
                    direction = -1;
                }
                TrainingBag.this.veloX += (rnd.nextInt(5) + 3) * direction;
                int direction2 = rnd.nextInt(2);
                if (direction2 == 0) {
                    direction2 = -1;
                }
                TrainingBag.this.veloY += (rnd.nextInt(5) + 3) * direction2;
                TrainingBag.this.health--;
                return true;
            }
        });
    }

    private void outOfBounds() {
        if (getX() < 1.0f || getX() + this.boundsWidth >= this.width) {
            this.veloX = -this.veloX;
            if (getX() < 1.0f) {
                setX(1.0f);
            } else {
                setX(this.width - this.boundsWidth);
            }
        }
        if (getY() < 1.0f || getY() + this.boundsHeight >= this.height) {
            this.veloY = -this.veloY;
            if (getY() < 1.0f) {
                setY(1.0f);
            } else {
                setY(this.height - this.boundsHeight);
            }
        }
    }

    public void update() {
        if (this.veloX >= 0.0f) {
            this.veloX -= this.friction;
            if (this.veloX >= this.maxVelo) {
                this.veloX = this.maxVelo;
            }
        } else {
            this.veloX += this.friction;
            if (this.veloX <= (-this.maxVelo)) {
                this.veloX = -this.maxVelo;
            }
        }
        if (this.veloY >= 0.0f) {
            this.veloY -= this.friction;
            if (this.veloY >= this.maxVelo) {
                this.veloY = this.maxVelo;
            }
        } else {
            this.veloY += this.friction;
            if (this.veloY <= (-this.maxVelo)) {
                this.veloY = -this.maxVelo;
            }
        }
        setX(getX() + this.veloX);
        setY(getY() + this.veloY);
        this.sprite.rotate(this.veloY);
        outOfBounds();
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Actor
    public void draw(Batch batch, float alpha) {
        batch.draw(this.sprite, this.sprite.getWidth() + getX(), (this.sprite.getHeight() / 2.0f) + getY(), this.sprite.getWidth() / 2.0f, this.sprite.getHeight() / 3.0f, this.sprite.getWidth(), this.sprite.getHeight(), 1.0f, 1.0f, this.sprite.getRotation());
    }

    public int getHealth() {
        return this.health;
    }
}
