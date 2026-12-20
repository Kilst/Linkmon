package com.linkmon.model.linkmon.poop;

import com.badlogic.gdx.Gdx;
import com.linkmon.eventmanager.model.ModelEvent;
import com.linkmon.helpers.Timer;
import com.linkmon.model.components.IExtraComponents;
import com.linkmon.model.gameobject.GameObject;
import com.linkmon.model.gameobject.ObjectFactory;
import com.linkmon.model.linkmon.LinkmonExtraComponents;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class PoopComponent implements IExtraComponents {
    private long lastPooped = System.nanoTime();
    private List<GameObject> poopList = new ArrayList();
    private List<GameObject> poopListRemove = new ArrayList();
    private Timer timer;

    public PoopComponent(Timer poopTimer) {
        this.timer = poopTimer;
    }

    private void poopCheck(GameObject object) {
        if (this.timer.checkTimer() && this.poopList.size() < 3) {
            Gdx.app.log("PoopComponent", "Trying Poop!  Asleep?: " + ((LinkmonExtraComponents) object.getExtraComponents()).getStatus().isAsleep());
            Gdx.app.log("PoopComponent", "is " + System.nanoTime() + " > " + this.lastPooped);
            Gdx.app.log("PoopComponent", "is " + (System.nanoTime() - this.lastPooped) + " > 60000000000");
            if (System.nanoTime() - this.lastPooped > 60000000000L && !((LinkmonExtraComponents) object.getExtraComponents()).getStatus().isAsleep()) {
                GameObject poop = ObjectFactory.getInstance().getPoop(this);
                poop.setPosition((object.getX() + (object.getWidth() / 2.0f)) - (poop.getWidth() / 2.0f), object.getY());
                this.poopList.add(poop);
                object.getWorld().addObjectToWorld(poop);
                this.lastPooped = System.nanoTime();
                Gdx.app.log("PoopComponent", "Pooped!");
            }
            if (this.poopList.size() == 3 && System.nanoTime() - this.lastPooped > 10800000000000L) {
                ((LinkmonExtraComponents) object.getExtraComponents()).getStatus().addCareMistake(1);
                this.lastPooped = System.nanoTime();
                return;
            }
            return;
        }
        if (this.poopList.size() > 0) {
            ((LinkmonExtraComponents) object.getExtraComponents()).getStatus().setIsPoopy(true);
        } else {
            ((LinkmonExtraComponents) object.getExtraComponents()).getStatus().setIsPoopy(false);
        }
    }

    public void removePoop(GameObject poop) {
        this.poopListRemove.add(poop);
        if (poop.getWorld().getActive()) {
            poop.getWorld().geteManager().notify(new ModelEvent(100, 2, poop.getX() + (poop.getWidth() / 2.0f), poop.getY()));
        }
    }

    @Override // com.linkmon.model.components.IExtraComponents
    public void update(GameObject object) {
        removePoops(object);
        poopCheck(object);
    }

    public List<GameObject> getPoopList() {
        return this.poopList;
    }

    private void removePoops(GameObject object) {
        for (GameObject poop : this.poopList) {
            if (((PoopInputComponent) poop.getInputComponent()).isClicked()) {
                removePoop(poop);
            }
        }
        for (GameObject poop2 : this.poopListRemove) {
            object.getWorld().removeObjectFromWorld(poop2);
            poop2.getWorld().geteManager().removeInputListener((PoopInputComponent) poop2.getInputComponent());
            this.poopList.remove(poop2);
        }
        this.poopListRemove.clear();
    }

    public long getLastPooped() {
        return this.lastPooped;
    }

    public void setLastPooped(long lastPooped) {
        this.lastPooped = lastPooped;
    }

    public void setPoopList(ArrayList<GameObject> poopList) {
        this.poopList = poopList;
    }
}
