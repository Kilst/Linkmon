package com.linkmon.view;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.glutils.ShaderProgram;

/* JADX INFO: loaded from: classes.dex */
public class GrayScaleShader {
    private String fragProgram;
    private ShaderProgram grayscaleShader;
    private String vertProgram;
    private String vertexShaderPath = "Shaders/greyScaleVert.glsl";
    private String fragmentShaderPath = "Shaders/greyScaleFrag.glsl";

    public GrayScaleShader() {
        FileHandle vertFile = Gdx.files.internal(this.vertexShaderPath);
        FileHandle fragFile = Gdx.files.internal(this.fragmentShaderPath);
        if (vertFile.exists() && fragFile.exists()) {
            this.vertProgram = vertFile.readString();
            this.fragProgram = fragFile.readString();
        } else {
            Gdx.app.log("ERROR", "Error loading shader");
        }
        this.grayscaleShader = new ShaderProgram(this.vertProgram, this.fragProgram);
    }

    public ShaderProgram getGrayscaleShader() {
        return this.grayscaleShader;
    }
}
