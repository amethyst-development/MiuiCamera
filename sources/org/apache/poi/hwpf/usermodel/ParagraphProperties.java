package org.apache.poi.hwpf.usermodel;

import org.apache.poi.hwpf.model.types.PAPAbstractType;

/* JADX INFO: loaded from: classes7.dex */
public final class ParagraphProperties extends PAPAbstractType implements Cloneable {
    private boolean jcLogical = false;

    public ParagraphProperties() {
        setAnld(new byte[84]);
        setPhe(new byte[12]);
    }

    public Object clone() throws CloneNotSupportedException {
        ParagraphProperties paragraphProperties = (ParagraphProperties) super.clone();
        paragraphProperties.setAnld((byte[]) getAnld().clone());
        paragraphProperties.setBrcTop((BorderCode) getBrcTop().clone());
        paragraphProperties.setBrcLeft((BorderCode) getBrcLeft().clone());
        paragraphProperties.setBrcBottom((BorderCode) getBrcBottom().clone());
        paragraphProperties.setBrcRight((BorderCode) getBrcRight().clone());
        paragraphProperties.setBrcBetween((BorderCode) getBrcBetween().clone());
        paragraphProperties.setBrcBar((BorderCode) getBrcBar().clone());
        paragraphProperties.setDcs(getDcs().clone());
        paragraphProperties.setLspd((LineSpacingDescriptor) getLspd().clone());
        paragraphProperties.setShd(getShd().clone());
        paragraphProperties.setPhe((byte[]) getPhe().clone());
        return paragraphProperties;
    }

    public BorderCode getBarBorder() {
        return super.getBrcBar();
    }

    public BorderCode getBottomBorder() {
        return super.getBrcBottom();
    }

    public DropCapSpecifier getDropCap() {
        return super.getDcs();
    }

    public int getFirstLineIndent() {
        return super.getDxaLeft1();
    }

    public int getFontAlignment() {
        return super.getWAlignFont();
    }

    public int getIndentFromLeft() {
        return super.getDxaLeft();
    }

    public int getIndentFromRight() {
        return super.getDxaRight();
    }

    public int getJustification() {
        if (this.jcLogical && getFBiDi()) {
            byte jc2 = getJc();
            if (jc2 == 0) {
                return 2;
            }
            if (jc2 != 2) {
                return getJc();
            }
            return 0;
        }
        return getJc();
    }

    public BorderCode getLeftBorder() {
        return super.getBrcLeft();
    }

    public LineSpacingDescriptor getLineSpacing() {
        return super.getLspd();
    }

    public BorderCode getRightBorder() {
        return super.getBrcRight();
    }

    public ShadingDescriptor getShading() {
        return super.getShd();
    }

    public int getSpacingAfter() {
        return super.getDyaAfter();
    }

    public int getSpacingBefore() {
        return super.getDyaBefore();
    }

    public BorderCode getTopBorder() {
        return super.getBrcTop();
    }

    public boolean isAutoHyphenated() {
        return !super.getFNoAutoHyph();
    }

    public boolean isBackward() {
        return super.isFBackward();
    }

    public boolean isKinsoku() {
        return super.getFKinsoku();
    }

    public boolean isLineNotNumbered() {
        return super.getFNoLnn();
    }

    public boolean isSideBySide() {
        return super.getFSideBySide();
    }

    public boolean isVertical() {
        return super.isFVertical();
    }

    public boolean isWidowControlled() {
        return super.getFWidowControl();
    }

    public boolean isWordWrapped() {
        return super.getFWordWrap();
    }

    public boolean keepOnPage() {
        return super.getFKeep();
    }

    public boolean keepWithNext() {
        return super.getFKeepFollow();
    }

    public boolean pageBreakBefore() {
        return super.getFPageBreakBefore();
    }

    public void setAutoHyphenated(boolean z4) {
        super.setFNoAutoHyph(!z4);
    }

    public void setBackward(boolean z4) {
        super.setFBackward(z4);
    }

    public void setBarBorder(BorderCode borderCode) {
        super.setBrcBar(borderCode);
    }

    public void setBottomBorder(BorderCode borderCode) {
        super.setBrcBottom(borderCode);
    }

    public void setDropCap(DropCapSpecifier dropCapSpecifier) {
        super.setDcs(dropCapSpecifier);
    }

    public void setFirstLineIndent(int i10) {
        super.setDxaLeft1(i10);
    }

    public void setFontAlignment(int i10) {
        super.setWAlignFont(i10);
    }

    public void setIndentFromLeft(int i10) {
        super.setDxaLeft(i10);
    }

    public void setIndentFromRight(int i10) {
        super.setDxaRight(i10);
    }

    public void setJustification(byte b) {
        super.setJc(b);
        this.jcLogical = false;
    }

    public void setJustificationLogical(byte b) {
        super.setJc(b);
        this.jcLogical = true;
    }

    public void setKeepOnPage(boolean z4) {
        super.setFKeep(z4);
    }

    public void setKeepWithNext(boolean z4) {
        super.setFKeepFollow(z4);
    }

    public void setKinsoku(boolean z4) {
        super.setFKinsoku(z4);
    }

    public void setLeftBorder(BorderCode borderCode) {
        super.setBrcLeft(borderCode);
    }

    public void setLineNotNumbered(boolean z4) {
        super.setFNoLnn(z4);
    }

    public void setLineSpacing(LineSpacingDescriptor lineSpacingDescriptor) {
        super.setLspd(lineSpacingDescriptor);
    }

    public void setPageBreakBefore(boolean z4) {
        super.setFPageBreakBefore(z4);
    }

    public void setRightBorder(BorderCode borderCode) {
        super.setBrcRight(borderCode);
    }

    public void setShading(ShadingDescriptor shadingDescriptor) {
        super.setShd(shadingDescriptor);
    }

    public void setSideBySide(boolean z4) {
        super.setFSideBySide(z4);
    }

    public void setSpacingAfter(int i10) {
        super.setDyaAfter(i10);
    }

    public void setSpacingBefore(int i10) {
        super.setDyaBefore(i10);
    }

    public void setTopBorder(BorderCode borderCode) {
        super.setBrcTop(borderCode);
    }

    public void setVertical(boolean z4) {
        super.setFVertical(z4);
    }

    public void setWidowControl(boolean z4) {
        super.setFWidowControl(z4);
    }

    public void setWordWrapped(boolean z4) {
        super.setFWordWrap(z4);
    }
}
