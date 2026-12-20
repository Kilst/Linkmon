package com.linkmon.helpers;

import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.PixmapIO;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.PixmapPacker;
import com.badlogic.gdx.utils.Array;
import com.linkmon.view.HelpText;

/* JADX INFO: loaded from: classes.dex */
public class BitmapFontWriter {
    private static OutputFormat format = OutputFormat.Text;

    public enum OutputFormat {
        Text,
        XML;

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static OutputFormat[] valuesCustom() {
            OutputFormat[] outputFormatArrValuesCustom = values();
            int length = outputFormatArrValuesCustom.length;
            OutputFormat[] outputFormatArr = new OutputFormat[length];
            System.arraycopy(outputFormatArrValuesCustom, 0, outputFormatArr, 0, length);
            return outputFormatArr;
        }
    }

    public static class Spacing {
        public int horizontal;
        public int vertical;
    }

    public static void setOutputFormat(OutputFormat fmt) {
        if (fmt == null) {
            throw new NullPointerException("format cannot be null");
        }
        format = fmt;
    }

    public static OutputFormat getOutputFormat() {
        return format;
    }

    public static class Padding {
        public int down;
        public int left;
        public int right;
        public int up;

        public Padding() {
        }

        public Padding(int up, int down, int left, int right) {
            this.up = up;
            this.down = down;
            this.left = left;
            this.right = right;
        }
    }

    public static class FontInfo {
        public int aa;
        public boolean bold;
        public String charset;
        public String face;
        public boolean italic;
        public int outline;
        public Padding padding;
        public int size;
        public boolean smooth;
        public Spacing spacing;
        public int stretchH;
        public boolean unicode;

        public FontInfo() {
            this.size = 12;
            this.unicode = true;
            this.stretchH = 100;
            this.smooth = true;
            this.aa = 2;
            this.padding = new Padding();
            this.spacing = new Spacing();
            this.outline = 0;
        }

        public FontInfo(String face, int size) {
            this.size = 12;
            this.unicode = true;
            this.stretchH = 100;
            this.smooth = true;
            this.aa = 2;
            this.padding = new Padding();
            this.spacing = new Spacing();
            this.outline = 0;
            this.face = face;
            this.size = size;
        }
    }

    private static String quote(Object params) {
        return quote(params, false);
    }

    private static String quote(Object params, boolean spaceAfter) {
        if (getOutputFormat() == OutputFormat.XML) {
            return "\"" + params.toString().trim() + "\"" + (spaceAfter ? " " : HelpText.MINIGAME_HELP);
        }
        return params.toString();
    }

    public static void writeFont(BitmapFont.BitmapFontData fontData, String[] pageRefs, FileHandle outFntFile, FontInfo info, int scaleW, int scaleH) {
        if (info == null) {
            info = new FontInfo();
            info.face = outFntFile.nameWithoutExtension();
        }
        int lineHeight = (int) fontData.lineHeight;
        int pages = pageRefs.length;
        int base = (int) ((fontData.flipped ? -fontData.ascent : fontData.ascent) + fontData.capHeight);
        OutputFormat fmt = getOutputFormat();
        boolean xml = fmt == OutputFormat.XML;
        StringBuilder buf = new StringBuilder();
        if (xml) {
            buf.append("<font>\n");
        }
        String xmlOpen = xml ? "\t<" : HelpText.MINIGAME_HELP;
        String xmlCloseSelf = xml ? "/>" : HelpText.MINIGAME_HELP;
        String xmlTab = xml ? "\t" : HelpText.MINIGAME_HELP;
        String xmlClose = xml ? ">" : HelpText.MINIGAME_HELP;
        String xmlQuote = xml ? "\"" : HelpText.MINIGAME_HELP;
        String alphaChnlParams = xml ? " alphaChnl=\"0\" redChnl=\"0\" greenChnl=\"0\" blueChnl=\"0\"" : " alphaChnl=0 redChnl=0 greenChnl=0 blueChnl=0";
        buf.append(xmlOpen).append("info face=\"").append(info.face == null ? HelpText.MINIGAME_HELP : info.face.replaceAll("\"", "'")).append("\" size=").append(quote(Integer.valueOf(info.size))).append(" bold=").append(quote(Integer.valueOf(info.bold ? 1 : 0))).append(" italic=").append(quote(Integer.valueOf(info.italic ? 1 : 0))).append(" charset=\"").append(info.charset == null ? HelpText.MINIGAME_HELP : info.charset).append("\" unicode=").append(quote(Integer.valueOf(info.unicode ? 1 : 0))).append(" stretchH=").append(quote(Integer.valueOf(info.stretchH))).append(" smooth=").append(quote(Integer.valueOf(info.smooth ? 1 : 0))).append(" aa=").append(quote(Integer.valueOf(info.aa))).append(" padding=").append(xmlQuote).append(info.padding.up).append(",").append(info.padding.down).append(",").append(info.padding.left).append(",").append(info.padding.right).append(xmlQuote).append(" spacing=").append(xmlQuote).append(info.spacing.horizontal).append(",").append(info.spacing.vertical).append(xmlQuote).append(xmlCloseSelf).append("\n");
        buf.append(xmlOpen).append("common lineHeight=").append(quote(Integer.valueOf(lineHeight))).append(" base=").append(quote(Integer.valueOf(base))).append(" scaleW=").append(quote(Integer.valueOf(scaleW))).append(" scaleH=").append(quote(Integer.valueOf(scaleH))).append(" pages=").append(quote(Integer.valueOf(pages))).append(" packed=").append(quote(0)).append(alphaChnlParams).append(xmlCloseSelf).append("\n");
        if (xml) {
            buf.append("\t<pages>\n");
        }
        for (int i = 0; i < pageRefs.length; i++) {
            buf.append(xmlTab).append(xmlOpen).append("page id=").append(quote(Integer.valueOf(i))).append(" file=\"").append(pageRefs[i]).append("\"").append(xmlCloseSelf).append("\n");
        }
        if (xml) {
            buf.append("\t</pages>\n");
        }
        Array<BitmapFont.Glyph> glyphs = new Array<>(256);
        for (int i2 = 0; i2 < fontData.glyphs.length; i2++) {
            if (fontData.glyphs[i2] != null) {
                for (int j = 0; j < fontData.glyphs[i2].length; j++) {
                    if (fontData.glyphs[i2][j] != null) {
                        glyphs.add(fontData.glyphs[i2][j]);
                    }
                }
            }
        }
        buf.append(xmlOpen).append("chars count=").append(quote(Integer.valueOf(glyphs.size))).append(xmlClose).append("\n");
        for (int i3 = 0; i3 < glyphs.size; i3++) {
            BitmapFont.Glyph g = glyphs.get(i3);
            StringBuilder sbAppend = buf.append(xmlTab).append(xmlOpen).append("char id=").append(quote(String.format("%-5s", Integer.valueOf(g.id)), true)).append("x=").append(quote(String.format("%-5s", Integer.valueOf(g.srcX)), true)).append("y=").append(quote(String.format("%-5s", Integer.valueOf(g.srcY)), true)).append("width=").append(quote(String.format("%-5s", Integer.valueOf(g.width)), true)).append("height=").append(quote(String.format("%-5s", Integer.valueOf(g.height)), true)).append("xoffset=").append(quote(String.format("%-5s", Integer.valueOf(g.xoffset)), true)).append("yoffset=");
            Object[] objArr = new Object[1];
            objArr[0] = Integer.valueOf(fontData.flipped ? g.yoffset : -(g.height + g.yoffset));
            sbAppend.append(quote(String.format("%-5s", objArr), true)).append("xadvance=").append(quote(String.format("%-5s", Integer.valueOf(g.xadvance)), true)).append("page=").append(quote(String.format("%-5s", Integer.valueOf(g.page)), true)).append("chnl=").append(quote(0, true)).append(xmlCloseSelf).append("\n");
        }
        if (xml) {
            buf.append("\t</chars>\n");
        }
        int kernCount = 0;
        StringBuilder kernBuf = new StringBuilder();
        for (int i4 = 0; i4 < glyphs.size; i4++) {
            for (int j2 = 0; j2 < glyphs.size; j2++) {
                BitmapFont.Glyph first = glyphs.get(i4);
                BitmapFont.Glyph second = glyphs.get(j2);
                int kern = first.getKerning((char) second.id);
                if (kern != 0) {
                    kernCount++;
                    kernBuf.append(xmlTab).append(xmlOpen).append("kerning first=").append(quote(Integer.valueOf(first.id))).append(" second=").append(quote(Integer.valueOf(second.id))).append(" amount=").append(quote(Integer.valueOf(kern), true)).append(xmlCloseSelf).append("\n");
                }
            }
        }
        buf.append(xmlOpen).append("kernings count=").append(quote(Integer.valueOf(kernCount))).append(xmlClose).append("\n");
        buf.append((CharSequence) kernBuf);
        if (xml) {
            buf.append("\t</kernings>\n");
            buf.append("</font>");
        }
        String charset = info.charset;
        if (charset != null && charset.length() == 0) {
            charset = null;
        }
        outFntFile.writeString(buf.toString(), false, charset);
    }

    public static void writeFont(BitmapFont.BitmapFontData fontData, Pixmap[] pages, FileHandle outFntFile, FontInfo info) {
        String[] pageRefs = writePixmaps(pages, outFntFile.parent(), outFntFile.nameWithoutExtension());
        writeFont(fontData, pageRefs, outFntFile, info, pages[0].getWidth(), pages[0].getHeight());
    }

    public static String[] writePixmaps(Pixmap[] pages, FileHandle outputDir, String fileName) {
        if (pages == null || pages.length == 0) {
            throw new IllegalArgumentException("no pixmaps supplied to BitmapFontWriter.write");
        }
        String[] pageRefs = new String[pages.length];
        for (int i = 0; i < pages.length; i++) {
            String ref = pages.length == 1 ? String.valueOf(fileName) + ".png" : String.valueOf(fileName) + "_" + i + ".png";
            pageRefs[i] = ref;
            PixmapIO.writePNG(outputDir.child(ref), pages[i]);
        }
        return pageRefs;
    }

    public static String[] writePixmaps(Array<PixmapPacker.Page> pages, FileHandle outputDir, String fileName) {
        Pixmap[] pix = new Pixmap[pages.size];
        for (int i = 0; i < pages.size; i++) {
            pix[i] = pages.get(i).getPixmap();
        }
        return writePixmaps(pix, outputDir, fileName);
    }
}
