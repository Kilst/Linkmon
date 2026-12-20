package com.linkmon.helpers;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Preferences;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.PixmapPacker;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.graphics.glutils.PixmapTextureData;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.GdxRuntimeException;

/* JADX INFO: loaded from: classes.dex */
public class SmartFontGenerator {
    private static final String TAG = "SmartFontGenerator";
    private boolean forceGeneration = false;
    private String generatedFontDir = "generated-fonts/";
    private int referenceScreenWidth = 1280;
    private int pageSize = GL20.GL_NEVER;

    public BitmapFont createFont(FileHandle fontFile, String fontName, int fontSize) {
        BitmapFont font = null;
        Preferences fontPrefs = Gdx.app.getPreferences("org.jrenner.smartfont");
        int displayWidth = fontPrefs.getInteger("display-width", 0);
        int displayHeight = fontPrefs.getInteger("display-height", 0);
        boolean loaded = false;
        if (displayWidth != Gdx.graphics.getWidth() || displayHeight != Gdx.graphics.getHeight()) {
            Gdx.app.debug(TAG, "Screen size change detected, regenerating fonts");
        } else {
            try {
                Gdx.app.debug(TAG, "Loading generated font from file cache");
                loaded = true;
                font = new BitmapFont(getFontFile(String.valueOf(fontName) + ".fnt", fontSize));
            } catch (GdxRuntimeException e) {
                Gdx.app.error(TAG, e.getMessage());
                Gdx.app.debug(TAG, "Couldn't load pre-generated fonts. Will generate fonts.");
            }
        }
        if (!loaded || this.forceGeneration) {
            this.forceGeneration = false;
            float width = Gdx.graphics.getWidth();
            float f = width / this.referenceScreenWidth;
            fontPrefs.putInteger("display-width", Gdx.graphics.getWidth());
            fontPrefs.putInteger("display-height", Gdx.graphics.getHeight());
            fontPrefs.flush();
            return generateFontWriteFiles(fontName, fontFile, fontSize, this.pageSize, this.pageSize);
        }
        return font;
    }

    private BitmapFont generateFontWriteFiles(String fontName, FileHandle fontFile, int fontSize, int pageWidth, int pageHeight) {
        FreeTypeFontGenerator generator = new FreeTypeFontGenerator(fontFile);
        PixmapPacker packer = new PixmapPacker(pageWidth, pageHeight, Pixmap.Format.RGBA8888, 2, false);
        FreeTypeFontGenerator.FreeTypeFontParameter parameter = new FreeTypeFontGenerator.FreeTypeFontParameter();
        parameter.size = fontSize;
        parameter.characters = FreeTypeFontGenerator.DEFAULT_CHARS;
        parameter.flip = false;
        parameter.packer = packer;
        FreeTypeFontGenerator.FreeTypeBitmapFontData fontData = generator.generateData(parameter);
        Array<PixmapPacker.Page> pages = packer.getPages();
        Array<TextureRegion> texRegions = new Array<>();
        for (int i = 0; i < pages.size; i++) {
            PixmapPacker.Page p = pages.get(i);
            Texture tex = new Texture(new PixmapTextureData(p.getPixmap(), p.getPixmap().getFormat(), false, false, true)) { // from class: com.linkmon.helpers.SmartFontGenerator.1
                @Override // com.badlogic.gdx.graphics.Texture, com.badlogic.gdx.graphics.GLTexture, com.badlogic.gdx.utils.Disposable
                public void dispose() {
                    super.dispose();
                    getTextureData().consumePixmap().dispose();
                }
            };
            tex.setFilter(Texture.TextureFilter.Nearest, Texture.TextureFilter.Nearest);
            texRegions.add(new TextureRegion(tex));
        }
        BitmapFont font = new BitmapFont((BitmapFont.BitmapFontData) fontData, texRegions, false);
        saveFontToFile(font, fontSize, fontName, packer);
        generator.dispose();
        packer.dispose();
        return font;
    }

    private void saveFontToFile(BitmapFont font, int fontSize, String fontName, PixmapPacker packer) {
        FileHandle fontFile = getFontFile(String.valueOf(fontName) + ".fnt", fontSize);
        FileHandle pixmapDir = getFontFile(fontName, fontSize);
        BitmapFontWriter.setOutputFormat(BitmapFontWriter.OutputFormat.Text);
        String[] pageRefs = BitmapFontWriter.writePixmaps(packer.getPages(), pixmapDir, fontName);
        Gdx.app.debug(TAG, String.format("Saving font [%s]: fontfile: %s, pixmapDir: %s\n", fontName, fontFile, pixmapDir));
        for (int i = 0; i < pageRefs.length; i++) {
            pageRefs[i] = String.valueOf(fontSize) + "_" + fontName + "/" + pageRefs[i];
        }
        BitmapFontWriter.writeFont(font.getData(), pageRefs, fontFile, new BitmapFontWriter.FontInfo(fontName, fontSize), 1, 1);
    }

    private FileHandle getFontFile(String filename, int fontSize) {
        return Gdx.files.local(String.valueOf(this.generatedFontDir) + fontSize + "_" + filename);
    }

    public void setForceGeneration(boolean force) {
        this.forceGeneration = force;
    }

    public boolean getForceGeneration() {
        return this.forceGeneration;
    }

    public void setGeneratedFontDir(String dir) {
        this.generatedFontDir = dir;
    }

    public String getGeneratedFontDir() {
        return this.generatedFontDir;
    }

    public void setReferenceScreenWidth(int width) {
        this.referenceScreenWidth = width;
    }

    public int getReferenceScreenWidth() {
        return this.referenceScreenWidth;
    }

    public void setPageSize(int size) {
        this.pageSize = size;
    }

    public int getPageSize() {
        return this.pageSize;
    }
}
