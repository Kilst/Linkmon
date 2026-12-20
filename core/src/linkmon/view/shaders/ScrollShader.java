package com.linkmon.view.shaders;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.glutils.ShaderProgram;
import com.badlogic.gdx.math.Vector2;

/* JADX INFO: loaded from: classes.dex */
public class ScrollShader {
    float time = 0.0f;
    String vertexShader = Gdx.files.internal("Shaders/base-vert.glsl").readString();
    String fragmentShader = Gdx.files.internal("Shaders/scrolling_texture-frag.glsl").readString();
    ShaderProgram shaderProgram = new ShaderProgram(this.vertexShader, this.fragmentShader);

    public ScrollShader() {
        ShaderProgram.pedantic = false;
    }

    public void updateScroll() {
        if (this.time > 40.0f) {
            this.time = 0.0f;
        }
        this.time += Gdx.graphics.getDeltaTime();
        Vector2 reso = new Vector2(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        this.shaderProgram.begin();
        this.shaderProgram.setUniformf("time", -this.time);
        this.shaderProgram.setUniformf("speed", 0.025f);
        this.shaderProgram.setUniformf("scale", 1.0f);
        this.shaderProgram.setUniformf("resolution", reso);
        this.shaderProgram.end();
    }

    public void setShader(Batch batch) {
        batch.setShader(this.shaderProgram);
    }
}
