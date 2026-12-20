package com.linkmon.model.components;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.linkmon.model.components.libgdx.LibgdxRenderingComponent;
import com.linkmon.model.gameobject.GameObject;
import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes.dex */
public class PixelData {
    int[][] pixelGrid = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 33, 33);
    int[] rows = new int[33];

    public void getPixelData(GameObject object) {
        if (!((LibgdxRenderingComponent) object.getRenderer()).getSprite().getTexture().getTextureData().isPrepared()) {
            ((LibgdxRenderingComponent) object.getRenderer()).getSprite().getTexture().getTextureData().prepare();
        }
        this.pixelGrid = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, ((int) object.getWidth()) + 1, ((int) object.getHeight()) + 1);
        this.rows = new int[((int) object.getHeight()) + 1];
        Pixmap pixmap = ((LibgdxRenderingComponent) object.getRenderer()).getSprite().getTexture().getTextureData().consumePixmap();
        for (int x = 0; x < ((int) object.getWidth()); x++) {
            int countY = 0;
            int height = 0;
            for (int y = (int) object.getHeight(); y > -1; y--) {
                Color color = new Color(pixmap.getPixel(x, y));
                countY++;
                if (color.a != 0.0f) {
                    this.pixelGrid[x][y] = 1;
                    height = countY;
                } else {
                    this.pixelGrid[x][y] = 0;
                }
            }
            String message = "X: " + x + " yCount: " + countY;
            Gdx.app.log("Collision", message);
            this.rows[x] = height;
        }
    }
}
