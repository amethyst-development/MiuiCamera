package org.apache.poi.xwpf.usermodel;

/* JADX INFO: loaded from: classes7.dex */
public class TextSegement {
    private PositionInParagraph beginPos;
    private PositionInParagraph endPos;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public TextSegement() {
        this.beginPos = new PositionInParagraph();
        this.endPos = new PositionInParagraph();
    }

    public int getBeginChar() {
        return this.beginPos.getChar();
    }

    public PositionInParagraph getBeginPos() {
        return this.beginPos;
    }

    public int getBeginRun() {
        return this.beginPos.getRun();
    }

    public int getBeginText() {
        return this.beginPos.getText();
    }

    public int getEndChar() {
        return this.endPos.getChar();
    }

    public PositionInParagraph getEndPos() {
        return this.endPos;
    }

    public int getEndRun() {
        return this.endPos.getRun();
    }

    public int getEndText() {
        return this.endPos.getText();
    }

    public void setBeginChar(int i10) {
        this.beginPos.setChar(i10);
    }

    public void setBeginRun(int i10) {
        this.beginPos.setRun(i10);
    }

    public void setBeginText(int i10) {
        this.beginPos.setText(i10);
    }

    public void setEndChar(int i10) {
        this.endPos.setChar(i10);
    }

    public void setEndRun(int i10) {
        this.endPos.setRun(i10);
    }

    public void setEndText(int i10) {
        this.endPos.setText(i10);
    }

    public TextSegement(int i10, int i11, int i12, int i13, int i14, int i15) {
        PositionInParagraph positionInParagraph = new PositionInParagraph(i10, i12, i14);
        PositionInParagraph positionInParagraph2 = new PositionInParagraph(i11, i13, i15);
        this.beginPos = positionInParagraph;
        this.endPos = positionInParagraph2;
    }

    public TextSegement(PositionInParagraph positionInParagraph, PositionInParagraph positionInParagraph2) {
        this.beginPos = positionInParagraph;
        this.endPos = positionInParagraph2;
    }
}
