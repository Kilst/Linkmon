package com.linkmon.model.battles;

import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.linkmon.eventmanager.model.ModelEvent;
import com.linkmon.helpers.ResourceLoader;
import com.linkmon.model.components.libgdx.LibgdxRenderingComponent;
import com.linkmon.model.gameobject.GameObject;

/* JADX INFO: loaded from: classes.dex */
public class MoveRenderingComponent extends LibgdxRenderingComponent {
    Sprite tail;

    public void setTailPosition(GameObject object) {
        this.tail = new Sprite(ResourceLoader.getRegionFromId(101));
        this.tail.setColor(0.0f, 1.0f, 0.0f, 1.0f);
        this.tail.setSize(this.tail.getWidth() / 2.0f, this.tail.getHeight() / 2.0f);
        if (object.direction == 1) {
            this.tail.setX(object.getX() - (this.tail.getWidth() / 2.0f));
        } else {
            this.tail.setX((object.getX() + (object.getWidth() / 2.0f)) - (this.tail.getWidth() / 2.0f));
        }
        this.tail.setY((object.getY() + (object.getHeight() / 2.0f)) - (this.tail.getHeight() / 2.0f));
    }

    @Override // com.linkmon.model.components.libgdx.LibgdxRenderingComponent
    public void draw(Batch batch, GameObject object) {
        if (this.sprite == null && this.animation != null && this.animation.getCurrentAnimation() != null) {
            if (this.flipped) {
                batch.draw(this.animation.getCurrentKeyFrame(), object.getX(), object.getY(), this.animation.getCurrentKeyFrame().getRegionWidth(), this.animation.getCurrentKeyFrame().getRegionHeight());
            } else {
                batch.draw(this.animation.getCurrentKeyFrame(), this.animation.getCurrentKeyFrame().getRegionWidth() + object.getX(), object.getY(), -this.animation.getCurrentKeyFrame().getRegionWidth(), this.animation.getCurrentKeyFrame().getRegionHeight());
            }
        }
        object.getWorld().geteManager().notify(new ModelEvent(100, 104, object.getX() + (object.getWidth() / 2.0f), object.getY() + (object.getHeight() / 2.0f)));
    }

    private void drawTail(Batch batch, GameObject object) {
        double dx;
        if (object.direction == 1) {
            dx = Math.pow((this.tail.getX() - object.getX()) - object.getWidth(), 2.0d);
        } else {
            dx = Math.pow(this.tail.getX() - object.getX(), 2.0d);
        }
        double dy = Math.pow((this.tail.getY() - object.getY()) - (object.getHeight() / 2.0f), 2.0d);
        float distance = (float) Math.sqrt(dx - dy);
        batch.draw(this.tail, (object.getWidth() / 2.0f) + object.getX(), (object.getY() + (object.getHeight() / 2.0f)) - (this.tail.getHeight() / 2.0f), this.tail.getWidth() / 2.0f, this.tail.getHeight() / 2.0f, -distance, this.tail.getHeight(), 1.0f, 1.0f, -((MovePhysicsComponent) object.getPhysicsComponent()).getAngle());
    }
}
