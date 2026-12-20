package com.linkmon.view;

import com.badlogic.gdx.graphics.glutils.ShaderProgram;

/* JADX INFO: loaded from: classes.dex */
public class BrownShader {
    static String vertexShader = "attribute vec4 a_position;\nattribute vec4 a_color;\nattribute vec2 a_texCoord0;\n\nuniform mat4 u_projTrans;\n\nvarying vec4 v_color;\nvarying vec2 v_texCoords;\n\nvoid main() {\n    v_color = a_color;\n    v_texCoords = a_texCoord0;\n    gl_Position = u_projTrans * a_position;\n}";
    static String fragmentShader = "#ifdef GL_ES\n    precision mediump float;\n#endif\n\nvarying vec4 v_color;\nvarying vec2 v_texCoords;\nuniform sampler2D u_texture;\n\nvoid main() {\n  vec4 c = v_color * texture2D(u_texture, v_texCoords);\n  if(all(greaterThanEqual(c,vec4(0.99, 0.99, 0.99, 0.99)))) {      gl_FragColor = c;  }  else {      float grey = (c.r + c.g + c.b) / 3.0;\n      vec4 brown = vec4(0.8, 0.4, 0.0, 1.0);\n      vec4 greyScale = vec4(grey, grey, grey, c.a);\n      gl_FragColor = brown*greyScale;\n  }}";
    public static ShaderProgram grayscaleShader = new ShaderProgram(vertexShader, fragmentShader);
}
