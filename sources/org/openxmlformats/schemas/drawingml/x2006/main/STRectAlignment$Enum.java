package org.openxmlformats.schemas.drawingml.x2006.main;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.xiaomi.onetrack.b.e;
import com.xiaomi.onetrack.h.d.a;
import org.apache.xmlbeans.StringEnumAbstractBase;

/* JADX INFO: loaded from: classes6.dex */
public final class STRectAlignment$Enum extends StringEnumAbstractBase {
    static final int INT_B = 8;
    static final int INT_BL = 7;
    static final int INT_BR = 9;
    static final int INT_CTR = 5;
    static final int INT_L = 4;
    static final int INT_R = 6;
    static final int INT_T = 2;
    static final int INT_TL = 1;
    static final int INT_TR = 3;
    private static final long serialVersionUID = 1;
    public static final StringEnumAbstractBase.Table table = new StringEnumAbstractBase.Table(new STRectAlignment$Enum[]{new STRectAlignment$Enum("tl", 1), new STRectAlignment$Enum("t", 2), new STRectAlignment$Enum(a.e, 3), new STRectAlignment$Enum(e.f19985a, 4), new STRectAlignment$Enum("ctr", 5), new STRectAlignment$Enum("r", 6), new STRectAlignment$Enum("bl", 7), new STRectAlignment$Enum("b", 8), new STRectAlignment$Enum(TtmlNode.TAG_BR, 9)});

    private STRectAlignment$Enum(String str, int i10) {
        super(str, i10);
    }

    public static STRectAlignment$Enum forInt(int i10) {
        return (STRectAlignment$Enum) table.forInt(i10);
    }

    public static STRectAlignment$Enum forString(String str) {
        return (STRectAlignment$Enum) table.forString(str);
    }

    private Object readResolve() {
        return forInt(intValue());
    }
}
