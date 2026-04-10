package org.openxmlformats.schemas.drawingml.x2006.main;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import org.apache.xmlbeans.StringEnumAbstractBase;

/* JADX INFO: loaded from: classes6.dex */
public final class STTextFontAlignType$Enum extends StringEnumAbstractBase {
    static final int INT_AUTO = 1;
    static final int INT_B = 5;
    static final int INT_BASE = 4;
    static final int INT_CTR = 3;
    static final int INT_T = 2;
    private static final long serialVersionUID = 1;
    public static final StringEnumAbstractBase.Table table = new StringEnumAbstractBase.Table(new STTextFontAlignType$Enum[]{new STTextFontAlignType$Enum(TtmlNode.TEXT_EMPHASIS_AUTO, 1), new STTextFontAlignType$Enum("t", 2), new STTextFontAlignType$Enum("ctr", 3), new STTextFontAlignType$Enum(TtmlNode.RUBY_BASE, 4), new STTextFontAlignType$Enum("b", 5)});

    private STTextFontAlignType$Enum(String str, int i10) {
        super(str, i10);
    }

    public static STTextFontAlignType$Enum forInt(int i10) {
        return (STTextFontAlignType$Enum) table.forInt(i10);
    }

    public static STTextFontAlignType$Enum forString(String str) {
        return (STTextFontAlignType$Enum) table.forString(str);
    }

    private Object readResolve() {
        return forInt(intValue());
    }
}
