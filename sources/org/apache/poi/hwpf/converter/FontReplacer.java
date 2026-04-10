package org.apache.poi.hwpf.converter;

/* JADX INFO: loaded from: classes7.dex */
public interface FontReplacer {

    public static class Triplet {
        public boolean bold;
        public String fontName;
        public boolean italic;
    }

    Triplet update(Triplet triplet);
}
