package org.apache.poi.hwpf.converter;

import org.apache.poi.hwpf.converter.FontReplacer;

/* JADX INFO: loaded from: classes7.dex */
public class DefaultFontReplacer implements FontReplacer {
    @Override // org.apache.poi.hwpf.converter.FontReplacer
    public FontReplacer.Triplet update(FontReplacer.Triplet triplet) {
        if (AbstractWordUtils.isNotEmpty(triplet.fontName)) {
            String strSubstringBeforeLast = triplet.fontName;
            if (strSubstringBeforeLast.endsWith(" Regular")) {
                strSubstringBeforeLast = AbstractWordUtils.substringBeforeLast(strSubstringBeforeLast, " Regular");
            }
            if (strSubstringBeforeLast.endsWith(" Полужирный")) {
                strSubstringBeforeLast = AbstractWordUtils.substringBeforeLast(strSubstringBeforeLast, " Полужирный") + " Bold";
            }
            if (strSubstringBeforeLast.endsWith(" Полужирный Курсив")) {
                strSubstringBeforeLast = AbstractWordUtils.substringBeforeLast(strSubstringBeforeLast, " Полужирный Курсив") + " Bold Italic";
            }
            if (strSubstringBeforeLast.endsWith(" Курсив")) {
                strSubstringBeforeLast = AbstractWordUtils.substringBeforeLast(strSubstringBeforeLast, " Курсив") + " Italic";
            }
            triplet.fontName = strSubstringBeforeLast;
        }
        if (AbstractWordUtils.isNotEmpty(triplet.fontName)) {
            if ("Times Regular".equals(triplet.fontName) || "Times-Regular".equals(triplet.fontName) || "Times Roman".equals(triplet.fontName)) {
                triplet.fontName = "Times";
                triplet.bold = false;
                triplet.italic = false;
            }
            if ("Times Bold".equals(triplet.fontName) || "Times-Bold".equals(triplet.fontName)) {
                triplet.fontName = "Times";
                triplet.bold = true;
                triplet.italic = false;
            }
            if ("Times Italic".equals(triplet.fontName) || "Times-Italic".equals(triplet.fontName)) {
                triplet.fontName = "Times";
                triplet.bold = false;
                triplet.italic = true;
            }
            if ("Times Bold Italic".equals(triplet.fontName) || "Times-BoldItalic".equals(triplet.fontName)) {
                triplet.fontName = "Times";
                triplet.bold = true;
                triplet.italic = true;
            }
        }
        return triplet;
    }
}
