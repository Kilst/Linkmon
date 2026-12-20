package com.linkmon.model.gameobject.textobject;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.linkmon.helpers.ResourceLoader;
import com.linkmon.model.components.libgdx.LibgdxRenderingComponent;
import com.linkmon.model.gameobject.GameObject;

/* JADX INFO: loaded from: classes.dex */
public class TextRenderingComponent extends LibgdxRenderingComponent {
    private BitmapFont fontText = ResourceLoader.getLutFont("large");
    private float fontX;
    private float fontY;
    private GlyphLayout layout;
    private String text;

    @Override // com.linkmon.model.components.libgdx.LibgdxRenderingComponent, com.linkmon.model.components.IRenderingComponent
    public void update(GameObject object) {
    }

    @Override // com.linkmon.model.components.libgdx.LibgdxRenderingComponent, com.linkmon.model.components.IRenderingComponent
    public void dispose() {
    }

    public void setText(String text) {
        this.text = text;
        this.layout = new GlyphLayout(this.fontText, this.text);
        this.fontX = this.layout.width / 2.0f;
        this.fontY = this.layout.height / 2.0f;
    }

    @Override // com.linkmon.model.components.libgdx.LibgdxRenderingComponent
    public void draw(Batch batch, GameObject object) {
        this.fontText.draw(batch, this.layout, object.getX() - this.fontX, object.getY() - this.fontY);
    }

    public void setColor(String color) {
        if (color.equals("Green")) {
            this.fontText.setColor(new Color(0.0f, 1.0f, 0.0f, 1.0f));
            return;
        }
        if (color.equals("Red")) {
            this.fontText.setColor(new Color(1.0f, 0.0f, 0.0f, 1.0f));
        } else if (color.equals("Blue")) {
            this.fontText.setColor(new Color(0.0f, 0.0f, 1.0f, 1.0f));
        } else {
            this.fontText.setColor(new Color(1.0f, 1.0f, 1.0f, 1.0f));
        }
    }
}
