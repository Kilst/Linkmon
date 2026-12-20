package com.linkmon.view.shaders;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.glutils.ShaderProgram;
import com.badlogic.gdx.math.Vector2;

/* JADX INFO: loaded from: classes.dex */
public class WaveShader {
    float isoX;
    float isoY;
    private float angleWave = 10.0f;
    private float angleWaveSpeed = 120.0f;
    private double PI2 = 6.283185307179586d;
    float time = 0.0f;
    private float amplitudeWave = 15.0f;
    String vertexShader = Gdx.files.internal("Shaders/vertex.glsl").readString();
    String fragmentShader = Gdx.files.internal("Shaders/fragment.glsl").readString();
    ShaderProgram shaderProgram = new ShaderProgram(this.vertexShader, this.fragmentShader);

    public WaveShader() {
        ShaderProgram.pedantic = false;
    }

    public void updateWave() {
        float dt = Gdx.graphics.getRawDeltaTime();
        if (this.time > 20.0f) {
            this.time = 0.0f;
        }
        this.time += Gdx.graphics.getDeltaTime();
        this.angleWave += this.angleWaveSpeed * dt;
        while (this.angleWave > this.PI2) {
            this.angleWave = (float) (((double) this.angleWave) - this.PI2);
        }
        Vector2 reso = new Vector2(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        this.shaderProgram.begin();
        this.shaderProgram.setUniformf("waveData", this.angleWave, this.amplitudeWave);
        this.shaderProgram.setUniformf("time", this.time);
        this.shaderProgram.setUniformf("speed", 0.05f);
        this.shaderProgram.setUniformf("scale", 1.0f);
        this.shaderProgram.setUniformf("resolution", reso);
        this.shaderProgram.end();
    }

    public void setShader(Batch batch) {
        batch.setShader(this.shaderProgram);
    }
}
