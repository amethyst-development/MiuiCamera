package org.apache.poi.xwpf.usermodel;

/* JADX INFO: loaded from: classes7.dex */
public class PositionInParagraph {
    private int posChar;
    private int posRun;
    private int posText;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public PositionInParagraph() {
        this.posRun = 0;
        this.posText = 0;
        this.posChar = 0;
    }

    public int getChar() {
        return this.posChar;
    }

    public int getRun() {
        return this.posRun;
    }

    public int getText() {
        return this.posText;
    }

    public void setChar(int i10) {
        this.posChar = i10;
    }

    public void setRun(int i10) {
        this.posRun = i10;
    }

    public void setText(int i10) {
        this.posText = i10;
    }

    public PositionInParagraph(int i10, int i11, int i12) {
        this.posRun = i10;
        this.posChar = i12;
        this.posText = i11;
    }
}
