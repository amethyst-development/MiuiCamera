package org.apache.poi.hssf.util;

/* JADX INFO: loaded from: classes7.dex */
public class PaneInformation {
    public static final byte PANE_LOWER_LEFT = 2;
    public static final byte PANE_LOWER_RIGHT = 0;
    public static final byte PANE_UPPER_LEFT = 3;
    public static final byte PANE_UPPER_RIGHT = 1;
    private byte activePane;
    private boolean frozen;
    private short leftColumn;
    private short topRow;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private short f27282x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private short f27283y;

    public PaneInformation(short s9, short s10, short s11, short s12, byte b, boolean z4) {
        this.f27282x = s9;
        this.f27283y = s10;
        this.topRow = s11;
        this.leftColumn = s12;
        this.activePane = b;
        this.frozen = z4;
    }

    public byte getActivePane() {
        return this.activePane;
    }

    public short getHorizontalSplitPosition() {
        return this.f27283y;
    }

    public short getHorizontalSplitTopRow() {
        return this.topRow;
    }

    public short getVerticalSplitLeftColumn() {
        return this.leftColumn;
    }

    public short getVerticalSplitPosition() {
        return this.f27282x;
    }

    public boolean isFreezePane() {
        return this.frozen;
    }
}
